# 基于 Java Swing 的简易图书管理系统

## 项目简介

本项目是 Java 程序设计课程设计作品，使用 Java Swing 图形界面实现图书信息管理。系统支持图书的新增、删除、修改、查询、刷新列表等功能，并通过本地文本文件保存图书数据，程序关闭后再次启动仍能读取已有记录。

项目不依赖数据库，适合练习 Java 面向对象、集合、Swing 组件、事件监听和文件 IO。

## 开发环境

- 开发工具：Eclipse IDE
- JDK 版本：JDK 11
- 操作系统：Windows
- 技术栈：Java、Swing、文件 IO

## 项目结构

```text
swingLab/
├── src/
│   ├── model/
│   │   └── Book.java
│   ├── service/
│   │   └── BookService.java
│   ├── view/
│   │   └── BookManageFrame.java
│   └── Main.java
└── data/
    └── book.txt
