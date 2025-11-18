
import api from './client';
export const getServices = () => api.get('/services');
export const getProviders = () => api.get('/providers');
export const createAppointment = (data) => api.post('/appointments', data);
export const getProviderAppointmentsByDate = (providerId, date) =>
  api.get(`/appointments/provider/${providerId}/date/${date}`);
