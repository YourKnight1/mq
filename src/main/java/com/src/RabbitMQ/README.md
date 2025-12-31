下面我给你一套 在 CentOS 7（Linux OS 7）上“最稳、最少坑”的 RabbitMQ 安装方案。
我会先给你 推荐方案（官方 RPM），最后再给你 Docker 方案（更省事），你任选一个即可。

✅ 方案一：官方 RPM 安装（生产/学习都通用）

RabbitMQ = Erlang + RabbitMQ 本体
两个都要装，顺序不能反。

一、环境准备 

1️⃣ 确认系统版本
```agsl
cat /etc/centos-release
```
应该看到类似：

CentOS Linux release 7.x

2️⃣ 关闭 SELinux（避免奇怪端口问题）
```agsl
setenforce 0
sed -i 's/^SELINUX=.*/SELINUX=disabled/' /etc/selinux/config
```

二、安装 Erlang（关键步骤）

CentOS 7 自带 Erlang 太老，不能用
必须用 RabbitMQ 官方仓库

1️⃣ 导入 Erlang 仓库
```agsl
curl -s https://packagecloud.io/install/repositories/rabbitmq/erlang/script.rpm.sh | sudo bash
```

2️⃣ 安装 Erlang
```agsl
yum install -y erlang
```


3️⃣ 验证 Erlang
```agsl
erl -version
```


能看到版本号即可（不报错就行）

三、安装 RabbitMQ

1️⃣ 导入 RabbitMQ 仓库
```agsl
curl -s https://packagecloud.io/install/repositories/rabbitmq/rabbitmq-server/script.rpm.sh | sudo bash
```

2️⃣ 安装 RabbitMQ Server
```agsl
yum install -y rabbitmq-server
```


四、启动 RabbitMQ（重点）

1️⃣ 启动服务
```agsl
systemctl start rabbitmq-server
```


2️⃣ 设置开机自启
```agsl
systemctl enable rabbitmq-server
```


3️⃣ 查看状态（一定要看）
```agsl
systemctl status rabbitmq-server
```



看到：

active (running)


说明 RabbitMQ 已经跑起来了 ✅

五、开启 Web 管理界面（强烈推荐）
```agsl
rabbitmq-plugins enable rabbitmq_management
```



重启服务：
```agsl
systemctl restart rabbitmq-server
```


访问管理界面

浏览器打开：

http://服务器IP:15672


默认账号密码：

guest / guest


⚠️ 注意：

guest 只能 localhost 登录

如果是远程服务器，下一步必须创建用户

六、创建可远程访问的用户（必做）

1️⃣ 新建用户
```agsl
rabbitmqctl add_user admin 123456
```


2️⃣ 设为管理员
```agsl
rabbitmqctl set_user_tags admin administrator
```

3️⃣ 授权虚拟主机 /
```agsl
rabbitmqctl set_permissions -p / admin ".*" ".*" ".*"
```

七、放行防火墙端口
```agsl
firewall-cmd --permanent --add-port=5672/tcp
firewall-cmd --permanent --add-port=15672/tcp
firewall-cmd --reload
```



端口说明：

端口	用途

5672	Java 程序连接
15672	Web 管理界面
八、验证 RabbitMQ 是否真的 OK（很重要）

1️⃣ 端口监听
```agsl
netstat -anp | grep 5672
```


2️⃣ 管理界面能访问
http://IP:15672

3️⃣ Java 配置示例
```agsl
spring:
  rabbitmq:
    host: 服务器IP
    port: 5672
    username: admin
    password: 123456
    virtual-host: /

```

九、常见错误速查（你之前那个错）

错误	原因

Connection refused	RabbitMQ 没启动
Handshake failed	用户名密码错
ACCESS_REFUSED	没授权 vhost
guest 登录失败	远程登录被禁

🚀 方案二（更快）：Docker 安装（推荐开发环境）

如果你只是 学习 / 本地测试，这更省事：

```agsl
docker run -d \
  --name rabbitmq \
  -p 5672:5672 \
  -p 15672:15672 \
  rabbitmq:3.12-management

```

🧠 面试加分点（你现在就能说）

RabbitMQ 在 CentOS 7 上必须使用官方 Erlang 源，
否则会因为 Erlang 版本不兼容导致服务启动失败。
