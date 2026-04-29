import { useEffect, useState } from "react";

function LearnerForm({ learner, onSave, onCancel }) {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [course, setCourse] = useState("");

  useEffect(() => {
    if (learner) {
      setName(learner.name || "");
      setEmail(learner.email || "");
      setCourse(learner.course || "");
    } else {
      setName("");
      setEmail("");
      setCourse("");
    }
  }, [learner]);

  const handleSubmit = (event) => {
    event.preventDefault();
    onSave({ name: name.trim(), email: email.trim(), course: course.trim() });
  };

  return (
    <div className="card form-card">
      <h2>{learner ? "Edit Learner" : "New Learner"}</h2>
      <form onSubmit={handleSubmit}>
        <label>
          Name
          <input
            type="text"
            value={name}
            onChange={(event) => setName(event.target.value)}
            placeholder="Enter full name"
            required
          />
        </label>

        <label>
          Email
          <input
            type="email"
            value={email}
            onChange={(event) => setEmail(event.target.value)}
            placeholder="Enter email address"
            required
          />
        </label>

        <label>
          Course
          <input
            type="text"
            value={course}
            onChange={(event) => setCourse(event.target.value)}
            placeholder="Enter course name"
            required
          />
        </label>

        <div className="form-actions">
          <button type="submit" className="btn primary">
            {learner ? "Update" : "Create"} Learner
          </button>
          {learner && (
            <button type="button" className="btn secondary" onClick={onCancel}>
              Cancel
            </button>
          )}
        </div>
      </form>
    </div>
  );
}

export default LearnerForm;
