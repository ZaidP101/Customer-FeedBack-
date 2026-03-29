import api from './api';

const feedbackService = {
  submitFeedback: async (content) => {
    const response = await api.post('/feedback', { content });
    return response.data;
  },

  getUserFeedback: async () => {
    const response = await api.get('/feedback/my-feedback');
    return response.data;
  },

  getLatestFeedback: async () => {
    const response = await api.get('/feedback/my-feedback/latest');
    return response.data;
  },

  updateFeedback: async (id, content) => {
    const response = await api.put(`/feedback/${id}`, { content });
    return response.data;
  },

  getAllFeedback: async () => {
    const response = await api.get('/feedback/admin/all');
    return response.data;
  },

  deleteFeedback: async (id) => {
    const response = await api.delete(`/feedback/admin/${id}`);
    return response.data;
  }
};

export default feedbackService;