import { Routes, Route, Navigate } from 'react-router-dom'
import Join from './pages/Join'
import Contest from './pages/Contest'


export default function App(){
return (
<Routes>
<Route path="/" element={<Navigate to="/join" replace />} />
<Route path="/join" element={<Join />} />
<Route path="/contest/:id" element={<Contest />} />
</Routes>
)
}
