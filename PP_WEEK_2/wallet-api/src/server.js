import express from "express"
import {Pool} from "pg"
import dotenv from "dotenv"

dotenv.config({path: "./.env"});

const app = express();
const PORT = 5000;
app.use(express.json())

const pool =  new Pool(
    {
        host : process.env.DB_HOST,
        port : process.env.DB_PORT,
        database : process.env.DB_NAME,
        user : process.env.DB_USER,
        password : process.env.DB_PASSWORD
    }
);

pool.on("connect",()=>{
     console.log("Database connected successfully");
});

pool.on("error",(err)=>{
    console.log("Error in database connection",err);
});

app.get("/",(req,res) => {

    res.status(200).json({
        success : true,
        message : "wallet app is running"
    })
});

app.get("/user", async (req,res) => {
   
    try{

     const result = await pool.query("SELECT * FROM users ORDER BY user_id");
     res.status(200).json({
        success : true,
        message : "users fetched successfully",
        data : result.rows
     })
    
    } catch (error) {
        console.error("Error fetching users", error);
        res.status(500).json({
            success : false,
            message : "Error fetching users 😅",
            data : null
        })
    }

});


app.post("/user",async (req,res) => {
    
    const {name , email , phone } = req.body;
    if(!name || !email ||!phone) 
    {
        console.error("input field is missing ... ");

        return res.status(400).json({
            success : false,
            message : "input field is missing ... ",
            data : null
        })
    }

    try{
         
        const result = await pool.query("INSERT INTO users (name, email, phone) VALUES ($1, $2, $3) RETURNING *",
        [name, email, phone] );
     
      res.status(201).json(
        {
            success :true,
            message : "new user created ",
            data :  result.rows[0]
        }
      );
    }catch(error)
    {
        console.error("user creation failed", error);
        
        return res.status(500).json({
            success : false,
            message : "try again ... ",
            data : null
        })
    }
});

app.post("/transaction",async (req,res) => {
    const {user_id , amount , type } = req.body;
    if(!user_id || !amount || !type) 
    {
        console.error("input field is missing ... ");

        return res.status(400).json({
            success : false,
            message : "input field is missing ... ",
            data : null
        })
    }

    try{
         
        const result = await pool.query("INSERT INTO transactions (user_id, amount, type) VALUES ($1, $2, $3) RETURNING *",
        [user_id, amount, type] );
     
      res.status(201).json(
        {
            success :true,
            message : "new transaction created ",
            data :  result.rows[0]
        }
      );
    }catch(error)
    {
        console.error("transaction creation failed", error);
        
        return res.status(500).json({
            success : false,
            message : "try again ... ",
            data : null
        })
    }
});

app.listen(PORT,()=> console.log(`server is running on Port ${PORT}`));