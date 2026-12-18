import { ALLOWED_VOICES, TTS_MODELS, callGeminiWithFallback, jsonResponse, pcmBase64ToWavBytes } from "./_shared.js";

export async function POST(request) {
  const apiKey = (process.env.GEMINI_API_KEY || "").trim();
  if (!apiKey) {
    return jsonResponse({ detail: "Vercel Environment Variables లో GEMINI_API_KEY సెట్ చేయలేదు." }, 503);
  }
  try {
    const body = await request.json();
    const clean = String(body.text || "")
      .replace(/[*#_`]+/g, " ")
      .replace(/\[REF\s*\d+]/g, "")
      .trim()
      .slice(0, 1200);
    if (!clean) return jsonResponse({ detail: "ఖాళీ టెక్స్ట్ ఇవ్వబడింది." }, 400);

    const voiceName = ALLOWED_VOICES.has(body.voice_name) ? body.voice_name : "Kore";
    const resp = await callGeminiWithFallback(TTS_MODELS, apiKey, {
      contents: [{ parts: [{ text: clean }] }],
      generationConfig: {
        responseModalities: ["AUDIO"],
        speechConfig: {
          voiceConfig: {
            prebuiltVoiceConfig: { voiceName },
          },
        },
      },
    });
    const parts = resp?.candidates?.[0]?.content?.parts || [];
    for (const part of parts) {
      if (part.inlineData?.data) {
        const wavBytes = pcmBase64ToWavBytes(part.inlineData.data, part.inlineData.mimeType);
        return new Response(wavBytes, {
          status: 200,
          headers: {
            "Content-Type": "audio/wav",
            "Cache-Control": "no-store",
          },
        });
      }
    }
    return jsonResponse({ detail: "Gemini TTS ఆడియో రాలేదు." }, 502);
  } catch (err) {
    return jsonResponse({ detail: err.message || "TTS failed" }, err.status || 502);
  }
}
