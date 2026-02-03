import React from 'react';
import { Navbar, Nav, Container, Button, Badge } from 'react-bootstrap';
import { Link, useNavigate } from 'react-router-dom';
import { useCart } from "../context/CartContext";

const NavigationBar = () => {
  const { cartItems } = useCart();
  const navigate = useNavigate();
  
  // Check if the user is logged in by looking for the token
  const token = localStorage.getItem("token");

  const handleLogout = () => {
    // 1. Remove data from storage
    localStorage.removeItem("token");
    localStorage.removeItem("userId");
    
    // 2. Alert the user and redirect
    alert("Logged out successfully!");
    navigate("/login");
  };

  return (
    <Navbar bg="dark" variant="dark" expand="lg">
      <Container>
        <Navbar.Brand as={Link} to="/">MahBookStore</Navbar.Brand>
        <Nav className="ms-auto align-items-center">
          <Nav.Link as={Link} to="/">Books</Nav.Link>
          
          {/* Conditional Rendering: Show Logout if token exists, else show Login */}
          {/* {token ? (
            <Nav.Link onClick={handleLogout} style={{ cursor: 'pointer' }}>
              Logout
            </Nav.Link>
          ) : (
            <Nav.Link as={Link} to="/login">Login</Nav.Link>
          )}
           */}
{token ? (
  <>
    <span className="navbar-text me-3 text-info">
      Hello, {"Worm"}!
    </span>
    <Nav.Link onClick={handleLogout} style={{ cursor: 'pointer' }}>
      Logout
    </Nav.Link>
  </>
) : (
  <Nav.Link as={Link} to="/login">Login</Nav.Link>
)}
{token && (
  <Nav.Link as={Link} to="/orders">My Orders</Nav.Link>
)}

          <Nav.Link as={Link} to="/cart">
            Cart 🛒 <Badge bg="secondary">{cartItems.length}</Badge>
          </Nav.Link>
        </Nav>
      </Container>
    </Navbar>
  );
};

export default NavigationBar;
// import React from 'react';
// import { Navbar, Nav, Container } from 'react-bootstrap';
// import { Link } from 'react-router-dom';
// import { useCart } from "../context/CartContext";
// import { Badge } from 'react-bootstrap';

// const NavigationBar = () => {
//   const { cartItems } = useCart();
//   return (
//     <Navbar bg="dark" variant="dark" expand="lg">
//       <Container>
//         <Navbar.Brand as={Link} to="/">MahBookStore</Navbar.Brand>
//         <Nav className="ms-auto">
//           <Nav.Link as={Link} to="/">Books</Nav.Link>
//           <Nav.Link as={Link} to="/login">Login</Nav.Link>
//           <Nav.Link as={Link} to="/cart">
//   Cart 🛒 <Badge bg="secondary">{cartItems.length}</Badge>
// </Nav.Link>


//         </Nav>
//       </Container>
//     </Navbar>
//   );
// };

// export default NavigationBar;