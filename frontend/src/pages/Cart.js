import React from "react";
import { useCart } from "../context/CartContext";
import { Button, Container, Card } from "react-bootstrap";
import API from "../services/api";
import { useNavigate } from "react-router-dom";

const Cart = () => {
  const { cartItems, clearCart } = useCart();
  const navigate = useNavigate();

  const totalAmount = cartItems.reduce(
    (sum, item) => sum + item.book.price * item.quantity,
    0
  );

const handleCheckout = async () => {
  const token = localStorage.getItem("token");
  
  if (!token) {
    alert("Please login to proceed to checkout");
    navigate("/login");
    return;
  }

  try {
    const stripeId = "TEMP_DUMMY"; 
    
    // ✅ Change: Pass the data in the BODY, not the URL
    // Your controller takes OrderRequest, so we match those fields
    await API.post(
      "/orders/place", 
      {
        amount: totalAmount,
        stripeId: stripeId
      },
      { 
        headers: { Authorization: `Bearer ${token}` } 
      }
    );

    navigate("/checkout", { state: { amount: totalAmount } });

  } catch (err) {
    console.error("Order Error:", err.response?.data || err.message);
    alert("Failed to place order. Check console for details.");
  }
};

  if (cartItems.length === 0) {
    return (
      <Container className="mt-5 text-center">
        <h3>No items in cart</h3>
        <Button onClick={() => navigate("/")}>Go to Store</Button>
      </Container>
    );
  }

  return (
    <Container className="mt-5">
      {cartItems.map(item => (
        <Card key={item.book.id} className="mb-3">
          <Card.Body>
            <h5>{item.book.title}</h5>
            <p>₹{item.book.price} × {item.quantity}</p>
            <strong>₹{item.book.price * item.quantity}</strong>
          </Card.Body>
        </Card>
      ))}

      <h4 className="text-end mt-4">Total Amount: ₹{totalAmount}</h4>

      <div className="text-end mt-3">
        <Button size="lg" onClick={handleCheckout}>
          Proceed to Checkout
        </Button>
      </div>
    </Container>
  );
};

export default Cart;

// const Cart = () => {
//   const { cartItems, increaseQty, decreaseQty, removeFromCart } = useCart();
//   const navigate = useNavigate();

//   const totalAmount = cartItems.reduce(
//     (sum, item) => sum + item.book.price * item.quantity,
//     0
//   );

//   if (cartItems.length === 0) {
//     return (
//       <Container className="mt-5 text-center">
//         <h3>Your cart is empty 🛒</h3>
//         <Button className="mt-3" onClick={() => navigate("/")}>
//           Go to Store
//         </Button>
//       </Container>
//     );
//   }

//   return (
//     <Container className="mt-5">
//       <h2 className="mb-4">
//         🛒 Cart <Badge bg="dark">{cartItems.length}</Badge>
//       </h2>

//       <Table striped bordered hover>
//         <thead>
//           <tr>
//             <th>Book</th>
//             <th>Price</th>
//             <th>Quantity</th>
//             <th>Total</th>
//             <th>Action</th>
//           </tr>
//         </thead>

//         <tbody>
//           {cartItems.map((item) => (
//             <tr key={item.book.id}>
//               <td>{item.book.title}</td>
//               <td>₹{item.book.price}</td>

//               <td className="d-flex align-items-center gap-2">
//                 <Button
//                   size="sm"
//                   variant="danger"
//                   onClick={() => decreaseQty(item.book.id)}
//                 >
//                   −
//                 </Button>

//                 <strong>{item.quantity}</strong>

//                 <Button
//                   size="sm"
//                   variant="success"
//                   onClick={() => increaseQty(item.book.id)}
//                 >
//                   +
//                 </Button>
//               </td>

//               <td>₹{item.book.price * item.quantity}</td>

//               <td>
//                 <Button
//                   size="sm"
//                   variant="outline-danger"
//                   onClick={() => removeFromCart(item.book.id)}
//                 >
//                   Remove
//                 </Button>
//               </td>
//             </tr>
//           ))}
//         </tbody>
//       </Table>

//       <h4 className="text-end mt-3">
//         Total: ₹{totalAmount}
//       </h4>

//       <div className="text-end mt-3">
//         <Button onClick={() => navigate("/checkout")}>
//           Proceed to Checkout
//         </Button>
//       </div>
//     </Container>
//   );
// };

// export default Cart;
