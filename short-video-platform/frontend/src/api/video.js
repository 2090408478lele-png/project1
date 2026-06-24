import request from '../utils/request'

export const getVideoListApi = (params) => request.get('/api/public/videos', { params })
export const getVideoDetailApi = (id) => request.get(`/api/public/videos/${id}`)
export const getHotVideosApi = () => request.get('/api/public/videos/hot')
export const getCategoriesApi = () => request.get('/api/public/categories')
export const getCommentsApi = (id) => request.get(`/api/public/videos/${id}/comments`)
export const publishVideoApi = (data) => request.post('/api/user/videos', data)
export const myWorksApi = () => request.get('/api/user/videos/mine')
export const myFavoritesApi = () => request.get('/api/user/videos/favorites')
export const addPlayApi = (id) => request.post(`/api/interactions/play/${id}`)
