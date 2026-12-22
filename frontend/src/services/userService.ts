import axios from 'axios'

const API_BASE_URL = 'http://localhost:8081/api/v1/user'

export interface UserRequest {
    firstName: string
    lastName: string
    email: string
    phoneNumber: string
    password: string
}

export interface UserResponse {
    id: number
    firstName: string
    lastName: string
    email: string
    phoneNumber: string
    role: string
    status: string
    emailVerified: boolean
    createdAt: string
    updatedAt: string
}

export const registerUser = async (userData: UserRequest) => {
    const response = await axios.post(
        `${API_BASE_URL}/register`,
        userData
    )

    return response.data
}

//get user by id
export const getUserById = async (
    id: number
): Promise<UserResponse> => {

    const response = await axios.get<UserResponse>(
        `${API_BASE_URL}/${id}`
    )

    return response.data
}