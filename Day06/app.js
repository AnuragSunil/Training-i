// Import the Express framework
// Express is a Node.js framework used to build web servers and REST APIs easily.
const express = require("express");

// Import the built-in path module
// Used to safely create file paths that work on Windows, Linux, and macOS.
const path = require("path");

// Create an Express application (our web server)
const app = express();

/*
 * Middleware
 * ----------
 * Middleware is a function that runs BEFORE a request reaches a route.
 *
 * express.json() automatically converts incoming JSON data
 * into a JavaScript object and stores it inside req.body.
 *
 * Without this middleware:
 * req.body === undefined
 */
app.use(express.json());

/*
 * GET Route
 * ---------
 * Syntax:
 * app.get(route, callback)
 *
 * A GET request is generally used to retrieve data or pages.
 *
 * When the browser visits:
 * http://localhost:8000/
 *
 * this route executes.
 */
app.get("/", (req, res) => {

    /*
     * res.sendFile()
     * --------------
     * Sends an HTML file to the browser.
     *
     * __dirname
     * ----------
     * Gives the absolute path of the current folder
     * where server.js exists.
     *
     * path.join()
     * -----------
     * Combines folder names into a proper path.
     * Prevents path errors on different operating systems.
     */
    res.sendFile(
        path.join(__dirname, "..", "Day01", "login", "index.html")
    );
});


/*
 * POST Route
 * ----------
 * POST requests are used when the client sends data
 * to the server.
 *
 * In our case:
 * Browser
 *      ↓
 * fetch("/login")
 *      ↓
 * Express Server
 */
app.post("/login", (req, res) => {

    /*
     * Object Destructuring
     * --------------------
     * Instead of:
     *
     * req.body.email
     * req.body.password
     *
     * we directly extract the values.
     */

    const {
        firstName,
        lastName,
        email,
        dob,
        password
    } = req.body;


    /*
     * Dummy Database
     * --------------
     * Hardcoded credentials used only for practice.
     *
     * Later these values will come from
     * MySQL / MongoDB / PostgreSQL.
     */
    const validEmail = "anurag@gmail.com";
    const validPassword = "123456";


    /*
     * Print received data in the Node.js terminal.
     * Useful for debugging.
     */
    console.log("Received Data:");
    console.log({
        firstName,
        lastName,
        email,
        dob,
        password
    });


    /*
     * Authentication
     * --------------
     * Compare the received credentials
     * with our stored credentials.
     */
    if (email === validEmail && password === validPassword) {

        /*
         * res.json()
         * ----------
         * Sends a JSON response to the browser.
         *
         * Express automatically converts the object
         * into JSON format.
         */
        res.json({
            success: true,
            message: "Login Successful!"
        });

    } else {

        res.json({
            success: false,
            message: "Invalid Email or Password!"
        });

    }

});


/*
 * Starts the server.
 *
 * Syntax:
 * app.listen(PORT, callback)
 *
 * Port:
 * A communication endpoint through which
 * the browser and server communicate.
 *
 * Open:
 * http://localhost:8000
 */
app.listen(8000, () => {
    console.log("Server Started at http://localhost:8000");
});