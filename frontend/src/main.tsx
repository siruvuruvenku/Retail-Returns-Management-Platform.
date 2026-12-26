import React from 'react';
import ReactDOM from 'react-dom/client';
import {BrowserRouter} from 'react-router-dom';
import {CssBaseline,ThemeProvider,createTheme} from '@mui/material';
import {QueryClient,QueryClientProvider} from '@tanstack/react-query';
import App from './App';
const query=new QueryClient();const theme=createTheme({palette:{primary:{main:'#1565c0'},background:{default:'#f4f6f8'}}});
ReactDOM.createRoot(document.getElementById('root')!).render(<React.StrictMode><ThemeProvider theme={theme}><CssBaseline/><QueryClientProvider client={query}><BrowserRouter><App/></BrowserRouter></QueryClientProvider></ThemeProvider></React.StrictMode>);
