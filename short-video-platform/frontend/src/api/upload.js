import request from '../utils/request'

export const uploadVideoApi = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/api/upload/video', formData)
}

export const uploadCoverApi = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/api/upload/cover', formData)
}

export const uploadAvatarApi = (file) => {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/api/upload/avatar', formData)
}
