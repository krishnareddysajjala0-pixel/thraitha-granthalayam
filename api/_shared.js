export const QA_MODELS = ["gemini-3.6-flash", "gemini-2.5-flash", "gemini-flash-latest"];
export const TTS_MODELS = ["gemini-3.8-flash-lite-tts", "gemini-3.8-flash-tts", "gemini-3.1-flash-tts-preview"];
export const ALLOWED_VOICES = new Set(["Kore", "Aoede", "Puck", "Charon", "Zephyr"]);
export const ALLOWED_SARVAM_SPEAKERS = new Set([
  "tarun_te_narration",
  "kavitha_te_narration",
  "kavitha_te_conversation",
  "pooja_te_conversation",
  "shubh",
  "priya",
  "ishita",
]);

export function jsonResponse(data, status = 200) {
  return new Response(JSON.stringify(data), {
    status,
    headers: {
      "Content-Type": "application/json; charset=utf-8",
      "Cache-Control": "no-store",
    },
  });
}

export async function callGeminiWithFallback(models, apiKey, payload) {
  let lastStatus = 502;
  let lastMsg = "Gemini API request failed";
  for (const model of models) {
    const url = `https://generativelanguage.googleapis.com/v1beta/models/${encodeURIComponent(model)}:generateContent`;
    const res = await fetch(url, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "X-Goog-Api-Key": apiKey,
      },
      body: JSON.stringify(payload),
    });
    const data = await res.json().catch(() => ({}));
    if (res.ok) return data;
    lastStatus = res.status;
    lastMsg = data?.error?.message || `HTTP ${res.status}`;
    if (![404, 429, 500, 503].includes(res.status)) {
      const err = new Error(lastMsg);
      err.status = res.status;
      throw err;
    }
  }
  const err = new Error(lastMsg);
  err.status = lastStatus;
  throw err;
}

export function pcmBase64ToWavBytes(b64Data, mimeType) {
  const raw = Buffer.from(b64Data, "base64");
  if (raw.length >= 4 && raw[0] === 0x52 && raw[1] === 0x49 && raw[2] === 0x46 && raw[3] === 0x46) {
    return raw;
  }
  const rateMatch = (mimeType || "").match(/rate=(\d+)/);
  const rate = rateMatch ? parseInt(rateMatch[1], 10) : 24000;
  const header = Buffer.alloc(44);
  header.write("RIFF", 0);
  header.writeUInt32LE(36 + raw.length, 4);
  header.write("WAVE", 8);
  header.write("fmt ", 12);
  header.writeUInt32LE(16, 16);
  header.writeUInt16LE(1, 20);
  header.writeUInt16LE(1, 22);
  header.writeUInt32LE(rate, 24);
  header.writeUInt32LE(rate * 2, 28);
  header.writeUInt16LE(2, 32);
  header.writeUInt16LE(16, 34);
  header.write("data", 36);
  header.writeUInt32LE(raw.length, 40);
  return Buffer.concat([header, raw]);
}
