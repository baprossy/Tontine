import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import api from "../api";

export default function Members(){
  const [members, setMembers] = useState([]);
  const [form, setForm] = useState({firstName:"", lastName:"", phone:"", email:""});

  const load = async () => {
    const {data} = await api.get("/api/members");
    setMembers(data);
  };
  useEffect(() => { load(); }, []);

  const submit = async (e) => {
    e.preventDefault();
    await api.post("/api/members", form);
    setForm({firstName:"", lastName:"", phone:"", email:""});
    load();
  };

  return <div style={{padding:16, display:"grid", gap:24}}>
    <h2>Membres</h2>
    <form onSubmit={submit} style={{display:"grid", gap:8, maxWidth:420}}>
      <input placeholder="Prénom" value={form.firstName} onChange={e=>setForm({...form, firstName:e.target.value})} required/>
      <input placeholder="Nom" value={form.lastName} onChange={e=>setForm({...form, lastName:e.target.value})} required/>
      <input placeholder="Téléphone" value={form.phone} onChange={e=>setForm({...form, phone:e.target.value})} required/>
      <input placeholder="Email" value={form.email} onChange={e=>setForm({...form, email:e.target.value})}/>
      <button type="submit">Ajouter</button>
    </form>

    <ul style={{listStyle:"none", padding:0}}>
      {members.map(m => (
        <li key={m.id} style={{padding:"8px 0", borderBottom:"1px solid #eee"}}>
          <Link to={`/members/${m.id}`}>{m.lastName?.toUpperCase()} {m.firstName} — {m.phone}</Link>
        </li>
      ))}
    </ul>
  </div>;
}
