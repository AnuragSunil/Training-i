/*
|--------------------------------------------------------------------------
| Load Environment Variables
|--------------------------------------------------------------------------
|
| require("dotenv")
| -----------------
| Loads the dotenv package.
|
| .config()
| ---------
| Reads the .env file and stores all variables inside process.env.
|
| Example:
| .env
| PORT=8000
|
| becomes
|
| process.env.PORT
|
| IMPORTANT:
| This should usually be the FIRST line because the rest of the program
| may depend on these variables.
*/
require("dotenv").config({
    path: path.join(__dirname, ".env"),
});


/*
|--------------------------------------------------------------------------
| Import Express
|--------------------------------------------------------------------------
|
| require("express")
|
| Loads the Express library from node_modules.
|
| Node.js itself only provides the HTTP module.
| Express is a framework built on top of Node that makes creating servers
| much easier.
|
| This talks to:
|
| node_modules
|      ↓
| express package
*/
const express = require("express");


/*
|--------------------------------------------------------------------------
| Import Database Connection Function
|--------------------------------------------------------------------------
|
| "./db"
|
| "./" means "look in the current folder."
|
| Node opens db.js
| executes it once
| gets whatever db.js exported
|
| db.js exported:
|
| module.exports = connectDB;
|
| therefore
|
| connectDB
|
| now refers to that function.
|
| This talks to:
|
| index.js
|      ↓
| db.js
*/
const connectDB = require("./db");


/*
|--------------------------------------------------------------------------
| Import Body Parser
|--------------------------------------------------------------------------
|
| body-parser is middleware.
|
| Middleware is code that runs BEFORE your routes.
|
| It helps convert incoming form data into JavaScript objects.
|
| NOTE:
| express.json() already handles JSON.
|
| bodyParser.urlencoded()
| handles HTML form submissions.
*/
const bodyParser = require("body-parser");


/*
|--------------------------------------------------------------------------
| Import Quiz Model
|--------------------------------------------------------------------------
|
| "./models/quiz"
|
| Node opens quiz.js
|
| quiz.js exports:
|
| module.exports = { Quiz };
|
| We use object destructuring
|
| { Quiz }
|
| because quiz.js exported an object.
|
| Quiz is a Mongoose Model.
|
| Think of it as:
|
| "This class represents the quizzes collection."
|
| This talks to:
|
| index.js
|      ↓
| quiz.js
|      ↓
| mongoose
*/
const { Quiz } = require("./models/quiz");


/*
|--------------------------------------------------------------------------
| Create Express Application
|--------------------------------------------------------------------------
|
| express()
|
| Creates the web server.
|
| Every route
|
| app.get()
| app.post()
| app.put()
|
| belongs to this app.
*/
const app = express();


/*
|--------------------------------------------------------------------------
| Read Port Number
|--------------------------------------------------------------------------
|
| Reads PORT from process.env
|
| .env
|
| PORT=8000
|
| becomes
|
| process.env.PORT
*/
const port = process.env.PORT;


/*
|--------------------------------------------------------------------------
| Middleware
|--------------------------------------------------------------------------
|
| express.json()
|
| Converts incoming JSON into a JavaScript object.
|
| Without this:
|
| req.body === undefined
|
| Example:
|
| Thunder Client
|
| {
|   "title":"Java"
| }
|
| becomes
|
| req.body.title
|
| This middleware runs BEFORE every request.
*/
app.use(express.json());


/*
|--------------------------------------------------------------------------
| HTML Form Middleware
|--------------------------------------------------------------------------
|
| Handles data submitted by HTML forms.
|
| Example:
|
| name=Anurag&age=23
|
| becomes
|
| req.body.name
| req.body.age
*/
app.use(bodyParser.urlencoded({ extended: true }));


/*
|--------------------------------------------------------------------------
| Connect to MongoDB
|--------------------------------------------------------------------------
|
| Calls connectDB()
|
| connectDB()
| lives inside db.js
|
| db.js
|      ↓
| mongoose.connect()
|      ↓
| MongoDB Server
|
| Since connect() is asynchronous,
| it returns a Promise.
|
| .then()
|
| runs after successful connection.
|
| .catch()
|
| runs if connection fails.
*/
connectDB()
    .then(() => {
        console.log("Database connection established");
    })
    .catch((err) => {
        console.error("Database connection error:", err);
    });


/*
|--------------------------------------------------------------------------
| GET Route
|--------------------------------------------------------------------------
|
| GET requests retrieve data.
|
| URL:
|
| http://localhost:8000/getAllQuizzes
|
| When Thunder Client or Browser visits this URL,
| this callback executes.
*/
app.get("/getAllQuizzes", async (req, res) => {

    /*
    |--------------------------------------------------------------------------
    | Quiz.find()
    |--------------------------------------------------------------------------
    |
    | Quiz is the Mongoose Model.
    |
    | find()
    |
    | asks MongoDB:
    |
    | "Give me every document in the quizzes collection."
    |
    | Flow:
    |
    | Browser
    |      ↓
    | Express Route
    |      ↓
    | Quiz.find()
    |      ↓
    | Mongoose
    |      ↓
    | MongoDB
    */
    Quiz.find()

        /*
        |--------------------------------------------------------------------------
        | .then()
        |--------------------------------------------------------------------------
        |
        | Executes after MongoDB returns the data.
        */
        .then(quizzes => {

            /*
            |--------------------------------------------------------------------------
            | res.json()
            |--------------------------------------------------------------------------
            |
            | Sends the retrieved quizzes back
            | to the client as JSON.
            */
            res.json(quizzes);
        });

});


/*
|--------------------------------------------------------------------------
| POST Route
|--------------------------------------------------------------------------
|
| POST requests CREATE new data.
|
| URL:
|
| POST /createQuiz
|
| Thunder Client sends JSON.
*/
app.post("/createQuiz", async (req, res) => {


    /*
    |--------------------------------------------------------------------------
    | Object Destructuring
    |--------------------------------------------------------------------------
    |
    | Instead of:
    |
    | req.body.title
    | req.body.description
    |
    | we extract them into variables.
    */
    const { title, description } = req.body;


    /*
    |--------------------------------------------------------------------------
    | Create Document
    |--------------------------------------------------------------------------
    |
    | new Quiz(...)
    |
    | Creates a NEW document.
    |
    | Nothing is saved yet.
    |
    | It only exists in RAM.
    */
    const newQuiz = new Quiz({

        title,

        description,

    });


    /*
    |--------------------------------------------------------------------------
    | save()
    |--------------------------------------------------------------------------
    |
    | Actually inserts the document
    | into MongoDB.
    |
    | Flow:
    |
    | new Quiz()
    |      ↓
    | save()
    |      ↓
    | mongoose
    |      ↓
    | mongodb
    */
    newQuiz.save()

        /*
        |--------------------------------------------------------------------------
        | Success
        |--------------------------------------------------------------------------
        */
        .then(savedQuiz => {

            /*
            |--------------------------------------------------------------------------
            | Return inserted document
            |--------------------------------------------------------------------------
            */
            res.json(savedQuiz);

        })

        /*
        |--------------------------------------------------------------------------
        | Failure
        |--------------------------------------------------------------------------
        */
        .catch(err => {

            res.status(500).json({

                error: "Failed to create quiz"

            });

        });

});


/*
|--------------------------------------------------------------------------
| Start Server
|--------------------------------------------------------------------------
|
| app.listen()
|
| Opens Port 8000.
|
| Browser
|
| http://localhost:8000
|
| can now communicate with Express.
|
| Flow:
|
| Browser
|      ↓
| Port 8000
|      ↓
| Express
*/
app.listen(port, () =>

    console.log(`Example app listening on port ${port}!`)

);