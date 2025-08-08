import React, { useState, useEffect } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';

function ScholarshipDetail() {
  const { id } = useParams();
  const [scholarship, setScholarship] = useState(null);
  const [error, setError] = useState(false);

  useEffect(() => {
    axios.get(`/api/scholarships/${id}`) // Will be mocked
      .then((res) => {
        setScholarship(res.data);
      })
      .catch(() => {
        setError(true);
      });
  }, [id]);

  if (error) {
    return (
      <div className="p-6 max-w-xl mx-auto">
        <h2 className="text-xl font-bold text-red-600" data-testid="error-state">
          Scholarship not found
        </h2>
      </div>
    );
  }

  if (!scholarship) return null;

  return (
    <div className="max-w-2xl mx-auto mt-8 bg-white p-6 rounded shadow">
      <h2 className="text-2xl font-bold">Scholarship Detail</h2>
      <p className="mt-4">
        <strong>{scholarship.name}</strong><br />
        Amount: ₹{scholarship.amount}<br />
        Status: {scholarship.isActive ? 'Active' : 'Inactive'}
      </p>
    </div>
  );
}

export default ScholarshipDetail;
