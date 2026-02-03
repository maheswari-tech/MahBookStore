import React, { useState } from 'react';
import API from '../services/api';
import { useNavigate, Link } from 'react-router-dom';
import { Form, Button, Card, Row, Col } from 'react-bootstrap';

const Login = () => {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    try {
      const res = await API.post('/auth/login', {
        email,
        password
      });

      localStorage.setItem('token', res.data.token);
      localStorage.setItem("userId", res.data.id); 
      localStorage.setItem("userName", res.data.name); 
      alert("Login successful");
      navigate('/');
    } catch (err) {
      alert("Invalid email or password");
    }
  };

  return (
    <Row className="justify-content-center">
      <Col md={4}>
        <Card className="p-4 shadow">
          <h3>Login</h3>
          <Form onSubmit={handleLogin}>
            <Form.Group className="mb-3">
              <Form.Label>Email</Form.Label>
              <Form.Control type="email" onChange={(e) => setEmail(e.target.value)} required />
            </Form.Group>

            <Form.Group className="mb-3">
              <Form.Label>Password</Form.Label>
              <Form.Control type="password" onChange={(e) => setPassword(e.target.value)} required />
            </Form.Group>

            <Button type="submit" className="w-100">Sign In</Button>
          </Form>

          <p className="mt-3 text-center">
            Don’t have an account? <Link to="/signup">Sign up</Link>
          </p>
        </Card>
      </Col>
    </Row>
  );
};

export default Login;


// import React, { useState } from 'react';
// import API from '../services/api';
// import { useNavigate } from 'react-router-dom';
// import { Form, Button, Card, Row, Col } from 'react-bootstrap';
// import { Link } from "react-router-dom";

// <p style={{ marginTop: "10px" }}>
//   Don’t have an account?{" "}
//   <Link to="/signup">Sign up</Link>
// </p>

// const Login = () => {
//     const [email, setEmail] = useState('');
//     const [password, setPassword] = useState('');
//     const navigate = useNavigate();

//     const handleLogin = async (e) => {
//         e.preventDefault();
//         try {
//             // Adjusting to match your backend @RequestParam or @RequestBody logic
//             const response = await API.post(`/auth/login?email=${email}&password=${password}`);
//             localStorage.setItem('token', response.data.token);
//             alert("Login Successful!");
//             navigate('/');
//         } catch (error) {
//             alert("Invalid Credentials");
//         }
//     };

//     return (
//         <Row className="justify-content-center">
//             <Col md={4}>
//                 <Card className="p-4 shadow">
//                     <h3>Login</h3>
//                     <Form onSubmit={handleLogin}>
//                         <Form.Group className="mb-3">
//                             <Form.Label>Email</Form.Label>
//                             <Form.Control type="email" onChange={(e) => setEmail(e.target.value)} required />
//                         </Form.Group>
//                         <Form.Group className="mb-3">
//                             <Form.Label>Password</Form.Label>
//                             <Form.Control type="password" onChange={(e) => setPassword(e.target.value)} required />
//                         </Form.Group>
//                         <Button variant="primary" type="submit" className="w-100">Sign In</Button>
//                     </Form>
//                 </Card>
//             </Col>
//         </Row>
//     );
// };

// export default Login;