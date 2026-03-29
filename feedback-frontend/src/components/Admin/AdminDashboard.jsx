import React, { useState, useEffect } from "react";
import { useAuth } from "../../context/AuthContext";
import feedbackService from "../../services/feedbackService";

const AdminDashboard = () => {
  const { user, logout } = useAuth();
  const [feedbacks, setFeedbacks] = useState([]);
  const [editingId, setEditingId] = useState(null);
  const [editContent, setEditContent] = useState("");
  const [message, setMessage] = useState("");

  useEffect(() => {
    loadFeedbacks();
  }, []);

  const loadFeedbacks = async () => {
    const data = await feedbackService.getAllFeedback();
    setFeedbacks(data);
  };

  const handleDelete = async (id) => {
    if (window.confirm("Delete this feedback?")) {
      await feedbackService.deleteFeedback(id);
      loadFeedbacks();
      setMessage("Feedback deleted");
      setTimeout(() => setMessage(""), 2000);
    }
  };

  const handleEdit = (feedback) => {
    setEditingId(feedback.id);
    setEditContent(feedback.content);
  };

  const handleUpdate = async (id) => {
    await feedbackService.updateFeedback(id, editContent);
    setEditingId(null);
    loadFeedbacks();
    setMessage("Feedback updated");
    setTimeout(() => setMessage(""), 2000);
  };

  return (
    <div className="container mx-auto p-4">
      <div className="bg-white shadow mb-4 p-4 flex justify-between items-center">
        <h1 className="text-2xl font-bold">Admin Dashboard</h1>
        <div>
          <span className="mr-4">Admin: {user?.username}</span>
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

      <div className="bg-white shadow rounded overflow-x-auto">
        <table className="w-full">
          <thead className="bg-gray-100">
            <tr>
              <th className="p-3 text-left">ID</th>
              <th className="p-3 text-left">User</th>
              <th className="p-3 text-left">Feedback</th>
              <th className="p-3 text-left">Created</th>
              <th className="p-3 text-left">Updated</th>
              <th className="p-3 text-left">Actions</th>
            </tr>
          </thead>
          <tbody>
            {feedbacks.map((feedback) => (
              <tr key={feedback.id} className="border-t">
                <td className="p-3">{feedback.id}</td>
                <td className="p-3">{feedback.username}</td>
                <td className="p-3">
                  {editingId === feedback.id ? (
                    <textarea
                      value={editContent}
                      onChange={(e) => setEditContent(e.target.value)}
                      className="w-full p-1 border rounded"
                      rows="2"
                    />
                  ) : (
                    feedback.content
                  )}
                </td>
                <td className="p-3 text-sm">
                  {new Date(feedback.createdAt).toLocaleDateString()}
                </td>
                <td className="p-3 text-sm">
                  {new Date(feedback.updatedAt).toLocaleDateString()}
                </td>
                <td className="p-3">
                  {editingId === feedback.id ? (
                    <>
                      <button
                        onClick={() => handleUpdate(feedback.id)}
                        className="bg-green-500 text-white px-2 py-1 rounded mr-1 text-sm"
                      >
                        Save
                      </button>
                      <button
                        onClick={() => setEditingId(null)}
                        className="bg-gray-500 text-white px-2 py-1 rounded text-sm"
                      >
                        Cancel
                      </button>
                    </>
                  ) : (
                    <>
                      <button
                        onClick={() => handleEdit(feedback)}
                        className="bg-yellow-500 text-white px-2 py-1 rounded mr-1 text-sm"
                      >
                        Edit
                      </button>
                      <button
                        onClick={() => handleDelete(feedback.id)}
                        className="bg-red-500 text-white px-2 py-1 rounded text-sm"
                      >
                        Delete
                      </button>
                    </>
                  )}
                </td>
              </tr>
            ))}
          </tbody>
        </table>
        {feedbacks.length === 0 && (
          <p className="text-center p-4 text-gray-500">No feedback available</p>
        )}
      </div>
    </div>
  );
};

export default AdminDashboard;
