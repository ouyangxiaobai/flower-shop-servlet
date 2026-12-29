# 在线鲜花商城

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/47317) · [GitHub](https://github.com/ouyangxiaobai/flower-shop-servlet) · [Gitee](https://gitee.com/asdfasdasdfe/flower-shop-servlet)

商城覆盖鲜花分类浏览、商品详情、购物车和订单管理。前台与管理端均使用 JSP 展示内容，Servlet 处理请求。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 鲜花分类与商品卡片

![鲜花分类与商品卡片](docs/1.png)

### 商品详情

![商品详情](docs/2.png)

### 购物车

![购物车](docs/3.png)

### 商品后台

![商品后台](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 8 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE db_flower_shop CHARACTER SET utf8mb4;
USE db_flower_shop;
SOURCE schema.sql;
~~~

## 部署应用

在 [Basedao](src/com/hr/dao/Basedao.java) 核对 JDBC 地址。启动容器前设置 DB_USERNAME 和 DB_PASSWORD。将 src 设为源码目录，WebContent 设为 Web 根目录，核对 [欢迎页](WebContent/WEB-INF/web.xml) 中的 indexSelect 映射。

建议使用隔离的 JDK 8、Tomcat 8.5 和 MySQL 5.7 环境。按文末清单补齐有权使用的依赖，将业务依赖放入 WEB-INF/lib。Servlet 和 JSP API 由容器提供。

若 Tomcat 使用 8080 端口，部署上下文设为 `/FlowerShop`，访问 `http://localhost:8080/FlowerShop/`。请勿将本机数据库口令提交到仓库。

## 功能检查

准备两种鲜花并设置不同库存，在购物车修改数量后核对合计。下单后检查 easybuy_order 和 easybuy_order_detail，确认同一订单号下的明细数量。

## 原工程依赖清单

下列文件名从原工程提取，仅用于定位依赖，不包含二进制文件。旧工程可能同时保留同一组件的多个版本，部署前请核对兼容性。

~~~text
classes12.jar
jstl-1.2.jar
mysql-connector-java-5.1.21.jar
servlet-api.jar
smartupload.jar
~~~

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
