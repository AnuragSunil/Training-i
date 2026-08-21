import express from "express";
const router = express.Router();
import { getAllProducts } from "../service/productService.js";
router.route("/").get(async (req, res) => {
    const products = await getAllProducts();
    res.json(products);
});
export default router;
//# sourceMappingURL=productRouter.js.map