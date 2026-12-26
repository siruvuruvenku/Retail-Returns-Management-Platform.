import {useState}from 'react';
import {Box,Paper,TextField,Button,Typography,Alert}from '@mui/material';
import {useNavigate}from 'react-router-dom';
import api from '../services/api';
export default function Login(){const [username,setUsername]=useState('admin');const [password,setPassword]=useState('admin');const [tenant,setTenant]=useState('NORTH');const [error,setError]=useState('');const navigate=useNavigate();
 const submit=async()=>{try{const {data}=await api.post('/auth/login',{username,password,tenant});localStorage.setItem('token',data.token);localStorage.setItem('tenant',tenant);navigate('/')}catch(e:any){setError(e?.response?.data?.message||'Login failed')}};
 return <Box sx={{minHeight:'100vh',display:'grid',placeItems:'center'}}><Paper sx={{p:4,width:360}}><Typography variant="h5" mb={2}>Sign in to RetailOS</Typography>{error&&<Alert severity="error" sx={{mb:2}}>{error}</Alert>}<TextField fullWidth label="Username" margin="normal" value={username} onChange={e=>setUsername(e.target.value)}/><TextField fullWidth label="Tenant" margin="normal" value={tenant} onChange={e=>setTenant(e.target.value)}/><TextField fullWidth type="password" label="Password" margin="normal" value={password} onChange={e=>setPassword(e.target.value)}/><Button fullWidth variant="contained" sx={{mt:2}} onClick={submit}>Sign in</Button></Paper></Box>}
