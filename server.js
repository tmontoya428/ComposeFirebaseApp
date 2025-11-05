// server.js
const express = require("express");
const cors = require("cors");
const bodyParser = require("body-parser");

const app = express();
app.use(cors());
app.use(bodyParser.json());

const users = [];

// ✅ Ruta POST: recibe name y email
app.post("/users", (req, res) => {
  const { name, email } = req.body;

  // Validar datos
  if (!name || !email) {
    return res.status(400).json({ message: "Faltan campos" });
  }

  // Crear usuario
  const user = { id: users.length + 1, name, email };
  users.push(user);

  // 👀 Mostrar en consola lo que llega
  console.log("📩 Nuevo usuario recibido:");
  console.log(user);

  // Responder al cliente
  res.json({ message: "Usuario agregado correctamente", user });
});

// ✅ Ruta GET: devuelve todos los usuarios guardados
app.get("/users", (req, res) => {
  res.json(users);
});

// Iniciar servidor
const PORT = 3000;
app.listen(PORT, () => console.log(`✅ Servidor corriendo en http://localhost:${PORT}`));
