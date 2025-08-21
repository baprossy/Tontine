import axios from "axios";
const base = (import.meta.env.VITE_API_BASE_URL ?? "").trim() || "/";
export default axios.create({ baseURL: base });
