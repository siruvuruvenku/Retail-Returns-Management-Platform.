import {Routes,Route,Navigate} from 'react-router-dom';
import Layout from './components/Layout';
import Login from './pages/Login';
import Dashboard from './pages/Dashboard';
import Products from './pages/Products';
import Returns from './pages/Returns';
import Inventory from './pages/Inventory';
const Authed=({children}:{children:JSX.Element})=>localStorage.getItem('token')?children:<Navigate to="/login"/>;
export default function App(){return <Routes><Route path="/login" element={<Login/>}/><Route element={<Authed><Layout/></Authed>}><Route path="/" element={<Dashboard/>}/><Route path="/products" element={<Products/>}/><Route path="/returns" element={<Returns/>}/><Route path="/inventory" element={<Inventory/>}/><Route path="*" element={<Navigate to="/"/>}/></Route></Routes>}
