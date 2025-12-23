# Java Client-Server Echo Application

## 📌 Description
Ce projet est une application Java simple basée sur le modèle **client–serveur** en utilisant les **sockets**.
Le client envoie un message au serveur, et le serveur renvoie exactement le même message (echo).
La communication reste active jusqu’à ce que le client envoie le message `exit`.

---

## 🗂️ Structure du projet

TP-6/
│
├── client/
│   └── Client.java
│
└── server/
    ├── Server.java
    └── ClientHandler.java

---

## ⚙️ Fonctionnement

- Le **serveur** écoute sur un port donné.
- Chaque client connecté est géré par un **ClientHandler** (thread).
- Le **client** :
  - saisit un message depuis le clavier
  - l’envoie au serveur
  - reçoit la réponse du serveur (le même message)

---

## ▶️ Exécution du projet

### 1️⃣ Compiler les fichiers
```bash
javac server/*.java
javac client/*.java
2️⃣ Lancer le serveur
bash
Copier le code
java server.Server
3️⃣ Lancer le client (dans un autre terminal)
bash
Copier le code
java client.Client
🛑 Arrêt de la communication
Tape exit côté client pour fermer la connexion.

🧠 Concepts utilisés
Sockets Java (Socket, ServerSocket)

Entrées / sorties (BufferedReader, PrintWriter)

Threads

Communication client–serveur

👨‍🎓 Auteur
Zakaria Sabah
Projet académique – BTS Informatique

yaml
Copier le code

---

## 📝 Description du repository (GitHub)

**Short description (1 ligne)**  
> Simple Java client-server socket application where the server echoes messages sent by the client.

**Description longue**  
> This project demonstrates a basic client-server communication using Java sockets.  
> The client sends messages to the server, and the server responds by echoing the same message back.  
> The connection remains active until the client sends the keyword `exit`.

---

## 📦 Nom du repository (recommandé)

- `java-client-server-echo`
- `java-socket-client-server`
- `client-server-java-tp`

Si tu veux, je peux aussi te :
- ✔️ corriger ton code  
- ✔️ ajouter des commentaires professionnels  
- ✔️ créer une version **serveur toujours actif + multi-clients**  
- ✔️ adapter le README exactement selon la consigne de ton prof