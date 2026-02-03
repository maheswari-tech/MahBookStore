import { createContext, useContext, useState } from "react";

const CartContext = createContext();

export const CartProvider = ({ children }) => {
  const [cartItems, setCartItems] = useState([]);

  const addToCart = (book) => {
    setCartItems(prev => {
      const exists = prev.find(i => i.book.id === book.id);
      if (exists) {
        return prev.map(i =>
          i.book.id === book.id
            ? { ...i, quantity: i.quantity + 1 }
            : i
        );
      }
      return [...prev, { book, quantity: 1 }];
    });
  };

  const incrementQuantity = (id) => {
    setCartItems(prev =>
      prev.map(i =>
        i.book.id === id ? { ...i, quantity: i.quantity + 1 } : i
      )
    );
  };

  const decrementQuantity = (id) => {
    setCartItems(prev =>
      prev
        .map(i =>
          i.book.id === id ? { ...i, quantity: i.quantity - 1 } : i
        )
        .filter(i => i.quantity > 0) // 👈 auto-remove at 0
    );
  };

  const clearCart = () => setCartItems([]);

  return (
    <CartContext.Provider value={{
      cartItems,
      addToCart,
      incrementQuantity,
      decrementQuantity,
      clearCart
    }}>
      {children}
    </CartContext.Provider>
  );
};

export const useCart = () => useContext(CartContext);


// import React, { createContext, useContext, useState } from "react";

// const CartContext = createContext();

// export const CartProvider = ({ children }) => {
//   const [cartItems, setCartItems] = useState([]);

//   // Add book to cart or increase quantity
//   const addToCart = (book) => {
//     setCartItems(prev => {
//       const existing = prev.find(item => item.book.id === book.id);
//       if (existing) {
//         return prev.map(item =>
//           item.book.id === book.id ? { ...item, quantity: item.quantity + 1 } : item
//         );
//       }
//       return [...prev, { book, quantity: 1 }];
//     });
//   };

//   // Remove a book completely
//   const removeFromCart = (bookId) => {
//     setCartItems(prev => prev.filter(item => item.book.id !== bookId));
//   };

//   // Increase quantity
//   const incrementQuantity = (bookId) => {
//     setCartItems(prev =>
//       prev.map(item =>
//         item.book.id === bookId ? { ...item, quantity: item.quantity + 1 } : item
//       )
//     );
//   };

//   // Decrease quantity
//  const decrementQuantity = (bookId) => {
//     setCartItems(prevItems => {
//         return prevItems.reduce((acc, item) => {
//             if (item.book.id === bookId) {
//                 const newQty = item.quantity - 1;
//                 // Remove item if quantity becomes 0
//                 if (newQty > 0) {
//                     acc.push({ ...item, quantity: newQty });
//                 }
//                 // if newQty <= 0, do not push → item removed
//             } else {
//                 acc.push(item);
//             }
//             return acc;
//         }, []);
//     });
// };

//   // Clear entire cart
//   const clearCart = () => setCartItems([]);

//   return (
//     <CartContext.Provider
//       value={{
//         cartItems,
//         addToCart,
//         removeFromCart,
//         incrementQuantity,
//         decrementQuantity,
//         clearCart,
//       }}
//     >
//       {children}
//     </CartContext.Provider>
//   );
// };

// export const useCart = () => useContext(CartContext);
