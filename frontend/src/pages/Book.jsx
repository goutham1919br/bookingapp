
import React, {useState} from 'react';
import { useParams } from 'react-router-dom';
import { createAppointment } from '../api/services';

export default function Book(){
  const { providerId } = useParams();
  const [date, setDate] = useState('');
  const [startTime, setStartTime] = useState('');
  const [customerId, setCustomerId] = useState(1);

  const submit = async () => {
    const payload = {
      customerId: Number(customerId),
      providerId: Number(providerId),
      serviceId: 1,
      appointmentDate: date,
      startTime: startTime,
      endTime: startTime,
    };
    await createAppointment(payload);
    alert('Booked!');
  }

  return (
    <div>
      <h2>Book Provider {providerId}</h2>
      <div>
        <label>Date: <input type="date" value={date} onChange={e=>setDate(e.target.value)} /></label>
      </div>
      <div>
        <label>Start time: <input type="time" value={startTime} onChange={e=>setStartTime(e.target.value)} /></label>
      </div>
      <div>
        <label>Customer ID: <input value={customerId} onChange={e=>setCustomerId(e.target.value)} /></label>
      </div>
      <button onClick={submit}>Book</button>
    </div>
  )
}
