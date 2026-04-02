import { useEffect, useState } from "react";
import API from "../services/api";
import { useNavigate } from "react-router-dom";

function Cart() {
  const [cart, setCart] = useState(null);
  const navigate = useNavigate();

  const loadCart = () => {
    API.get("/cart").then(res => setCart(res.data));
  };

  useEffect(() => {
    loadCart();
  }, []);

  const removeItem = async (id) => {
    await API.delete(`/cart/remove/${id}`);
    loadCart();
  };

  const placeOrder = async () => {
    await API.post("/orders/place");
    alert("Order placed!");
    loadCart();
  };

  return (
    <div>
      <h2>Cart</h2>

      {cart?.items?.map(item => (
        <div key={item.productId}>
          {item.productName} - {item.quantity}
          <button onClick={() => removeItem(item.productId)}>Remove</button>
        </div>
      ))}

      <h3>Total: ₹ {cart?.totalAmount}</h3>

      <button onClick={placeOrder}>Place Order</button>
      <button onClick={() => navigate("/orders")}>View Orders</button>
    </div>
  );
}

export default Cart;