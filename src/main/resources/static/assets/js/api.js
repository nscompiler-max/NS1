async function apiRequest(path, method = "GET", data = null, useAuth = true) {
  const trimmedPath = String(path || "").trim();
  const normalizedPath = trimmedPath.startsWith("/") ? trimmedPath : `/${trimmedPath}`;
  const baseUrl = apiBaseUrl && apiBaseUrl.trim() ? apiBaseUrl.trim() : window.location.origin;
  const url = `${baseUrl}${normalizedPath}`;

  const options = {
    method,
    headers: {
      "Content-Type": "application/json",
      ...(useAuth ? getAuthHeaders() : {})
    }
  };

  if (data !== null && data !== undefined) {
    options.body = JSON.stringify(data);
  }

  const response = await fetch(url, options);
  if (!response.ok) {
    const errorText = await response.text();
    throw new Error(errorText || `API request failed: ${response.status}`);
  }
  return response.json();
}
