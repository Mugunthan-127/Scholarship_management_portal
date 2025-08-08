import React, { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';

const ApplicationDetail = () => {
  const { id } = useParams();
  const [application, setApplication] = useState(null);
  const [status, setStatus] = useState('');
  const [comments, setComments] = useState('');
  const [error, setError] = useState('');
  const [message, setMessage] = useState('');

  useEffect(() => {
    axios.get(`http://localhost:8080/api/applications/${id}`)
      .then(response => {
        setApplication(response.data);
        setStatus(response.data.status);
        setComments(response.data.comments || '');
      })
      .catch(() => {
        setError('Failed to load application');
      });
  }, [id]);

  const handleUpdate = async () => {
    try {
      await axios.put(`http://localhost:8080/api/applications/${id}/status`, { status, comments });
      setMessage('Status updated');
      setError('');
    } catch (err) {
      setError('Update failed');
      setMessage('');
    }
  };

if (error) {
  return (
    <div data-testid="error-state" className="text-red-600 p-4">
      <h2 className="text-xl font-bold">{error}</h2>
    </div>
  );
}




  if (!application) {
    return <div data-testid="loading" className="p-4">Loading...</div>;
  }

  return (
    <div className="p-6 max-w-3xl mx-auto bg-white shadow rounded">
      <h2 className="text-2xl font-bold mb-4">Application Details</h2>

      <div className="mb-6">
        <h3 className="font-semibold text-lg mb-2">Student Information</h3>
        <p><strong>Name:</strong> {application.student.name}</p>
        <p><strong>Email:</strong> {application.student.email}</p>
        <p><strong>Department:</strong> {application.student.department}</p>
        <p><strong>Year:</strong> {application.student.yearOfStudy}</p>
        <p><strong>CGPA:</strong> {application.student.cgpa}</p>
      </div>

      <div className="mb-6">
        <h3 className="font-semibold text-lg mb-2">Scholarship Information</h3>
        <p><strong>Name:</strong> {application.scholarship.name}</p>
        <p><strong>Amount:</strong> ₹{application.scholarship.amount}</p>
        <p><strong>Deadline:</strong> {application.scholarship.deadline}</p>
      </div>

<div className="mb-4">
<label htmlFor="status" className="block font-medium mb-1">Status:</label>
<select
id="status"
data-testid="status-select"
className="border p-2 w-full rounded"
value={status}
onChange={(e) => setStatus(e.target.value)}
>
<option value="PENDING">PENDING</option>
<option value="APPROVED">APPROVED</option>
<option value="REJECTED">REJECTED</option>
</select>
</div>

<div className="mb-4">
<label htmlFor="comments" className="block font-medium mb-1">Comments:</label>
<textarea
id="comments"
className="border p-2 w-full rounded"
value={comments}
onChange={(e) => setComments(e.target.value)}
/>
</div>

<button
onClick={handleUpdate}
data-testid="update-button"
className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
>
Update Status
</button>

{message && <p className="text-green-600 mt-4" data-testid="success-message">{message}</p>}
</div>
);
};

export default ApplicationDetail;