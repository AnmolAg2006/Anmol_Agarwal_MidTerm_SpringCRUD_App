function LearnerTable({ learners, onEdit, onDelete }) {
  if (!learners.length) {
    return (
      <div className="empty-state">
        No learners found. Add a learner to get started.
      </div>
    );
  }

  return (
    <div className="card table-card">
      <div className="table-header">
        <h2>Learners</h2>
        <span>
          {learners.length} record{learners.length === 1 ? "" : "s"}
        </span>
      </div>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Course</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          {learners.map((learner) => (
            <tr key={learner.id}>
              <td>{learner.id}</td>
              <td>{learner.name}</td>
              <td>{learner.email}</td>
              <td>{learner.course}</td>
              <td>
                <button
                  className="action-btn edit"
                  onClick={() => onEdit(learner)}
                >
                  Edit
                </button>
                <button
                  className="action-btn delete"
                  onClick={() => onDelete(learner.id)}
                >
                  Delete
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default LearnerTable;
