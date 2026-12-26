import {Typography,Table,TableHead,TableRow,TableCell,TableBody,Paper}from '@mui/material';
import {useQuery}from '@tanstack/react-query';
import api from '../services/api';
export default function Inventory(){const {data}=useQuery({queryKey:['inventory'],queryFn:async()=> (await api.get('/inventory')).data});
 return <><Typography variant="h4" mb={2}>Inventory</Typography><Paper><Table><TableHead><TableRow><TableCell>Warehouse</TableCell><TableCell>Product</TableCell><TableCell>Available</TableCell><TableCell>Reserved</TableCell><TableCell>Damaged</TableCell><TableCell>Unsellable</TableCell></TableRow></TableHead><TableBody>{(data||[]).map((i:any)=><TableRow key={i.id}><TableCell>{i.warehouseId}</TableCell><TableCell>{i.productId}</TableCell><TableCell>{i.available}</TableCell><TableCell>{i.reserved}</TableCell><TableCell>{i.damaged}</TableCell><TableCell>{i.unsellable}</TableCell></TableRow>)}</TableBody></Table></Paper></>}
