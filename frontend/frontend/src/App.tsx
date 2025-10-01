import { BrowserRouter as Router, Routes, Route, Link } from "react-router-dom";
import CadastroPage from "./pages/CadastroPage";
import ListaAlunosPage from "./pages/ListaAlunosPage";

function App() {
  return (
    <Router>
      <nav className="p-4 bg-gray-200 flex gap-4">
        <Link to="/">Cadastro</Link>
        <Link to="/alunos">Lista de Alunos</Link>
      </nav>

      <Routes>
        <Route path="/" element={<CadastroPage />} />
        <Route path="/alunos" element={<ListaAlunosPage />} />
      </Routes>
    </Router>
  );
}

export default App;
