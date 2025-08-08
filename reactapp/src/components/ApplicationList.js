import React, { useEffect, useState } from 'react';
import axios from 'axios';
import { Link } from 'react-router-dom';

function ApplicationList() {
  const [applications, setApplications] = useState([]);
  const [filtered, setFiltered] = useState([]);
  const [statusFilter, setStatusFilter] = useState('ALL');

  useEffect(() => {
    fetchApplications();
  }, []);

  const fetchApplications = async () => {
    try {
      const response = await axios.get('/api/applications');
      setApplications(response.data);
      setFiltered(response.data);
    } catch (error) {
      console.error('Error fetching applications:', error);
    }
  };

  const handleFilterChange = (e) => {
    const value = e.target.value;
    setStatusFilter(value);
    if (value === 'ALL') {
      setFiltered(applications);
    } else {
      setFiltered(applications.filter(app => app.status === value));
    }
  };

  return (
    <div className="max-w-3xl mx-auto mt-8 p-6 bg-white rounded shadow">
      <h2 className="text-2xl font-bold mb-4">Applications</h2>

      <div className="mb-4">
        <label htmlFor="statusFilter" className="mr-2">Filter by Status:</label>
        <select
          id="statusFilter"
          value={statusFilter}
          onChange={handleFilterChange}
          data-testid="status-filter"
          className="border rounded px-2 py-1"
        >
          <option value="ALL">All</option>
          <option value="PENDING">Pending</option>
          <option value="APPROVED">Approved</option>
          <option value="REJECTED">Rejected</option>
        </select>
      </div>

      {filtered.length === 0 ? (
        <p className="text-gray-500 text-center">No applications found</p>
      ) : (
        <ul className="space-y-4">
          {filtered.map(app => (
            <li key={app.id} className="border border-gray-200 p-4 rounded">
              <div className="flex justify-between items-center">
                <div>
                  <p className="font-semibold">
                    {app.student.name} applying for {app.scholarship.name}
                  </p>
                  <p className="text-sm text-gray-500">Status: {app.status}</p>
                </div>
                <Link to={`/applications/${app.id}`} className="text-blue-600 hover:underline">Details</Link>
              </div>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}

export default ApplicationList;
