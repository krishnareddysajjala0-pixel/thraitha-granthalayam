import { jsonResponse } from "./_shared.js";

export async function POST(request) {
  const sarvamKey = (process.env.SARVAM_API_KEY || "").trim();
  if (!sarvamKey) {
    return jsonResponse({ detail: "Vercel Environment Variables లో SARVAM_API_KEY సెట్ చేయలేదు." }, 503);
  }
  try {
    const body = await request.json();
    const sRes = await fetch("https://api.sarvam.ai/v1/chat/completions", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "api-subscription-key": sarvamKey,
      },
      body: JSON.stringify(body.payload || {}),
    });
    const sData = await sRes.json().catch(() => ({}));
    return jsonResponse(sData, sRes.status);
  } catch (err) {
    return jsonResponse({ detail: err.message || "Sarvam Chat failed" }, 502);
  }
}
