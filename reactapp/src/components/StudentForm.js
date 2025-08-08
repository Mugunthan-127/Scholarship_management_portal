import React, { useState } from 'react';
import axios from 'axios';

const StudentForm = () => {
  const [formData, setFormData] = useState({
    name: '',
    email: '',
    phone: '',
    department: '',
    year: '',
    cgpa: ''
  });

  const [errors, setErrors] = useState({});
  const [message, setMessage] = useState('');

  const validate = () => {
    const newErrors = {};
    if (!formData.name.trim()) newErrors.name = 'Name is required';
    if (!formData.email.includes('@')) newErrors.email = 'Valid email required';
    return newErrors;
  };

  const handleChange = (e) => {
    setFormData(prev => ({ ...prev, [e.target.name]: e.target.value }));
    setErrors({});
    setMessage('');
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    const validationErrors = validate();
    if (Object.keys(validationErrors).length > 0) {
      setErrors(validationErrors);
      return;
    }

    try {
      await axios.post('/api/students', formData);
      setMessage('Student registered successfully');
    } catch (err) {
      setMessage(err.response?.data?.message || 'Something went wrong');
    }
  };

 return (
<div className="max-w-xl mx-auto p-6 bg-white shadow-md rounded mt-6">
<h2 className="text-2xl font-bold mb-4">Register Student</h2>
{message && <p role="alert" className="text-blue-600 mb-4">{message}</p>}
<form onSubmit={handleSubmit} className="space-y-4">
<div>
<label htmlFor="name" className="block">Name</label>
<input id="name" name="name" value={formData.name} onChange={handleChange} className="border rounded w-full p-2" />
{errors.name && <p className="text-red-500">{errors.name}</p>}
</div>

<div>
<label htmlFor="email" className="block">Email</label>
<input id="email" type="email" name="email" value={formData.email} onChange={handleChange} className="border rounded w-full p-2" />
{errors.email && <p className="text-red-500">{errors.email}</p>}
</div>

<div>
<label htmlFor="phone" className="block">Phone Number</label>
<input id="phone" name="phone" value={formData.phone} onChange={handleChange} className="border rounded w-full p-2" />
</div>

<div>
<label htmlFor="department" className="block">Department</label>
<input id="department" name="department" value={formData.department} onChange={handleChange} className="border rounded w-full p-2" />
</div>

<div>
<label htmlFor="year" className="block">Year of Study</label>
<input id="year" name="year" value={formData.year} onChange={handleChange} className="border rounded w-full p-2" />
</div>

<div>
<label htmlFor="cgpa" className="block">CGPA</label>
<input id="cgpa" name="cgpa" value={formData.cgpa} onChange={handleChange} className="border rounded w-full p-2" />
</div>

<button type="submit" className="bg-blue-600 text-white px-4 py-2 rounded">Register</button>
</form>
</div>
);
};

export default StudentForm;