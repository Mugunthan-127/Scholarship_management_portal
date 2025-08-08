import React from 'react';
import { useParams } from 'react-router-dom';

function ScholarshipDetail() {
  const { id } = useParams();

  return (
    <div className="max-w-2xl mx-auto mt-8 bg-white p-6 rounded shadow">
      <h2 className="text-2xl font-bold">Scholarship Detail</h2>
      <p className="mt-4">Showing details for scholarship ID: <strong>{id}</strong></p>
      {/* Replace with real details when connected to backend */}
    </div>
  );
}

export default ScholarshipDetail;
