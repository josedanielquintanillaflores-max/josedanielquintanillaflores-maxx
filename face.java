// Publicar en el feed
const postBtn = document.getElementById("postBtn");
const postText = document.getElementById("postText");
const postsContainer = document.getElementById("postsContainer");

postBtn.addEventListener("click", () => {
  if (postText.value.trim() !== "") {
    const post = document.createElement("div");
    post.classList.add("post");
    post.innerHTML = `
      <div class="post-header">
        <img src="https://via.placeholder.com/40" alt="Perfil">
        <div>
          <strong>Tú</strong><br>
          <small>Hace un momento</small>
        </div>
      </div>
      <p>${postText.value}</p>
      <div class="post-actions">👍 Me gusta  ❤️ Me encanta  💬 Comentar</div>
    `;
    postsContainer.prepend(post);
    postText.value = "";
  }
});

// Chat
const chatBox = document.getElementById("chatBox");
const chatName = document.getElementById("chatName");
const chatMessages = document.getElementById("chatMessages");
const chatInput = document.getElementById("chatInput");

function openChat(name) {
  chatBox.classList.remove("hidden");
  chatName.textContent = name;
  chatMessages.innerHTML = `<p><em>Estás chateando con ${name}</em></p>`;
}

function closeChat() {
  chatBox.classList.add("hidden");
}

function sendMessage() {
  if (chatInput.value.trim() !== "") {
    const msg = document.createElement("p");
    msg.textContent = "Tú: " + chatInput.value;
    chatMessages.appendChild(msg);
    chatMessages.scrollTop = chatMessages.scrollHeight;
    chatInput.value = "";
  }
}
