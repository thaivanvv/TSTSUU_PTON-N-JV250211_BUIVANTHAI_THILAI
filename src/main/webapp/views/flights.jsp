<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 03/10/2025
  Time: 12:18 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>List Of flights</title>
    <style>
        body{
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            background-color: darkgray;
        }
        .addBtn{
            height: 35px;
            padding: 5px;
            background-color: darkgreen;
            color: white;
            border-radius: 5px;
        }
        .search-box{
            display: flex;
            gap: 10px;
        }
        .searchBtn{
            height: 35px;
            padding: 5px;
            background-color: darkred;
            color: white;
            border-radius: 5px;
        }
        table{
            width: 100%;
        }
        th{
            background-color: darkgreen;
            color: white;
            text-align: center;
        }
        td{
            padding-left: 5px;
        }
        .active{
            color: black;
        }
        .inactive{
            color: blue;
        }
        img{
            width: 40px;
            height: 40px;
        }
    </style>
</head>
<body>
    <h1>Danh sách chuyến bay</h1>
    <a class="addBtn" href="/flights/add">Add New Flight</a>
    <form class="search-box" action="/flights" method="get">
        <input type="text" name="searchName" value="${seachName}" placeholder="search">
        <button class="searchBtn">Search</button>
    </form>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Xuất phát</th>
            <th>Điểm đến</th>
            <th>Ngày Kh</th>
            <th>Thời gian bay</th>
            <th>Đơn vị tính</th>
            <th>Url tuyến đường</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
            <c:forEach items="${flights}" var="f" varStatus="loop">
                <tr>
                    <td>${loop.index + 1}</td>
                    <td>${f.flightName}</td>
                    <td>${f.startingPoint}</td>
                    <td>${f.destination}</td>
                    <td>${f.departureDate}</td>
                    <td>${f.travelTime}</td>
                    <td>${f.timeUnit}</td>
                    <td><img src="${f.travelImage}" alt="${flightName}"></td>
                    <td>${f.status}</td>
                    <td>
                        <a href="/flights/edit/${f.flightId}" style="color: red">Edit</a>
                        <a href="/flights/delete/${f.flightId}" style="color:blue">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:forEach var="p" items="${pages}">
        <a href="/flights?page=${p}&searchName=${searchName}" class="${(p - 1) == page ? "active" : "inactive"}">${p}</a>
    </c:forEach>

    <c:if test="${not empty message}">
        <script>
            alert("${message}")
        </script>
    </c:if>
</body>
</html>
