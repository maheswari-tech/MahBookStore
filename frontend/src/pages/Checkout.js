import React from "react";
import { Container, Card, Button } from "react-bootstrap";
import { useNavigate } from "react-router-dom";
import axios from "axios";
import { useCart } from "../context/CartContext";

const Checkout = () => {
  const { cartItems, clearCart } = useCart();
  const navigate = useNavigate();

  // ✅ calculate total
  const totalAmount = cartItems.reduce(
    (sum, item) => sum + item.book.price * item.quantity,
    0
  );

  const handlePayment = async () => {
    const token = localStorage.getItem("token");

    if (!token) {
      alert("Please login to place the order");
      navigate("/login");
      return;
    }

    try {
      await axios.post(
        "http://localhost:8080/api/orders/place",
        {
          amount: totalAmount,
            stripeId: "TEMP_STRIPE_ID"
            // remove   stripeId: "TEMP_STRIPE_ID" in order to make it non_JWT
        },
        {
          headers: {
            // Authorization: `Bearer ${localStorage.getItem("token")}`
            Authorization: `Bearer ${token}`
          

          }
        }
      );

      alert("🎉 Order placed successfully!");
      clearCart();
      navigate("/");
    } catch (err) {
      console.error(err);
      alert("❌ Failed to place order");
    }
  };

  // ✅ empty cart guard
  if (!cartItems || cartItems.length === 0) {
    return (
      <Container className="mt-5 text-center">
        <h3>No items to checkout</h3>
        <Button onClick={() => navigate("/")}>Go to Store</Button>
      </Container>
    );
  }

  return (
    <Container className="mt-5">
      <h2 className="mb-4">💳 Checkout</h2>

      {cartItems.map(item => (
        <Card key={item.book.id} className="mb-3">
          <Card.Body>
            <h5>{item.book.title}</h5>
            <p>
              ₹{item.book.price} × {item.quantity}
            </p>
            <strong>
              ₹{(item.book.price * item.quantity).toFixed(2)}
            </strong>
          </Card.Body>
        </Card>
      ))}

      <h4 className="text-end mt-4">
        Total Amount: ₹{totalAmount.toFixed(2)}
      </h4>

      <div className="text-end mt-3">
        <Button size="lg" onClick={handlePayment}>
          Pay Now
        </Button>
      </div>
    </Container>
  );
};

export default Checkout;



// import React from "react";
// import { Container, Card, Button } from "react-bootstrap";
// import { useCart } from "../context/CartContext";
// import { useNavigate } from "react-router-dom";
// import axios from "axios";

// const Checkout = () => {
//   const { cartItems, incrementQuantity, decrementQuantity, clearCart } = useCart();
//   const navigate = useNavigate();

//   const totalAmount = cartItems.reduce(
//     (sum, item) => sum + item.book.price * item.quantity,
//     0
//   );

//   const handlePayment = async () => {
//     const token = localStorage.getItem("token");

//     if (!token) {
//       alert("Please login to place the order.");
//       navigate("/login");
//       return;
//     }

//     try {
//       const stripeId = "test_stripe_id_" + new Date().getTime();

//       const response = await axios.post(
//         "http://localhost:8080/api/orders/place",
//         null, // body is empty, we use query params
//         {
//           params: {
//             amount: totalAmount,
//             stripeId: "TEMP_STRIPE_ID",
//                 }
//   }
// )
// .then(() => alert("Order placed successfully 🎉"))
// .catch(() => alert("Order failed"));
//       //     },
//       //     headers: {
//       //       Authorization: `Bearer ${token}`
//       //     }
//       //   }
//       // );

//       if (response.status === 200) {
//         alert("Payment successful 🎉 Order placed!");
//         clearCart();
//         navigate("/");
//       } else {
//         alert("Failed to place order. Please try again.");
//       }
//     } catch (error) {
//       console.error(error);
//       alert("Failed to place order. Please try again.");
//     }
//   };

//   if (cartItems.length === 0) {
//     return (
//       <Container className="mt-5 text-center">
//         <h3>No items to checkout</h3>
//         <Button onClick={() => navigate("/")}>Go to Store</Button>
//       </Container>
//     );
//   }

//   return (
//     <Container className="mt-5">
//       <h2 className="mb-4">💳 Checkout</h2>

//       {cartItems.map(item => (
//         <Card key={item.book.id} className="mb-3">
//           <Card.Body>
//             <h5>{item.book.title}</h5>
//             <p>₹{item.book.price} × {item.quantity}</p>
//             <strong>₹{(item.book.price * item.quantity).toFixed(2)}</strong>
//             <div className="mt-2">
//               <Button size="sm" variant="danger" onClick={() => decrementQuantity(item.book.id)}>-</Button>
//               <span className="mx-2">{item.quantity}</span>
//               <Button size="sm" variant="success" onClick={() => incrementQuantity(item.book.id)}>+</Button>
//             </div>
//           </Card.Body>
//         </Card>
//       ))}

//       <h4 className="text-end mt-4">Total Amount: ₹{totalAmount.toFixed(2)}</h4>

//       <div className="text-end mt-3">
//         <Button size="lg" onClick={handlePayment}>Pay Now</Button>
//       </div>
//     </Container>
//   );
// };

// export default Checkout;
