import React, { useState, useEffect } from 'react';
import { useAuth } from '../../context/AuthContext';
import feedbackService from '../../services/feedbackService';

const FeedbackDashboard = () => {
  const { user, logout } = useAuth();
  const [content, setContent] = useState('');
  const [existingFeedback, setExistingFeedback] = useState(null);
  const [message, setMessage] = useState('');
  const [showHistory, setShowHistory] = useState(false);
  const [allFeedback, setAllFeedback] = useState([]);

  useEffect(() => {
    loadLatestFeedback();
    loadAllFeedback();
  }, []);

  const loadLatestFeedback = async () => {
    try {
      const feedback = await feedbackService.getLatestFeedback();
      if (feedback) {
        setExistingFeedback(feedback);
        setContent(feedback.content);
      }
    } catch (error) {
      console.log('No existing feedback');
    }
  };

  const loadAllFeedback = async () => {
    try {
      const feedbacks = await feedbackService.getUserFeedback();
      setAllFeedback(feedbacks);
    } catch (error) {
      console.error('Error loading feedback');
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (existingFeedback) {
        await feedbackService.updateFeedback(existingFeedback.id, content);
        setMessage('Feedback updated successfully!');
      } else {
        await feedbackService.submitFeedback(content);
        setMessage('Feedback submitted successfully!');
      }
      loadLatestFeedback();
      loadAllFeedback();
      setTimeout(() => setMessage(''), 3000);
    } catch (error) {
      setMessage('Error saving feedback');
    }
  };

  return (
    <div className="container mx-auto p-4">
      <div className="bg-white shadow mb-4 p-4 flex justify-between items-center">
        <h1 className="text-2xl font-bold">Feedback System</h1>
        <div>
          <span className="mr-4">Welcome, {user?.username}</span>
          <button
            onClick={logout}
            className="bg-red-500 text-white px-4 py-1 rounded"
          >
            Logout
          </button>
        </div>
      </div>

      {message && (
        <div className="bg-green-100 text-green-700 p-3 rounded mb-4">
          {message}
        </div>
      )}

      <div className="bg-white shadow rounded p-6 mb-4">
        <h2 className="text-xl font-bold mb-4">
          {existingFeedback ? 'Edit Your Feedback' : 'Add New Feedback'}
        </h2>
        <form onSubmit={handleSubmit}>
          <textarea
            value={content}
            onChange={(e) => setContent(e.target.value)}
            placeholder="Please share your feedback..."
            className="w-full p-3 border rounded h-32"
            required
          />
          <button
            type="submit"
            className="mt-4 bg-blue-500 text-white px-6 py-2 rounded hover:bg-blue-600"
          >
            {existingFeedback ? 'Update Feedback' : 'Submit Feedback'}
          </button>
        </form>
      </div>

      <button
        onClick={() => setShowHistory(!showHistory)}
        className="bg-gray-500 text-white px-4 py-2 rounded mb-4"
      >
        {showHistory ? 'Hide' : 'View'} Previously Submitted Feedback
      </button>

      {showHistory && (
        <div className="bg-white shadow rounded p-6">
          <h3 className="text-lg font-bold mb-4">Your Feedback History</h3>
          {allFeedback.length === 0 ? (
            <p className="text-gray-500">No feedback submitted yet.</p>
          ) : (
            allFeedback.map((feedback) => (
              <div key={feedback.id} className="border-b py-3">
                <p className="text-gray-800">{feedback.content}</p>
                <p className="text-xs text-gray-500 mt-1">
                  Submitted: {new Date(feedback.createdAt).toLocaleString()}
                  {feedback.updatedAt !== feedback.createdAt && 
                    ` | Updated: ${new Date(feedback.updatedAt).toLocaleString()}`
                  }
                </p>
              </div>
            ))
          )}
        </div>
      )}
    </div>
  );
};

export default FeedbackDashboard;