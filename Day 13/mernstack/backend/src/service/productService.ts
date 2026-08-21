import Product from "../schema/productSchema.js";
import IProduct from "../model/product.js";

export const getAllProducts = async(): Promise<IProduct[]>=>{
    return await Product.find();
}
