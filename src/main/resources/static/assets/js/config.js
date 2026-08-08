const apiBaseUrl = ""; // set your Render backend URL here, for example: "https://your-backend.onrender.com"
const authTokenKey = "nscompiler_token";
const authUserKey = "nscompiler_user";
const authRoleKey = "nscompiler_role";

function getAuthHeaders() {
  const token = localStorage.getItem(authTokenKey) || localStorage.getItem("ns_auth_token");
  return token ? { Authorization: `Bearer ${token}` } : {};
}

function saveUserSession({ token, userId, name, role }) {
  const normalizedUserId = String(userId || "").trim().toUpperCase();
  const normalizedRole = String(role || "").trim().toUpperCase();
  const normalizedName = String(name || normalizedUserId || "").trim();

  localStorage.setItem(authTokenKey, token);
  localStorage.setItem("ns_auth_token", token);
  localStorage.setItem(authUserKey, JSON.stringify({ userId: normalizedUserId, name: normalizedName, role: normalizedRole }));
  localStorage.setItem("ns_current_user", JSON.stringify({ userId: normalizedUserId, name: normalizedName, role: normalizedRole }));
  localStorage.setItem(authRoleKey, normalizedRole);
  localStorage.setItem("ns_user_id", normalizedUserId);
  localStorage.setItem("name", normalizedName);
  if (normalizedRole === "MANAGER") {
    localStorage.setItem("ns_manager_id", normalizedUserId);
  }
}

function clearUserSession() {
  localStorage.removeItem(authTokenKey);
  localStorage.removeItem("ns_auth_token");
  localStorage.removeItem(authUserKey);
  localStorage.removeItem("ns_current_user");
  localStorage.removeItem(authRoleKey);
  localStorage.removeItem("ns_user_id");
  localStorage.removeItem("ns_manager_id");
  localStorage.removeItem("name");
}

function getCurrentUser() {
  const user = localStorage.getItem(authUserKey) || localStorage.getItem("ns_current_user");
  try {
    return user ? JSON.parse(user) : null;
  } catch (error) {
    return null;
  }
}

function getCurrentRole() {
  return localStorage.getItem(authRoleKey);
}

function requireAuth(allowedRoles = []) {
  const user = getCurrentUser();
  if (!user || !user.role) {
    window.location.href = "/login.html";
    return null;
  }
  if (allowedRoles.length && !allowedRoles.includes(user.role)) {
    window.location.href = "/login.html";
    return null;
  }
  return user;
}

function logout() {
  clearUserSession();
  window.location.href = "/login.html";
}

function getApiBaseUrl() {
  return apiBaseUrl && apiBaseUrl.trim() ? apiBaseUrl.trim() : window.location.origin;
}

function initAiChatBot() {
  if (document.getElementById('ns-ai-chatbot')) return;

  const style = document.createElement('style');
  style.textContent = `
    #ns-ai-chatbot { position: fixed; right: 24px; bottom: 24px; width: 340px; max-width: calc(100vw - 32px); z-index: 9999; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
    #ns-ai-chatbot * { box-sizing: border-box; }
    #ns-ai-chatbot .ns-ai-button { width: 56px; height: 56px; border-radius: 50%; border: none; cursor: pointer; background: linear-gradient(135deg, #D4AF37, #F3E5AB); color: #050814; font-size: 1rem; font-weight: 700; box-shadow: 0 14px 32px rgba(0, 0, 0, 0.24); display: grid; place-items: center; }
    #ns-ai-chatbot .ns-ai-panel { position: absolute; right: 0; bottom: 72px; width: 100%; transform: translateY(12px); background: rgba(10, 17, 40, 0.98); border: 1px solid rgba(212, 175, 55, 0.22); border-radius: 18px; overflow: hidden; backdrop-filter: blur(10px); box-shadow: 0 24px 48px rgba(0, 0, 0, 0.28); display: flex; flex-direction: column; max-height: 500px; min-height: 260px; opacity: 0; visibility: hidden; transition: opacity 240ms ease, transform 240ms ease, visibility 240ms ease;
    }
    #ns-ai-chatbot.open .ns-ai-panel { opacity: 1; visibility: visible; transform: translateY(0); }
    #ns-ai-chatbot .ns-ai-header { display: flex; align-items: center; justify-content: space-between; padding: 14px 16px; background: linear-gradient(135deg, rgba(212, 175, 55, 0.15), rgba(255, 255, 255, 0.08)); color: #F3E5AB; }
    #ns-ai-chatbot .ns-ai-title { font-weight: 700; font-size: 0.95rem; letter-spacing: 0.02em; }
    #ns-ai-chatbot .ns-ai-close { border: none; background: transparent; color: #F3E5AB; font-size: 1.3rem; cursor: pointer; line-height: 1; }
    #ns-ai-chatbot .ns-ai-body { flex: 1; padding: 12px 14px 0; overflow-y: auto; }
    #ns-ai-chatbot .ns-ai-message { margin-bottom: 12px; padding: 10px 12px; border-radius: 14px; line-height: 1.5; font-size: 0.92rem; }
    #ns-ai-chatbot .ns-ai-message.user { background: rgba(255, 255, 255, 0.08); color: #fff; text-align: right; }
    #ns-ai-chatbot .ns-ai-message.assistant { background: rgba(255, 255, 255, 0.06); color: #E8EAF6; }
    #ns-ai-chatbot .ns-ai-message.system { background: rgba(212, 175, 55, 0.12); color: #F3E5AB; font-size: 0.85rem; }
    #ns-ai-chatbot .ns-ai-form { display: flex; gap: 8px; padding: 12px 14px 14px; border-top: 1px solid rgba(255,255,255,0.08); }
    #ns-ai-chatbot .ns-ai-input { flex: 1; min-height: 42px; border-radius: 12px; border: 1px solid rgba(255,255,255,0.12); background: rgba(255,255,255,0.05); color: #fff; padding: 10px 12px; outline: none; }
    #ns-ai-chatbot .ns-ai-submit { border: none; border-radius: 12px; padding: 0 16px; min-width: 80px; background: #D4AF37; color: #050814; cursor: pointer; font-weight: 700; }
    @media (max-width: 520px) {
      #ns-ai-chatbot { right: 16px; bottom: 16px; width: calc(100vw - 32px); }
      #ns-ai-chatbot .ns-ai-panel { bottom: 68px; }
    }
  `;
  document.head.appendChild(style);

  const widget = document.createElement('div');
  widget.id = 'ns-ai-chatbot';
  widget.innerHTML = `
    <button type="button" class="ns-ai-button" id="nsAiToggle" aria-label="Open NS AI chat">AI</button>
    <div class="ns-ai-panel" id="nsAiPanel">
      <div class="ns-ai-header">
        <div class="ns-ai-title">NS AI Assistant</div>
        <button type="button" class="ns-ai-close" id="nsAiClose" aria-label="Close chat">×</button>
      </div>
      <div class="ns-ai-body" id="nsAiMessages">
        <div class="ns-ai-message system">Ask a question and NS AI will answer or escalate unresolved issues to management.</div>
      </div>
      <form class="ns-ai-form" id="nsAiForm">
        <input type="text" id="nsAiInput" class="ns-ai-input" placeholder="Ask NS AI..." autocomplete="off" />
        <button type="submit" class="ns-ai-submit">Send</button>
      </form>
    </div>
  `;
  document.body.appendChild(widget);

  const toggle = document.getElementById('nsAiToggle');
  const closeBtn = document.getElementById('nsAiClose');
  const form = document.getElementById('nsAiForm');
  const messages = document.getElementById('nsAiMessages');

  function scrollMessages() {
    messages.scrollTop = messages.scrollHeight;
  }

  function addMessage(text, type) {
    const messageEl = document.createElement('div');
    messageEl.className = `ns-ai-message ${type}`;
    messageEl.textContent = text;
    messages.appendChild(messageEl);
    scrollMessages();
  }

  async function handleAiSubmit(event) {
    event.preventDefault();
    const input = document.getElementById('nsAiInput');
    const question = input.value.trim();
    if (!question) return;
    addMessage(question, 'user');
    input.value = '';
    addMessage('Thinking…', 'assistant');
    const loader = messages.lastElementChild;

    try {
      const currentUser = getCurrentUser();
      const response = await fetch(`${getApiBaseUrl()}/api/ai/doubt`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          ...getAuthHeaders()
        },
        body: JSON.stringify({
          userId: currentUser?.userId || 'GUEST',
          question
        })
      });

      if (!response.ok) {
        throw new Error('AI service not available.');
      }

      const payload = await response.json();
      if (loader && loader.classList.contains('assistant')) {
        loader.textContent = payload.answer || 'NS AI is processing your request.';
      } else {
        addMessage(payload.answer || 'NS AI is processing your request.', 'assistant');
      }
      if (payload.queuedForReview) {
        addMessage('This question has been forwarded to the manager review queue.', 'system');
      }
    } catch (error) {
      if (loader && loader.classList.contains('assistant')) {
        loader.textContent = error.message || 'Unable to contact NS AI.';
      }
    }
  }

  toggle.addEventListener('click', () => {
    widget.classList.toggle('open');
    if (widget.classList.contains('open')) {
      document.getElementById('nsAiInput').focus();
    }
  });

  closeBtn.addEventListener('click', () => {
    widget.classList.remove('open');
  });

  form.addEventListener('submit', handleAiSubmit);
}

window.addEventListener('DOMContentLoaded', initAiChatBot);
