const express = require("express");
const path = require("path");

const app = express();

app.use(express.json());    

app.get("/start", (req, res) => {
    res.sendFile(path.join(__dirname, "..", "Day01", "login", "index.html"));
});

app.post("/login", (req, res) => {

    const { email, password } = req.body;

    const validEmail = "anurag@gmail.com";
    const validPassword = "123456";

    if (email === validEmail && password === validPassword) {
        res.json({
            success: true,
            message: "Login Successful"
        });
    } else {
        res.json({
            success: false,
            message: "Invalid Email or Password"
        });
    }
});

app.listen(8000, () => {
    console.log("Server Started");
});