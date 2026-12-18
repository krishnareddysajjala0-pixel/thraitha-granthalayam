import { jsonResponse } from "./_shared.js";

export async function POST(request) {
  const sarvamKey = (process.env.SARVAM_API_KEY || "").trim();
  if (!sarvamKey) {
    return jsonResponse({ detail: "Vercel Environment Variables లో SARVAM_API_KEY సెట్ చేయలేదు." }, 503);
  }
  try {
    const form = await request.formData();
    const sRes = await fetch("https://api.sarvam.ai/speech-to-text", {
      method: "POST",
      headers: { "api-subscription-key": sarvamKey },
      body: form,
    });
    const sData = await sRes.json().catch(() => ({}));
    return jsonResponse(sData, sRes.status);
  } catch (err) {
    return jsonResponse({ detail: err.message || "Sarvam STT failed" }, 502);
  }
}
