import request from '../utils/request'

export const toggleLikeApi = (id) => request.post(`/api/interactions/like/${id}`)
export const toggleFavoriteApi = (id) => request.post(`/api/interactions/favorite/${id}`)
export const toggleFollowApi = (id) => request.post(`/api/interactions/follow/${id}`)
export const commentApi = (data) => request.post('/api/interactions/comment', data)
