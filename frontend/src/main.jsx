
import React from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'
import Home from './pages/Home'
import Services from './pages/Services'
import Book from './pages/Book'

function App(){
  return (
    <BrowserRouter>
      <div style={{padding:20}}>
        <nav>
          <Link to="/">Home</Link> | <Link to="/services">Services</Link>
        </nav>
        <Routes>
          <Route path="/" element={<Home/>}/>
          <Route path="/services" element={<Services/>}/>
          <Route path="/book/:providerId" element={<Book/>}/>
        </Routes>
      </div>
    </BrowserRouter>
  )
}

createRoot(document.getElementById('root')).render(<App/>)
