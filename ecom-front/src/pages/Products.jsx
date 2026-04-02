import { useEffect, useState } from "react";
import API from "../services/api";
import { useNavigate } from "react-router-dom";

function Products() {
  const [products, setProducts] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    API.get("/products/available")
      .then(res => setProducts(res.data));
  }, []);

  const addToCart = async (id) => {
    await API.post(`/cart/add?productId=${id}&quantity=1`);
    alert("Added to cart");
  };

  return (
    <div>
      <h2>Products</h2>

      <button onClick={() => navigate("/cart")}>Go to Cart</button>

      {products.map(p => (
        <div key={p.id}>
          <h3>{p.name}</h3>
          <p>₹ {p.price}</p>
          <button onClick={() => addToCart(p.id)}>Add</button>
        </div>
      ))}
    </div>
  );
}

export default Products;