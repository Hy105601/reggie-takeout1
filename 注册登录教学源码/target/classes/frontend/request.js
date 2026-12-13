import axios from 'axios'
import { ElMessage } from 'element-plus'

/**
 * axios 封装 —— 前端在认证里承担三个职责
 *
 *   1. 请求前：把令牌塞进请求头
 *   2. 响应后：统一识别 401，清理并跳登录页
 *   3. 路由层：进页面前检查有没有令牌（见 README 里的路由守卫片段）
 *
 * 改成 Authorization Bearer 格式，和后端过滤器保持一致
 */
const request = axios.create({
    baseURL: '',
    timeout: 20000
})


// ---------------------------------------------------------------
// 请求拦截器：自动带上令牌（Bearer 格式）
// ---------------------------------------------------------------
request.interceptors.request.use((config) => {
  const isUserApi = (config.url || '').startsWith('/user')
  const token = isUserApi ? localStorage.getItem('user_token') : localStorage.getItem('admin_token')

  if (token) {
    // 修改这里：使用标准 Authorization Bearer
    config.headers.Authorization = 'Bearer ' + token
  }
  return config
})

// ---------------------------------------------------------------
// 响应拦截器：统一处理业务码
// ---------------------------------------------------------------
request.interceptors.response.use(
    (response) => {
      const res = response.data

      // code = 1 成功，把 data 直接交给业务代码
      if (res.code === 1) {
        return res
      }

      // code = 401 登录失效：清令牌 + 跳登录页
      if (res.code === 401) {
        const isUser = window.location.pathname.startsWith('/u')
        if (isUser) {
          localStorage.removeItem('user_token')
          localStorage.removeItem('user_info')
          if (!window.location.pathname.startsWith('/u/login')) {
            window.location.replace('/u/login')
          }
        } else {
          localStorage.removeItem('admin_token')
          localStorage.removeItem('admin_info')
          if (!window.location.pathname.startsWith('/admin/login')) {
            window.location.replace('/admin/login')
          }
        }
        return Promise.reject(new Error('登录已失效'))
      }

      // code = 0 业务失败：弹出后端给的提示语
      ElMessage.error(res.msg || '操作失败')
      return Promise.reject(new Error(res.msg || '操作失败'))
    },
    (error) => {
      const msg = error.response ? `请求失败（${error.response.status}）` : '网络异常，请检查后端服务是否已启动'
      ElMessage.error(msg)
      return Promise.reject(error)
    }
)

export default request
