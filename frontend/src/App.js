import React, { Suspense, lazy } from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import 'bootstrap/dist/css/bootstrap.min.css';
import NavigationBar from './components/NavigationBar';
import Cart from "./pages/Cart";
import ProtectedRoute from './components/ProtectedRoute';
import Orders from './pages/Orders';

// Lazy Loaded Pages
const Home = lazy(() => import('./pages/Home'));
const Signup = lazy(() => import('./pages/Signup'));
const Login = lazy(() => import('./pages/Login'));
const BookDetails = lazy(() => import('./pages/BookDetails'));
const Checkout = lazy(() => import('./pages/Checkout'));
// const Orders = lazy(() => import('./pages/Orders'));

function App() {
  return (
    <Router>
      <NavigationBar />
      <div className="container mt-4">
        {/* Suspense shows a fallback while the lazy component is loading */}
        <Suspense fallback={<div className="text-center mt-5">Loading...</div>}>
          <Routes>
            <Route path="/" element={<Home />} />
            <Route path="/signup" element={<Signup />} />
            <Route path="/login" element={<Login />} />
            <Route path="/book/:id" element={<BookDetails />} />
            <Route path="/checkout" element={<ProtectedRoute><Checkout /></ProtectedRoute>} />
            <Route path="/cart" element={<ProtectedRoute><Cart /></ProtectedRoute>} />
            <Route path="/orders" element={<ProtectedRoute><Orders /></ProtectedRoute>} />
          </Routes>
        </Suspense>
      </div>
    </Router>
  );
}

export default App;