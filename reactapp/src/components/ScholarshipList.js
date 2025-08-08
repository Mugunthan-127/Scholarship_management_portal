import React, { useState, useEffect } from 'react';
import axios from 'axios';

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
    <div className="p-4">
      <label>
        <input
          type="checkbox"
          checked={showOnlyActive}
          onChange={() => setShowOnlyActive(!showOnlyActive)}
          data-testid="active-toggle"

        />
        Show Active Only
      </label>

      {filteredScholarships.length > 0 ? (
        <ul data-testid="scholarship-list">
          {filteredScholarships.map((s) => (
            <li key={s.id} data-testid={`scholarship-${s.id}`} className="border p-2 my-2 rounded">
              <p><strong>Name:</strong> {s.name}</p>
              <p><strong>Amount:</strong> ₹{s.amount}</p>
              <p><strong>Deadline:</strong> {s.deadline}</p>
              <p><strong>Active:</strong> {String(s.isActive)}</p> {/* ✅ FIXED */}
            </li>
          ))}
        </ul>
      ) : (
        <p data-testid="empty-state">No scholarships found.</p>
      )}
    </div>
  );
}

export default ScholarshipList;
