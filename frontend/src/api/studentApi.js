const API_BASE = "/learners";

const parseJson = async (text) => {
  if (!text) {
    return null;
  }
  try {
    return JSON.parse(text);
  } catch {
    return text;
  }
};

const handleResponse = async (response) => {
  const text = await response.text();
  const body = await parseJson(text);
  if (!response.ok) {
    const message =
      body?.message || body?.error || text || "API request failed";
    throw new Error(message);
  }
  return response.status === 204 ? null : body;
};

export const fetchLearners = () => fetch(API_BASE).then(handleResponse);

export const createLearner = (learner) =>
  fetch(API_BASE, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(learner),
  }).then(handleResponse);

export const updateLearner = (id, learner) =>
  fetch(`${API_BASE}/${id}`, {
    method: "PUT",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(learner),
  }).then(handleResponse);

export const deleteLearner = (id) =>
  fetch(`${API_BASE}/${id}`, {
    method: "DELETE",
  }).then(handleResponse);
