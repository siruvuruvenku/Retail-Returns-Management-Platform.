import '@testing-library/jest-dom';
import {render,screen}from '@testing-library/react';
import {MemoryRouter}from 'react-router-dom';
import Login from './pages/Login';
test('login page renders',()=>{render(<MemoryRouter><Login/></MemoryRouter>);expect(screen.getByText('Sign in to RetailOS')).toBeInDocument();});
