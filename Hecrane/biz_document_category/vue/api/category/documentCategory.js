import request from '@/utils/request'

// 查询分类管理列表
export function listDocumentCategory(query) {
  return request({
    url: '/category/documentCategory/list',
    method: 'get',
    params: query
  })
}

// 查询分类管理详细
export function getDocumentCategory(categoryId) {
  return request({
    url: '/category/documentCategory/' + categoryId,
    method: 'get'
  })
}

// 新增分类管理
export function addDocumentCategory(data) {
  return request({
    url: '/category/documentCategory',
    method: 'post',
    data: data
  })
}

// 修改分类管理
export function updateDocumentCategory(data) {
  return request({
    url: '/category/documentCategory',
    method: 'put',
    data: data
  })
}

// 删除分类管理
export function delDocumentCategory(categoryId) {
  return request({
    url: '/category/documentCategory/' + categoryId,
    method: 'delete'
  })
}
