import React, { useState } from 'react';
import axios from 'axios';
import './StudentForm.css'; // Import the CSS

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
<div className="form-container">
<h2 className="form-title">Register Student</h2>
{message && <p role="alert" className="form-message">{message}</p>}
<form onSubmit={handleSubmit} className="form">
<div className="form-group">
<label htmlFor="name">Name</label>
<input id="name" name="name" value={formData.name} onChange={handleChange} />
{errors.name && <p className="form-error">{errors.name}</p>}
</div>

<div className="form-group">
<label htmlFor="email">Email</label>
<input id="email" type="email" name="email" value={formData.email} onChange={handleChange} />
{errors.email && <p className="form-error">{errors.email}</p>}
</div>

<div className="form-group">
<label htmlFor="phone">Phone Number</label>
<input id="phone" name="phone" value={formData.phone} onChange={handleChange} />
</div>

<div className="form-group">
<label htmlFor="department">Department</label>
<input id="department" name="department" value={formData.department} onChange={handleChange} />
</div>

<div className="form-group">
<label htmlFor="year">Year of Study</label>
<input id="year" name="year" value={formData.year} onChange={handleChange} />
</div>

<div className="form-group">
<label htmlFor="cgpa">CGPA</label>
<input id="cgpa" name="cgpa" value={formData.cgpa} onChange={handleChange} />
</div>

<button type="submit" className="form-button">Register</button>
</form>
</div>
);
};

export default StudentForm;