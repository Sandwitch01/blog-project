import request from './request'

export const authApi = {
  register: (data) => request.post('/auth/register', data),
  login: (data) => request.post('/auth/login', data),
  getUserInfo: () => request.get('/auth/user-info'),
  updateUserInfo: (data) => request.put('/auth/user-info', data)
}

export const articleApi = {
  getList: (params) => request.get('/article/list', { params }),
  getDetail: (id) => request.get(`/article/detail/${id}`),
  getUserArticles: (params) => request.get('/article/user-articles', { params }),
  create: (data) => request.post('/article/create', data),
  update: (id, data) => request.put(`/article/update/${id}`, data),
  delete: (id) => request.delete(`/article/delete/${id}`)
}

export const commentApi = {
  getList: (articleId) => request.get(`/comment/list/${articleId}`),
  add: (data) => request.post('/comment/add', data),
  delete: (id) => request.delete(`/comment/delete/${id}`)
}
