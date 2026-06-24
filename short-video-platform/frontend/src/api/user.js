import request from '../utils/request'

export const updateProfileApi = (data) => request.put('/api/user/profile', data)
export const getProfileApi = (userId) => request.get(`/api/user/profile/${userId}`)
export const getFollowsApi = () => request.get('/api/user/follows')
