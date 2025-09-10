import React, { createContext, useState, useContext } from 'react';

const UserContext = createContext();

export const UserProvider = ({ children }) => {
    const [users, setUsers] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    const fetchUsers = async (searchType = 'name', query = '') => {
        setLoading(true);
        setError(null);
        let url = `http://localhost:8080/api/users`;

        if (searchType === 'name') {
            url += `/search?q=${query}`;
        } else if (searchType === 'id') {
            url += `/${query}`;
        } else if (searchType === 'email') {
            url += `/email/${query}`;
        }

        try {
            const response = await fetch(url);
            if (!response.ok) {
                const error = new Error(`HTTP error! status: ${response.status}`);
                error.status = response.status;
                throw error;
            }
            const data = await response.json();
            const usersArray = Array.isArray(data) ? data : [data];
            setUsers(usersArray);
            return usersArray;
        } catch (err) {
            setError(err);
            setUsers([]); // Clear users on error
            return [];
        } finally {
            setLoading(false);
        }
    };

    const clearUsers = () => {
        setUsers([]);
    }

    return (
        <UserContext.Provider value={{ users, loading, error, fetchUsers, clearUsers }}>
            {children}
        </UserContext.Provider>
    );
};

export const useUsers = () => {
    return useContext(UserContext);
};