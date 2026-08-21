import Product from "../schema/productSchema.js";
export const getAllProducts = async () => {
    return await Product.find();
};
//# sourceMappingURL=productService.js.map