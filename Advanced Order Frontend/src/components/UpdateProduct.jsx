import { useState, useEffect } from "react";
import { useParams } from "react-router-dom";
import axios from "axios";

const UpdateProduct = () => {
  const { id } = useParams();
  const [product, setProduct] = useState({});
  const [image, setImage] = useState(null);

  const [updateProduct, setUpdateProduct] = useState({
    id: null,
    name: "",
    description: "",
    brand: "",
    price: "",
    category: "",
    releaseDate: "",
    productAvailable: false,
    stockQuantity: "",
  });

  useEffect(() => {
    const fetchProduct = async () => {
      try {
        const response = await axios.get(`http://localhost:8080/api/product/${id}`);
        setProduct(response.data);
        setUpdateProduct(response.data);

        // Fetch existing image and convert into File
        const responseImage = await axios.get(
          `http://localhost:8080/api/product/${id}/image`,
          { responseType: "blob" }
        );

        const imageFile = new File(
          [responseImage.data],
          response.data.imageName,
          { type: responseImage.data.type }
        );

        setImage(imageFile);

      } catch (error) {
        console.error("Error fetching product:", error);
      }
    };

    fetchProduct();
  }, [id]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    const formData = new FormData();

    // ✔ ALWAYS send an image, either old image or new one
    formData.append("imageFile", image);

    formData.append(
      "product",
      new Blob([JSON.stringify(updateProduct)], { type: "application/json" })
    );

    axios
      .put(`http://localhost:8080/api/product/${id}`, formData, {
        headers: { "Content-Type": "multipart/form-data" },
      })
      .then(() => alert("Product updated successfully!"))
      .catch((error) => {
        console.error("Error updating product:", error);
        alert("Failed to update product.");
      });
  };

  const handleChange = (e) => {
    const { name, value } = e.target;
    setUpdateProduct({ ...updateProduct, [name]: value });
  };

  const handleImageChange = (e) => {
    if (e.target.files && e.target.files[0]) {
      setImage(e.target.files[0]); // replace existing image
    }
  };

  return (
    <div style={{ marginTop: "7rem" }}>
      <h1>Update Product</h1>

      <form onSubmit={handleSubmit} className="row g-3">
        <div className="col-md-6">
          <label>Name</label>
          <input
            type="text"
            className="form-control"
            name="name"
            value={updateProduct.name}
            onChange={handleChange}
          />
        </div>

        <div className="col-md-6">
          <label>Brand</label>
          <input
            type="text"
            className="form-control"
            name="brand"
            value={updateProduct.brand}
            onChange={handleChange}
          />
        </div>

        <div className="col-12">
          <label>Description</label>
          <input
            type="text"
            className="form-control"
            name="description"
            value={updateProduct.description}
            onChange={handleChange}
          />
        </div>

        <div className="col-5">
          <label>Price</label>
          <input
            type="number"
            className="form-control"
            name="price"
            value={updateProduct.price}
            onChange={handleChange}
          />
        </div>

        <div className="col-md-6">
          <label>Category</label>
          <select
            className="form-select"
            name="category"
            value={updateProduct.category}
            onChange={handleChange}
          >
            <option value="">Select category</option>
            <option value="Laptop">Laptop</option>
            <option value="Headphone">Headphone</option>
            <option value="Mobile">Mobile</option>
            <option value="Electronics">Electronics</option>
            <option value="Toys">Toys</option>
            <option value="Fashion">Fashion</option>
          </select>
        </div>

        <div className="col-md-4">
          <label>Stock Quantity</label>
          <input
            type="number"
            className="form-control"
            name="stockQuantity"
            value={updateProduct.stockQuantity}
            onChange={handleChange}
          />
        </div>

        <div className="col-md-8">
          <label>Image</label>
          <img
            src={image ? URL.createObjectURL(image) : ""}
            alt="preview"
            style={{ width: "100%", height: "180px", objectFit: "cover" }}
          />

          <input type="file" className="form-control" onChange={handleImageChange} />
        </div>

        <div className="col-12">
          <input
            type="checkbox"
            className="form-check-input"
            checked={updateProduct.productAvailable}
            onChange={(e) =>
              setUpdateProduct({ ...updateProduct, productAvailable: e.target.checked })
            }
          />
          <label> Product Available </label>
        </div>

        <button className="btn btn-primary mt-3">Update</button>
      </form>
    </div>
  );
};

export default UpdateProduct;
