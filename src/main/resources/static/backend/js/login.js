// 获取按钮和输入框
const loginBtn = document.getElementById('loginBtn');
const usernameInput = document.getElementById('username');
const passwordInput = document.getElementById('password');

loginBtn.addEventListener('click', function () {
    const username = usernameInput.value.trim();
    const password = passwordInput.value.trim();

    // 前端简单校验
    if (!username) {
        alert('请输入账号');
        return;
    }
    if (!password) {
        alert('请输入密码');
        return;
    }

    // 发送 ajax 登录请求，后端接口：/employee/login
    fetch('/employee/login', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            username: username,
            password: password
        })
    })
        .then(res => res.json())
        .then(data => {
            if (data.code === 1) {
                alert('登录成功');
                // 登录成功跳转到首页
                location.href = '/backend/page/index/index.html';
            } else {
                alert(data.msg || '账号或密码错误');
            }
        })
        .catch(err => {
            alert('请求失败，请检查后端是否启动');
            console.error(err);
        })
})
