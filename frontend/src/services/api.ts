import axios from 'axios';
const api=axios.create({baseURL:'/api/v1'});
api.interceptors.request.use(config=>{
  config.headers['X-Tenant-ID']=localStorage.getItem('tenant')||'NORTH';
  const token=localStorage.getItem('token');if(token)config.headers.Authorization=`Bearer ${token}`;
  return config;
});
export default api;
