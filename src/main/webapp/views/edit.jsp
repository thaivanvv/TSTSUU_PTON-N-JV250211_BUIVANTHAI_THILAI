<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: user
  Date: 03/10/2025
  Time: 1:13 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Edit Flight</title>
    <style>
        body{
            display: flex;
            justify-content: center;
            align-items: center;
        }
        form{
            display: flex;
            flex-direction: column;
            gap: 5px;
            padding: 10px;
            justify-content: center;
            align-items: center;
        }
        .errors{
            color: red;
        }
    </style>
</head>
<body>
<form:form action="/flights/edit/" modelAttribute="flight" method="post">
    <h1>XUA CHUYEN BAY</h1>
    <form:label path="flightName">Flight name</form:label>
    <form:input path="flightName"/>
    <form:errors path="flightName" cssClass="errors"/>

    <form:label path="startingPoint">Diem xuat phat</form:label>
    <form:input path="startingPoint"/>
    <form:errors path="destination" cssClass="errors"/>

    <form:label path="destination">Diem den</form:label>
    <form:input path="destination"/>
    <form:errors path="destination" cssClass="errors"/>

    <form:label path="departureDate">ngay Khoi hanh</form:label>
    <form:input path="departureDate" type="date"/>
    <form:errors path="departureDate" cssClass="errors"/>

    <form:label path="travelTime">Thoi gian bay</form:label>
    <form:input path="travelTime"/>
    <form:errors path="travelTime" cssClass="errors"/>

    <form:label path="timeUnit">Don vi tinh</form:label>
    <form:input path="timeUnit"/>
    <form:errors path="timeUnit" cssClass="errors"/>

    <form:label path="travelImage">Url chuyen bay</form:label>
    <form:input path="travelImage"/>
    <form:errors path="travelImage" cssClass="errors"/>

    <form:label path="travelImage">Url chuyen bay</form:label>
    <form:input path="travelImage"/>
    <form:errors path="travelImage" cssClass="errors"/>

    <form:label path="status">Trang thai chuyen bay</form:label>
    <form:select path="status">
        <form:option value="0" label="Huy bo"/>
        <form:option value="1" label="dang thuc hien"/>
        <form:option value="2" label="Hoan thanh"/>
    </form:select>
    <form:errors path="travelImage" cssClass="errors"/>
    <input type="submit" class="btn">
</form:form>

<c:if test="${not empty message}">
    <script>
        alert("${message}")
    </script>
</c:if>
</body>
</html>
