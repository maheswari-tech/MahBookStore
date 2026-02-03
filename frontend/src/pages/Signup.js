import React, { useState } from 'react';
import API from '../services/api';
import { useNavigate } from 'react-router-dom';
import { Form, Button, Card, Row, Col } from 'react-bootstrap';

const Signup = () => {
    const [formData, setFormData] = useState({
        email: '',
        fullName: '',
        age: '',
        password: ''
    });
    const navigate = useNavigate();

    const handleChange = (e) => {
        setFormData({ ...formData, [e.target.name]: e.target.value });
    };

    const handleSignup = async (e) => {
        e.preventDefault();
        try {
            // Path matches your AuthController @PostMapping("/signup")
           await API.post('/auth/signup', {
  email: formData.email,
  fullName: formData.fullName,
  age: formData.age,
  password: formData.password
});

            alert("Registration successful! Please login.");
            navigate('/login');
        } catch (error) {
            alert("Signup failed. Email might already be in use.");
        }
    };

    return (
        <Row className="justify-content-center">
            <Col md={5}>
                <Card className="p-4 shadow">
                    <h3 className="text-center mb-4">Create Account</h3>
                    <Form onSubmit={handleSignup}>
                        <Form.Group className="mb-3">
                            <Form.Label>Full Name</Form.Label>
                            <Form.Control name="fullName" onChange={handleChange} required />
                        </Form.Group>
                        <Form.Group className="mb-3">
                            <Form.Label>Email</Form.Label>
                            <Form.Control type="email" name="email" onChange={handleChange} required />
                        </Form.Group>
                        <Form.Group className="mb-3">
                            <Form.Label>Age</Form.Label>
                            <Form.Control type="number" name="age" onChange={handleChange} required />
                        </Form.Group>
                        <Form.Group className="mb-3">
                            <Form.Label>Password</Form.Label>
                            <Form.Control type="password" name="password" onChange={handleChange} required />
                        </Form.Group>
                        <Button variant="success" type="submit" className="w-100">Sign Up</Button>
                    </Form>
                </Card>
            </Col>
        </Row>
    );
};

export default Signup;