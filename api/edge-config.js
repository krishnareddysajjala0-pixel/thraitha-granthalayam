import { jsonResponse } from "./_shared.js";

export async function GET() {
  const geminiKey = (process.env.GEMINI_API_KEY || "").trim();
  const sarvamKey = (process.env.SARVAM_API_KEY || "").trim();
  return jsonResponse({
    edge_gemini: Boolean(geminiKey),
    edge_sarvam: Boolean(sarvamKey),
  });
}
