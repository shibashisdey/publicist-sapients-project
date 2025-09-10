import React from 'react';
import './App.css';
import { UserProvider } from './context/UserContext';
import UserList from './components/UserList';

function App() {
  return (
    <UserProvider>
      <div className="App">
        <header className="App-header">
          <h1>Welcome to the User Management App</h1>
        </header>
        <main>
          <UserList />
        </main>
      </div>
    </UserProvider>
  );
}

export default App;
