
import { useState } from 'react'
import { getUserById, type UserResponse} from '../services/userService'

function UserDetails() {

    const [userId, setUserId] = useState('')
    const [user, setUser] = useState<UserResponse | null>(null)
    const [error, setError] = useState('')
    const [loading, setLoading] = useState(false)

    const handleSubmit = async (
        e: React.FormEvent<HTMLFormElement>
    ) => {

        e.preventDefault()

        const id = Number(userId)

        if (!Number.isInteger(id) || id <= 0) {
            setError('Please enter a valid user ID')
            setUser(null)
            return
        }

        try {
            setLoading(true)
            setError('')
            setUser(null)

            const response = await getUserById(id)

            setUser(response)

        } catch (err) {

            setError('Unable to fetch user. Please check the ID.')

            console.error(err)

        } finally {
            setLoading(false)
        }
    }

    return (
        <div className="user-details-container">

            <h2>Find User</h2>

            <form onSubmit={handleSubmit}>

                <input
                    type="number"
                    placeholder="Enter User ID"
                    value={userId}
                    onChange={(e) => setUserId(e.target.value)}
                    min="1"
                    required
                />

                <button type="submit" disabled={loading}>
                    {loading ? 'Loading...' : 'Get User'}
                </button>

            </form>

            {error && (
                <p style={{ color: 'red' }}>{error}</p>
            )}

            {user && (
                <div className="user-card">

                    <h3>User Details</h3>

                    <p><strong>ID:</strong> {user.id}</p>
        <p><strong>First Name:</strong> {user.firstName}</p>
        <p><strong>Last Name:</strong> {user.lastName}</p>
        <p><strong>Email:</strong> {user.email}</p>
        <p><strong>Phone:</strong> {user.phoneNumber}</p>
        <p><strong>Role:</strong> {user.role}</p>
        <p><strong>Status:</strong> {user.status}</p>
        <p>
            <strong>Email Verified:</strong>
            {user.emailVerified ? 'Yes' : 'No'}
        </p>
        <p><strong>Created At:</strong> {user.createdAt}</p>
        <p><strong>Updated At:</strong> {user.updatedAt}</p>

                </div>
            )}

        </div>
    )
}

export default UserDetails
