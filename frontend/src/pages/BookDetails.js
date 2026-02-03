import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import API from '../services/api';
import { Container, Row, Col, Button, Badge, Spinner } from 'react-bootstrap';
import { useCart } from "../context/CartContext";

const BookDetails = () => {
    const { id } = useParams();
    const [book, setBook] = useState(null);
    const [loading, setLoading] = useState(true);
    const navigate = useNavigate();
    const { addToCart } = useCart();

    useEffect(() => {
        API.get(`/books/${id}`)
            .then(res => { setBook(res.data); setLoading(false); })
            .catch(err => { console.error(err); setLoading(false); });
    }, [id]);

    // ✅ Corrected Add to Cart
    const handleAddToCart = () => {
        const token = localStorage.getItem("token");
        if (!token) {
            alert("Please login to add items to cart");
            navigate("/login");
            return; // stop execution
        }
        addToCart(book); // only runs if logged in
        navigate("/cart"); // navigate to cart
    };

    if (loading) return <div className="text-center mt-5"><Spinner animation="border" /></div>;
    if (!book) return <Container className="mt-5"><h3>Book not found!</h3></Container>;

    return (
        <Container className="mt-5">
            <Row className="shadow-lg p-4 rounded bg-white">
                <Col md={5} className="text-center bg-light p-5 rounded">
                    <div style={{ fontSize: '100px' }}>📚</div>
                </Col>
                <Col md={7}>
                    <Badge bg="info" className="mb-2">{book.categoryName}</Badge>
                    <h1 className="display-4">{book.title}</h1>
                    <h3 className="text-muted">by {book.author}</h3>
                    <hr />
                    <h2 className="text-success my-4">₹{book.price}</h2>
                    <p className="lead">
                        This is a premium edition of <strong>{book.title}</strong>. Perfect for your collection.
                    </p>
                    <div className="mt-5">
                        <Button variant="primary" size="lg" className="me-3 px-5" onClick={handleAddToCart}>
                            Add to Cart
                        </Button>
                        <Button variant="outline-secondary" size="lg" onClick={() => navigate('/')}>
                            Back to Store
                        </Button>
                    </div>
                </Col>
            </Row>
        </Container>
    );
};

export default BookDetails;
