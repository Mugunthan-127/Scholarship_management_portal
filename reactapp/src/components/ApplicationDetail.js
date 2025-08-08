import React, { useEffect, useState } from 'react';
import { useParams } from 'react-router-dom';
import axios from 'axios';

function ApplicationDetail() {
  const { id } = useParams();
  const [application, setApplication] = useState(null);
  const [status, setStatus] = useState('');
  const [comment, setComment] = useState('');
  const [message, setMessage] = useState('');
  const [error, setError] = useState('');

  useEffect(() => {
    fetchApplicationDetails();
  }, []);

  const fetchApplicationDetails = async () => {
    try {
      const response = await axios.get(`/api/applications/${id}`);
      setApplication(response.data);
      setStatus(response.data.status);
      setComment(response.data.comment || '');
    } catch (err) {
      setError('Application not found');
    }
  };

  const handleUpdate = async () => {
    try {
      await axios.put(`/api/applications/${id}`, {
        status,
        comment
      });
      setMessage('Application updated successfully');
      setError('');
    } catch (err) {
      setError('Failed to update application');
    }
  };

  if (error) {
    return (
      <div className="max-w-2xl mx-auto mt-8 bg-red-100 p-6 rounded shadow text-red-800">
        <p>[Error - You need to specify the message]</p>
      </div>
    );
  }

if (!application) {
return (
<div className="max-w-2xl mx-auto mt-8 p-6">
<p>Loading...</p>
</div>
);
}

return (
<div className="max-w-2xl mx-auto mt-8 bg-white p-6 rounded shadow">
<h2 className="text-2xl font-bold mb-4">Application Details</h2>
<p><strong>Student:</strong> {application.studentName}</p>
<p><strong>Scholarship:</strong> {application.scholarshipName}</p>
<p><strong>Current Status:</strong> {application.status}</p>
<p><strong>Submitted On:</strong> {application.submissionDate}</p>

<div className="mt-6">
<label htmlFor="status" className="block mb-1 font-semibold">Update Status:</label>
<select
id="status"
value={status}
onChange={(e) => setStatus(e.target.value)}
className="border p-2 w-full rounded"
data-testid="status-select"
>
<option value="PENDING">Pending</option>
<option value="APPROVED">Approved</option>
<option value="REJECTED">Rejected</option>
</select>
</div>

<div className="mt-4">
<label htmlFor="comment" className="block mb-1 font-semibold">Comment:</label>
<textarea
id="comment"
value={comment}
onChange={(e) => setComment(e.target.value)}
className="border p-2 w-full rounded"
rows="4"
data-testid="comment-box"
/>
</div>

<button
onClick={handleUpdate}
className="mt-4 px-4 py-2 bg-indigo-600 text-white rounded hover:bg-indigo-700 transition"
data-testid="update-button"
>
Update Application
</button>

{message && <p className="text-green-600 mt-2">{message}</p>}
{error && <p className="text-red-600 mt-2">[Error - You need to specify the message]</p>}
</div>
);
}

export default ApplicationDetail;