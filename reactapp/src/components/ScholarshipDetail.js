import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';
import './ScholarshipDetail.css';

function ScholarshipDetail() {
  const { id } = useParams();
  const [scholarship, setScholarship] = useState(null);
  const [error, setError] = useState(false);

  useEffect(() => {
    axios.get(`/api/scholarships/${id}`)
      .then((res) => setScholarship(res.data))
      .catch(() => setError(true));
  }, [id]);

  if (error) {
    return (
      <div className="scholarship-container">
        <h2 className="error-text" data-testid="error-state">Scholarship not found</h2>
      </div>
    );
  }

  if (!scholarship) return null;

  return (
    <div className="scholarship-container">
      <div className="card fade-in">
        <img
          src="https://cdn-icons-png.flaticon.com/512/3135/3135789.png"
          alt="Scholarship"
          className="scholarship-image"
        />
        <h2 className="scholarship-title">{scholarship.name}</h2>
        <p className="scholarship-detail"><strong>Amount:</strong> ₹{scholarship.amount}</p>
        <p className="scholarship-detail">
          <strong>Status:</strong> {scholarship.isActive ? 'Active' : 'Inactive'}
        </p>
      </div>
    </div>
  );
}

export default ScholarshipDetail;
