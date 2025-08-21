import React from "react";
import ReactDOM from "react-dom/client";
import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
import App from "./pages/App.jsx";
import Members from "./pages/Members.jsx";
import MemberDetail from "./pages/MemberDetail.jsx";

ReactDOM.createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <BrowserRouter>
      <nav style={{padding:12, borderBottom:"1px solid #ddd"}}>
        <Link to="/" style={{marginRight:12}}>Dashboard</Link>
        <Link to="/members">Membres</Link>
      </nav>
      <Routes>
        <Route path="/" element={<App/>} />
        <Route path="/members" element={<Members/>} />
        <Route path="/members/:id" element={<MemberDetail/>} />
      </Routes>
    </BrowserRouter>
  </React.StrictMode>
);
