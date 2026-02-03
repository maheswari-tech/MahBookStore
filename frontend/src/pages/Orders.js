import React, { useEffect, useState } from "react";
import { Container, Table, Badge } from "react-bootstrap";
import API from "../services/api";

const Orders = () => {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    const fetchOrders = async () => {
      try {
        const token = localStorage.getItem("token");
        const res = await API.get("/orders/user", {
          headers: { Authorization: `Bearer ${token}` }
        });
        setOrders(res.data);
      } catch (err) {
        console.error("Error fetching orders", err);
      }
    };
    fetchOrders();
  }, []);

  return (
    <Container className="mt-5">
      <h2>My Orders</h2>
      <Table striped bordered hover className="mt-4">
        <thead>
          <tr>
            <th>Order ID</th>
            <th>Amount</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          {orders.map((order) => (
            <tr key={order.id}>
              <td># {order.id}</td>
              <td>₹{order.amount}</td>
              <td><Badge bg="success">Paid</Badge></td>
            </tr>
          ))}
        </tbody>
      </Table>
    </Container>
  );
};

export default Orders;