[默认模块.md](https://github.com/user-attachments/files/23910273/default.md)
## 

# API帮助文档及说明文档

## 1.项目说明

**总过程**

1.九月大二转专业进入计科，原专业生物，因转前没有很好的规划，此时还是负基础

2.九月-十月开始补C语言，和数据结构（现在暂停了），还在摸索适应中.......

3.十月初才了解到工作室，才对这个专业有了一定了解

4.十月底，决定好方向和想要加入的工作室，开始准备考核

5.下载了我的idea，跟着黑马的Java基础上部，学完面向对象进阶以后，继续学习MySQL基础，此过程大概用时20天

6.开始学习Javaweb，跳过了前端部分（做好后端部分以后，我直接在APIfox导出API文档给AI然后联调的）

然后发现这里也有MySQL！过一下语法

7.学到案例以后，刚开始跟着敲那个智能辅助系统，后面开始搭自己的系统，然后用他讲的功能迁移到我自己的系统上

8.但是有一些像注册，借书还书，管理端和用户端分离，这些他的案例没有涉及的，所以是我自行写的，从建表到IOC的搭建，再到mybatist控制数据库，然后调试接口，出了bug就改，但是实在搞不懂就问AI、AI真是好老师

9.到这里又用时15天，然后后端弄好以后昨天让AI生成了前端![1764724941090](C:\Users\Violet\AppData\Roaming\Typora\typora-user-images\1764724941090.png)

10.然后根据AI提示修正了上传文件的接口，之前没有返回url，文件也没有放进前端的静态资源，前端找不到，之后调整了一些不合理的参数，比如用户查询借书表的时候我是拿ID（借书表里user_book_borrowing_form_user_id_fk外键）查的，还需要用户自己输入ID，不合理，后面改成传入用户名称，不需要用户手动查询了，就这样修修改改，然后完成。

**从数据库搭表，设计字段，搭项目框架，设计接口都是我自己弄得，绝对没有去GitHub上找，中间依靠了Javaweb课程以及AI，但是百分之八十都是我自己敲的**

## 

## 2.已知但还未解决的问题

1.jwt的密钥暂时用的固定值

2.密码没有加密

3.还有管理人员应该可以管理用户（感觉和管理书籍一样所以暂时没做）

4.用户应该被限制最多借阅书籍，可以在借书前先查询一下借书表，找到没有归还的书籍，大于某个数就禁止借阅，回复借阅已达上限

5.数据库没有做查询的索引，书库量大以后性能不高



其他功能

1.管理人员应该可以拉黑用户（计算逾期时间）

2.还可以添加借阅的数据分析，为展现最受欢迎的书籍

3.还可以添加评论，收藏



**还有许久不规范的写法，以及可以优化的地方，随着后期继续学习，改进空间非常大**





















title: 默认模块
language_tabs:

  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
code_clipboard: true
highlight_theme: darkula
headingLevel: 2
generator: "@tarslib/widdershins v4.0.30"





# 默认模块

Base URLs:

* <a href="http://prod-cn.your-api-server.com">正式环境: http://prod-cn.your-api-server.com</a>

# Authentication

# Default

## GET 书籍查询

GET /api/books

> Body 请求参数

```json
{
  "category": "历史社科"
}
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|page|query|string| 是 |none|
|pageSize|query|string| 是 |none|
|jwt-token|header|string| 是 |none|
|body|body|object| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## DELETE 删除书籍

DELETE /localhost:8080/api/manager/books/{id}

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|id|path|string| 是 |none|
|jwt-token|header|string| 否 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## POST 添加书籍

POST /localhost:8080/api/manager/books

> Body 请求参数

```json
{
  "bookName": "Java编程思想cs",
  "cover": "https://example.com/covers/java.jpg",
  "author": "Bruce Eckel",
  "publisher": "机械工业出版社",
  "category": "计算机",
  "stock": 50
}
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|jwt-token|header|string| 否 |none|
|body|body|object| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## POST 上传图片

POST /api/manager/upload

> Body 请求参数

```yaml
image: file://D:\book_covers\微信图片_20251128190305_29_2.jpg

```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|jwt-token|header|string| 否 |none|
|body|body|object| 是 |none|
|» image|body|string(binary)| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## PUT 修改书籍

PUT /api/manager/books

> Body 请求参数

```json
{
  "bookName": "java"
}
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|id|query|string| 否 |none|
|jwt-token|header|string| 否 |none|
|body|body|object| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## POST 登录

POST /api/user/login

> Body 请求参数

```json
{
  "userName": "张三",
  "password": "123456",
  "id": 1
}
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|body|body|object| 是 |none|
|» userName|body|string| 是 |none|
|» password|body|string| 是 |none|
|» id|body|integer| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## GET 查询借书表

GET /api/checks

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|userName|query|string| 否 |none|
|jwt-token|header|string| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## PUT 还书

PUT /api/user/return

> Body 请求参数

```json
[
  {
    "id": 4,
    "user_id": 1,
    "book_id": 4,
    "book_name": "围城",
    "create_time": "2025-12-02 00:20:01",
    "due_time": "2026-01-01 00:20:01"
  }
]
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|jwt-token|header|string| 是 |none|
|body|body|array[object]| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## POST 注册

POST /api/login

> Body 请求参数

```json
{
  "userName": "xli",
  "password": "123456",
  "job": "学生",
  "createTime": "2025-12-02 13:03:57"
}
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|body|body|object| 是 |none|
|» userName|body|string| 是 |none|
|» password|body|string| 是 |none|
|» job|body|string| 是 |none|
|» createTime|body|string| 是 |none|

> 返回示例

> 200 Response

```json
{}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## POST 管理登录

POST /api/manager/login

> Body 请求参数

```json
{
  "mangerName": "xiaozhu",
  "password": "123456"
}
```

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|body|body|object| 是 |none|

> 返回示例

> 200 Response

```json
{
  "code": 1,
  "msg": "success",
  "data": "eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoibWFuYWdlciIsIk5hbWUiOm51bGwsImV4cCI6MTc2NDcxMTAzOX0.swhUbgglrhSFxvUF2WZ8SrFotqsmSF3uRqoSwfy6xGk"
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## PUT 还书

PUT /api/user/borrow

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|id|query|string| 否 |none|
|userName|query|string| 否 |none|
|jwt-token|header|string| 否 |none|

> 返回示例

> 200 Response

```json
{
  "code": 1,
  "msg": "success",
  "data": null
}
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## GET 查询所有借书记录

GET /api/manager/check

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|jwt-token|header|string| 否 |none|

> 返回示例

> 200 Response

```json
[
  {
    "id": 1,
    "userId": "1",
    "bookId": "1",
    "createTime": "2025-12-01 13:30:38",
    "dueTime": null,
    "returnTime": null
  },
  {
    "id": 2,
    "userId": "1",
    "bookId": "3",
    "createTime": "2025-12-01 18:04:40",
    "dueTime": null,
    "returnTime": "2025-12-01 20:15:57"
  },
  {
    "id": 3,
    "userId": "1",
    "bookId": "3",
    "createTime": "2025-12-01 20:03:57",
    "dueTime": "2025-12-31 20:03:57",
    "returnTime": "2025-12-01 20:15:57"
  },
  {
    "id": 4,
    "userId": "1",
    "bookId": "4",
    "createTime": "2025-12-02 00:20:01",
    "dueTime": "2026-01-01 00:20:01",
    "returnTime": null
  },
  {
    "id": 7,
    "userId": "1",
    "bookId": "6",
    "createTime": "2025-12-02 18:17:22",
    "dueTime": "2026-01-01 18:17:22",
    "returnTime": null
  }
]
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

## GET 查询用户

GET /api/manager/checkUser

### 请求参数

|名称|位置|类型|必选|说明|
|---|---|---|---|---|
|jwt-token|header|string| 否 |none|

> 返回示例

> 200 Response

```json
[
  {
    "id": 1,
    "userName": "张三",
    "password": "123456",
    "job": "学生",
    "createTime": "2025-11-30 11:00:07"
  },
  {
    "id": 2,
    "userName": "李四",
    "password": "123456",
    "job": null,
    "createTime": "2025-11-30 11:00:47"
  },
  {
    "id": 3,
    "userName": "王五",
    "password": "123456",
    "job": "学生",
    "createTime": "2025-12-02 15:36:24"
  },
  {
    "id": 4,
    "userName": "xli",
    "password": "123456",
    "job": "学生",
    "createTime": "2025-12-02 13:03:57"
  },
  {
    "id": 5,
    "userName": "zxy",
    "password": "123321",
    "job": "学生",
    "createTime": "2025-12-02 22:17:35"
  }
]
```

### 返回结果

|状态码|状态码含义|说明|数据模型|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### 返回数据结构

# 数据模型

