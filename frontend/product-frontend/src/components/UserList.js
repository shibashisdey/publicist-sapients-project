import React, { useState, useEffect } from 'react';
import { useUsers } from '../context/UserContext';

const UserList = () => {
    const { users, loading, error, fetchUsers, clearUsers } = useUsers();
    const [searchQuery, setSearchQuery] = useState('');
    const [searchType, setSearchType] = useState('name');
    const [selectedUser, setSelectedUser] = useState(null);
    const [noResults, setNoResults] = useState(false);

    useEffect(() => {
        if (searchType === 'name') {
            if (searchQuery.trim().length >= 3) {
                fetchUsers(searchType, searchQuery).then(data => {
                    setNoResults(data.length === 0);
                });
            } else {
                clearUsers();
                setNoResults(false);
            }
        }
        setSelectedUser(null);
    }, [searchQuery]);

    useEffect(() => {
        setSearchQuery('');
        clearUsers();
        setNoResults(false);
        setSelectedUser(null);
    }, [searchType]);


    const handleSearch = () => {
        if (searchQuery.trim() !== '') {
            fetchUsers(searchType, searchQuery).then(data => {
                setNoResults(data.length === 0);
            });
            setSelectedUser(null);
        }
    };

    const handleUserClick = (user) => {
        setSelectedUser(user);
    };

    const handleBackToResults = () => {
        setSelectedUser(null);
    };

    const renderUserCard = (user) => (
        <div className="user-card">
            <button onClick={handleBackToResults}>&larr; Back to results</button>
            <h2>{user.firstName} {user.lastName}</h2>
            <p><span className="label">Email:</span> {user.email}</p>
            <p><span className="label">Phone:</span> {user.phone}</p>
            <p><span className="label">Age:</span> {user.age}</p>
            <p><span className="label">Gender:</span> {user.gender}</p>
            <p><span className="label">Birth Date:</span> {user.birthDate}</p>
            <p><span className="label">Address:</span> {user.address.address}, {user.address.city}, {user.address.state}</p>
        </div>
    );

    const renderUserList = () => (
        <div className="user-list">
            <h2>Search Results</h2>
            <ul>
                {users.map(user => (
                    <li key={user.id} className="user-item" onClick={() => handleUserClick(user)}>
                        <img src={user.image} alt={`${user.firstName} ${user.lastName}`} className="user-item-image" />
                        <div className="user-item-details">
                            <h3>{user.firstName} {user.lastName}</h3>
                            <p>{user.email}</p>
                        </div>
                    </li>
                ))}
            </ul>
        </div>
    );

    return (
        <div className="user-list-container">
            <div className="search-bar">
                <input
                    type="text"
                    placeholder={
                        searchType === 'name' ? 'Search by name (min. 3 characters)..' :
                        searchType === 'email' ? 'Search by full email address...' :
                        'Search by ID...'
                    }
                    value={searchQuery}
                    onChange={(e) => setSearchQuery(e.target.value)}
                />
                <select value={searchType} onChange={(e) => setSearchType(e.target.value)}>
                    <option value="name">Search by Name</option>
                    <option value="email">Search by Email</option>
                    <option value="id">Search by ID</option>
                </select>
                {(searchType === 'email' || searchType === 'id') && <button onClick={handleSearch}>Search</button>}
            </div>

            {loading && <div>Loading users...</div>}
            
            {!loading && (
                <>
                    {error && (searchType === 'email' && error.status === 404) ? (
                        <h2>Email not present</h2>
                    ) : error && (searchType === 'id' && error.status === 404) ? (
                        <h2>ID not found</h2>
                    ) : error ? (
                        <div>Error: {error.message}</div>
                    ) : (
                        <>
                            {selectedUser
                                ? renderUserCard(selectedUser)
                                : users.length > 0
                                    ? renderUserList()
                                    : noResults && <h2>No results found</h2>
                            }
                        </>
                    )}
                </>
            )}
        </div>
    );
};

export default UserList;
