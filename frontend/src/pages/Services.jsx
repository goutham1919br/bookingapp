
import React, {useEffect, useState} from 'react';
import { getServices, getProviders } from '../api/services';
import { Link } from 'react-router-dom';

export default function Services(){
  const [services, setServices] = useState([]);
  useEffect(()=>{ getServices().then(r=>setServices(r.data)); }, []);
  return (
    <div>
      <h2>Services</h2>
      {services.map(s=>(
        <div key={s.id} style={{border:'1px solid #ddd', padding:10, margin:10}}>
          <h3>{s.name}</h3>
          <p>{s.description}</p>
          <ServiceProviders serviceId={s.id}/>
        </div>
      ))}
    </div>
  )
}

function ServiceProviders({serviceId}){
  const [providers, setProviders] = useState([]);
  useEffect(()=>{ getProviders().then(r=>setProviders(r.data)); }, []);
  return (
    <div>
      <h4>Providers</h4>
      {providers.filter(p=>p.serviceId===serviceId).map(p=>(
        <div key={p.id}>
          <div>{p.bio} <Link to={'/book/'+p.id}>Book</Link></div>
        </div>
      ))}
    </div>
  )
}
