import IProduct from "../model/products.js";
import mongoose from "mongoose";

const productSchema = new mongoose.Schema<IProduct>({
  id: { type: mongoose.Schema.Types.ObjectId, required: true },
  name: { type: String, required: true },
  description: { type: String, required: true },
  price: { type: Number, required: true },
  productCode: { type: String, required: true },
  rating: { type: Number, required: true },
  imageUrl: { type: String, required: true },
  productAvailable: { type: String, required: true }
});

const Product = mongoose.model<IProduct>("Product", productSchema);

export default Product;