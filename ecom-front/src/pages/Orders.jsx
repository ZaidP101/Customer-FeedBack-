import { useEffect, useState } from "react";
import API from "../services/api";

function Orders() {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    API.get("/orders")
      .then(res => setOrders(res.data));
  }, []);

  return (
    <div>
      <h2>Orders</h2>

      {orders.map(order => (
        <div key={order.orderId}>
          <h3>Order #{order.orderId}</h3>
          <p>Total: ₹ {order.totalAmount}</p>

          {order.items.map(item => (
            <div key={item.productId}>
              {item.productName} - {item.quantity}
            </div>
          ))}
        </div>
      ))}
    </div>
  );
}

export default Orders;