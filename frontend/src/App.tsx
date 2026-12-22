
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'
import Register from './pages/Register'
import UserDetails from './pages/UserDetails'
import './App.css'

function Home() {
  return (
    <main className="hero">
      <h2>Welcome to BazaarFlow</h2>

      <p>
        Discover products, enjoy seamless shopping,
        and experience a smarter marketplace.
      </p>

      <Link to="/register">
        <button>Get Started</button>
      </Link>
    </main>
  )
}

function App() {
  return (
    <BrowserRouter>
      <div className="app">

        <header className="navbar">
          <h1 className="logo">BazaarFlow</h1>

          <nav>
            <Link to="/">Home</Link>
            <Link to="/register">Register</Link>
            <Link to="/user-details">Find User</Link>
            <Link to="/login">Login</Link>
          </nav>
        </header>

        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/register" element={<Register />} />
          <Route path="/user-details" element={<UserDetails />} />
        </Routes>

      </div>
    </BrowserRouter>
  )
}

export default App
