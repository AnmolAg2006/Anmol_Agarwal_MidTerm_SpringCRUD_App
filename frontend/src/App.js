import { useEffect, useState } from "react";
import LearnerForm from "./components/LearnerForm";
import LearnerTable from "./components/LearnerTable";
import {
  createLearner,
  deleteLearner,
  fetchLearners,
  updateLearner,
} from "./api/learnerApi";

function App() {
  const [learners, setLearners] = useState([]);
  const [selectedLearner, setSelectedLearner] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const loadLearners = async () => {
    setLoading(true);
    try {
      const data = await fetchLearners();
      setLearners(data);
      setError("");
    } catch (err) {
      setError(`Unable to load learner data. ${err.message || ""}`.trim());
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadLearners();
  }, []);

  const handleSave = async (learner) => {
    try {
      if (selectedLearner) {
        await updateLearner(selectedLearner.id, learner);
      } else {
        await createLearner(learner);
      }
      setSelectedLearner(null);
      await loadLearners();
      setError("");
    } catch (err) {
      setError(`Unable to save learner. ${err.message || ""}`.trim());
    }
  };

  const handleEdit = (learner) => {
    setSelectedLearner(learner);
    setError("");
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this learner?")) {
      return;
    }

    try {
      await deleteLearner(id);
      await loadLearners();
      setError("");
      if (selectedLearner?.id === id) {
        setSelectedLearner(null);
      }
    } catch (err) {
      setError(`Unable to delete learner. ${err.message || ""}`.trim());
    }
  };

  const handleCancel = () => {
    setSelectedLearner(null);
    setError("");
  };

  return (
    <div className="app-shell">
      <header>
        <div className="hero-copy">
          <span className="eyebrow">Learner Dashboard</span>
          <h1>Manage learners with confidence</h1>
          <p>
            Create, update, and remove learners using a clean interface built on
            React and a Spring Boot JDBC backend.
          </p>
        </div>
        <div className="hero-glow" />
      </header>

      <div className="status-grid">
        <article className="status-card">
          <span>Total learners</span>
          <strong>{learners.length}</strong>
        </article>
        <article className="status-card">
          <span>Status</span>
          <strong>{loading ? "Refreshing..." : "Ready"}</strong>
        </article>
        <article className="status-card">
          <span>Mode</span>
          <strong>{selectedLearner ? "Edit" : "Create"}</strong>
        </article>
      </div>

      {error && <div className="alert error">{error}</div>}

      <main className="content-grid">
        <section className="panel panel-left">
          <LearnerForm
            key={selectedLearner ? selectedLearner.id : "new"}
            learner={selectedLearner}
            onSave={handleSave}
            onCancel={handleCancel}
          />
        </section>
        <section className="panel panel-right">
          {loading ? (
            <div className="loading">Loading learners...</div>
          ) : (
            <LearnerTable
              learners={learners}
              onEdit={handleEdit}
              onDelete={handleDelete}
            />
          )}
        </section>
      </main>
    </div>
  );
}

export default App;
