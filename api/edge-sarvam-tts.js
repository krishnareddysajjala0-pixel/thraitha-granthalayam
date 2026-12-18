import { ALLOWED_SARVAM_SPEAKERS, jsonResponse } from "./_shared.js";

export async function POST(request) {
  const sarvamKey = (process.env.SARVAM_API_KEY || "").trim();
  if (!sarvamKey) {
    return jsonResponse({ detail: "Vercel Environment Variables లో SARVAM_API_KEY సెట్ చేయలేదు." }, 503);
  }
  try {
    const body = await request.json();
    const clean = String(body.text || "")
      .replace(/[*#_`]+/g, " ")
      .replace(/\[REF\s*\d+]/g, "")
      .trim()
      .slice(0, 2400);
    if (!clean) return jsonResponse({ detail: "ఖాళీ టెక్స్ట్ ఇవ్వబడింది." }, 400);

    const sp = String(body.voice_name || "tarun_te_narration").toLowerCase();
    const speaker = ALLOWED_SARVAM_SPEAKERS.has(sp) ? sp : "tarun_te_narration";
    const model = ["shubh", "priya", "ishita"].includes(speaker) ? "bulbul:v3" : "bulbul:v4-flash";

    const sRes = await fetch("https://api.sarvam.ai/text-to-speech", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "api-subscription-key": sarvamKey,
      },
      body: JSON.stringify({
        text: clean,
        language_code: "te-IN",
        model,
        speaker,
        output_audio_codec: "mp3",
        enable_cached_responses: true,
      }),
    });
    const sData = await sRes.json().catch(() => ({}));
    if (!sRes.ok) {
      return jsonResponse({ detail: sData?.error?.message || `Sarvam HTTP ${sRes.status}` }, sRes.status);
    }
    const b64 = sData?.audios?.[0];
    if (!b64) return jsonResponse({ detail: "Sarvam TTS ఆడియో రాలేదు." }, 502);
    const out = Buffer.from(b64, "base64");
    return new Response(out, {
      status: 200,
      headers: {
        "Content-Type": "audio/mpeg",
        "Cache-Control": "no-store",
      },
    });
  } catch (err) {
    return jsonResponse({ detail: err.message || "Sarvam TTS failed" }, 502);
  }
}
