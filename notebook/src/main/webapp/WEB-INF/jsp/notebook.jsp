<%@ page language="java" contentType="text/html; charset=utf-8"
    pageEncoding="utf-8"%>
<!DOCTYPE html>

<html>

<head>
    <meta charset="utf-8">
<title>
    notebook
</title>
<link rel="shortcut icon" href="">
<meta name="viewport" content="width=device-width,initial-scale=1,maximum-scale=1,minimum-scale=1,user-scalable=no">
<meta name="msapplication-tap-highlight" content="no">
<meta name="apple-mobile-web-app-capable" content="yes">
<meta name="robots" content="noindex">
<meta name="robots" content="noarchive">
<meta http-equiv="X-UA-Compatible" content="IE=Edge,chrome=1">
<meta name="renderer" content="webkit">
<meta name="Copyright" content=" 本页版权归天高科技工作室所有。All Rights Reserved">
<meta name="Description" content=" GCU JavaEE实训，,记本,notebook">
<meta name="Keywords" content=" notebook, GCU">
<link href="${pageContext.request.contextPath }/res/css/common.css" rel="stylesheet"><link href="${pageContext.request.contextPath }/res/css/notebook.css" rel="stylesheet"></head>

<body ontouchstart>
    <section id="loginAndRegister" class="login container-fluid form-group">
    <h3 id="title">登录</h3>
    <section class="form-group">
        <label for="userName">用户名</label>
        <input id="userName" class="form-control" maxlength="10" type="text">
    </section>
    <section class="form-group">
        <label for="password">密码</label>
        <input id="password" class="form-control" maxlength="8" type="password">
    </section>
    <section class="login-button-group tc">
    <button id="submitBtn" class="login-btn btn btn-info">登录</button>
        <button id="switchBtn" class="switch-btn">没有帐号?切换注册</button>
    </section>
</section>
    <section class="edit-section">
    <nav class="edit-nav row">
        <h1 class="col-xs-8">笔记</h1>
        <section class="col-xs-3">
            <button id="saveBtn" class="col-xs-5 btn btn-primary">保存</button>
            <section class="col-xs-2"></section>
            <button id="exitBtn" class="col-xs-5 btn btn-danger">退出</button>
        </section>
    </nav>
    <section class="edit-context">
        <textarea id="noteEdit"></textarea>
    </section>
</section>
    <section id="mask" class="mask"></section>
<script type="text/javascript" src="${pageContext.request.contextPath }/res/js/common.js"></script><script type="text/javascript" src="${pageContext.request.contextPath }/res/js/notebook.js"></script></body>

</html>