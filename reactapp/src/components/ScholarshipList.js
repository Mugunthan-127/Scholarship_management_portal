import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './ScholarshipList.css'; // ✅ Link to the new CSS

function ScholarshipList() {
  const [scholarships, setScholarships] = useState([]);
  const [showOnlyActive, setShowOnlyActive] = useState(false);

  useEffect(() => {
    axios.get('/scholarships')
      .then((res) => setScholarships(res.data))
      .catch(() => setScholarships([]));
  }, []);

  const filteredScholarships = showOnlyActive
    ? scholarships.filter((s) => s.isActive)
    : scholarships;

  return (
    <div className="scholarship-container">
      <h1 className="scholarship-title">Available Scholarships</h1>
      <label className="toggle-label">
        <input
          type="checkbox"
          checked={showOnlyActive}
          onChange={() => setShowOnlyActive(!showOnlyActive)}
          data-testid="active-toggle"
        />
        Show Active Only
      </label>

      {filteredScholarships.length > 0 ? (
        <ul data-testid="scholarship-list" className="scholarship-list">
          {filteredScholarships.map((s) => (
            <li key={s.id} data-testid={`scholarship-${s.id}`} className="scholarship-card">
              <p><strong>Name:</strong> {s.name}</p>
              <p><strong>Amount:</strong> ₹{s.amount}</p>
              <p><strong>Deadline:</strong> {s.deadline}</p>
              <p><strong>Active:</strong> {String(s.isActive)}</p>
            </li>
          ))}
        </ul>
      ) : (
        <p data-testid="empty-state" className="empty-message">No scholarships found.</p>
      )}
    </div>
  );
}

export default ScholarshipList;
