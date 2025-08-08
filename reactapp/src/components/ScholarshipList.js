import React, { useEffect, useState } from 'react';
import axios from 'axios';

function ScholarshipList() {
  const [scholarships, setScholarships] = useState([]);
  const [filterActive, setFilterActive] = useState(false);

  useEffect(() => {
    axios.get('/api/scholarships') // Will be mocked in test
      .then((response) => {
        setScholarships(response.data);
      })
      .catch(() => {
        setScholarships([]);
      });
  }, []);

  const filteredScholarships = filterActive
    ? scholarships.filter((s) => s.isActive)
    : scholarships;

  return (
    <div>
      <h1 className="text-xl font-bold">Scholarships</h1>
      <label className="block my-2">
        <input
          type="checkbox"
          checked={filterActive}
          onChange={() => setFilterActive(!filterActive)}
          data-testid="filter-toggle"
        />
        Show Active Only
      </label>

      {filteredScholarships.length === 0 ? (
        <p data-testid="empty-state">No scholarships available.</p>
      ) : (
        <ul data-testid="scholarship-list">
          {filteredScholarships.map((s) => (
            <li key={s.id} data-testid="scholarship-item">
              <strong>{s.name}</strong> - ₹{s.amount} -{" "}
              {s.isActive ? "Active" : "Inactive"}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default ScholarshipList;
