import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import api from "../api";

export default function MemberDetail(){
  const { id } = useParams();
  const [member, setMember] = useState(null);
  const [items, setItems] = useState([]);
  const [form, setForm] = useState({amount:"", date:"", destination:"", description:""});

  const load = async () => {
    const [m, c] = await Promise.all([
      api.get("/api/members"),
      api.get(`/api/members/${id}/contributions`)
    ]);
    setMember(m.data.find(x => String(x.id) === String(id)));
    setItems(c.data);
  };

  useEffect(() => { load(); }, [id]);

  const add = async (e) => {
    e.preventDefault();
    await api.post(`/api/members/${id}/contributions`, {
      ...form,
      amount: Number(form.amount || 0)
    });
    setForm({amount:"", date:"", destination:"", description:""});
    load();
  };

  return <div style={{padding:16}}>
    <h2>Membre #{id} {member ? `— ${member.lastName} ${member.firstName}` : ""}</h2>
    <form onSubmit={add} style={{display:"grid", gap:8, maxWidth:420}}>
      <input type="number" placeholder="Montant" value={form.amount} onChange={e=>setForm({...form, amount:e.target.value})} required/>
      <input type="date" value={form.date} onChange={e=>setForm({...form, date:e.target.value})}/>
      <input placeholder="Destination" value={form.destination} onChange={e=>setForm({...form, destination:e.target.value})}/>
      <input placeholder="Description" value={form.description} onChange={e=>setForm({...form, description:e.target.value})}/>
      <button type="submit">Ajouter une contribution</button>
    </form>

    <h3 style={{marginTop:24}}>Contributions</h3>
    <ul style={{listStyle:"none", padding:0}}>
      {items.map(c => (
        <li key={c.id} style={{padding:"8px 0", borderBottom:"1px solid #eee"}}>
          {c.date} — {c.amount} — {c.destination || "-"} — {c.description || "-"}
        </li>
      ))}
    </ul>
  </div>;
}
