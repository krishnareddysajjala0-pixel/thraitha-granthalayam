import { QA_MODELS, TTS_MODELS, callGeminiWithFallback, jsonResponse } from "./_shared.js";

export async function POST(request) {
  const apiKey = (process.env.GEMINI_API_KEY || "").trim();
  if (!apiKey) {
    return jsonResponse({ detail: "Vercel Environment Variables లో GEMINI_API_KEY సెట్ చేయలేదు." }, 503);
  }
  try {
    const body = await request.json();
    const models = body.scope === "tts" ? TTS_MODELS : QA_MODELS;
    const data = await callGeminiWithFallback(models, apiKey, body.payload);
    return jsonResponse(data);
  } catch (err) {
    return jsonResponse({ detail: err.message || "Gemini request failed" }, err.status || 502);
  }
}
