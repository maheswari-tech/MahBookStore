import React, { useEffect, useState } from 'react';
import API from '../services/api';
import { Card, Button, Row, Col, Badge, Spinner, Container } from 'react-bootstrap';
import { useNavigate } from 'react-router-dom';
import { useCart } from "../context/CartContext";

const Home = () => {
    const [books, setBooks] = useState([]);
    const [filteredBooks, setFilteredBooks] = useState([]);
    const [category, setCategory] = useState("ALL");
    const [maxPrice, setMaxPrice] = useState(100);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState(null);

    const navigate = useNavigate();

    // ✅ useCart hook inside component
    const { addToCart, cartItems, incrementQuantity, decrementQuantity } = useCart();

    useEffect(() => {
        API.get('/books')
            .then(res => {
                setBooks(res.data);
                setFilteredBooks(res.data);
                setLoading(false);
            })
            .catch(err => {
                console.error("API Error:", err);
                setError("Could not load books. Please ensure the backend is running.");
                setLoading(false);
            });
    }, []);

    useEffect(() => {
        let result = books;
        if (category !== "ALL") result = result.filter(b => b.categoryName === category);
        result = result.filter(b => Number(b.price) <= maxPrice);
        setFilteredBooks(result);
    }, [books, category, maxPrice]);

    const handleAddToCart = (book) => {
        const token = localStorage.getItem("token");
        if (!token ) {
            alert("Please login to add items to cart");
            navigate("/login");
            return;
        }
        addToCart(book);
        alert(`${book.title} added to cart!`);
    };

    if (loading) return <div className="text-center mt-5"><Spinner animation="border" /></div>;
    if (error) return <Container className="mt-5 text-center"><div className="alert alert-danger">{error}</div></Container>;

    return (
        <Container>
            <div className="mb-4">
                <h2 className="display-6 mb-3">📚 Available Collection</h2>
                <div className="d-flex justify-content-between align-items-center gap-3">
                    <select className="form-select w-25" value={category} onChange={e => setCategory(e.target.value)}>
                        <option value="ALL">All Categories</option>
                        {[...new Set(books.map(b => b.categoryName))].map(cat => (
                            <option key={cat} value={cat}>{cat}</option>
                        ))}
                    </select>
                    <div className="w-50">
                        <label className="fw-semibold">Max Price: ₹{maxPrice}</label>
                        <input type="range" min="0" max="100" step="5" value={maxPrice} onChange={e => setMaxPrice(e.target.value)} className="form-range" />
                    </div>
                    <Badge bg="dark">{filteredBooks.length} Books Found</Badge>
                </div>
            </div>

            <Row>
                {filteredBooks.map(book => {
                    const cartItem = cartItems.find(item => item.book.id === book.id);

                    return (
                        <Col md={3} key={book.id} className="mb-4">
                            <Card className="h-100 shadow">
                                <Card.Img variant="top" src={book.imageUrl} style={{ height: "250px", objectFit: "cover" }} />
                                <Card.Body>
                                    <Card.Title>{book.title}</Card.Title>
                                    <Card.Text>{book.author}<br />₹{book.price}</Card.Text>

                                    {!cartItem ? (
                                        <Button variant="primary" className="w-100 mb-2" onClick={() => handleAddToCart(book)}>Add to Cart</Button>
                                    ) : (
                                        <div className="d-flex align-items-center gap-2 mb-2">
                                            <Button size="sm" variant="danger" onClick={() => decrementQuantity(book.id)}>−</Button>
                                            <strong>{cartItem.quantity}</strong>
                                            <Button size="sm" variant="success" onClick={() => incrementQuantity(book.id)}>+</Button>
                                        </div>
                                    )}

                                    <Button variant="outline-secondary" className="w-100" onClick={() => navigate(`/book/${book.id}`)}>View</Button>
                                </Card.Body>
                            </Card>
                        </Col>
                    );
                })}
            </Row>
        </Container>
    );
};

export default Home;
