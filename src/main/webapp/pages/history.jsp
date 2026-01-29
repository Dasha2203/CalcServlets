<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" integrity="sha384-tViUnnbYAV00FLIhhi3v/dWt3Jxw4gZQcNoSCxCIFNJVCx7/D55/wXsrNIRANwdD" crossorigin="anonymous">
</head>
<body class="min-vh-100 d-flex flex-column">
    <jsp:include page="../components/header.jsp"/>
    <div class="container flex-grow-1 d-flex flex-column">
        <div class="mb-2 col-6 mx-auto h-100 d-flex flex-column justify-content-center">
            <h1 class="h1">History</h1>
        </div>
        <c:if test="${history.size() == 0}">
            <p class="h4 text-center">No data yet</p>
        </c:if>

        <c:if test="${history.size() > 0}">
            <ul class="mb-3 list-group">
                <c:forEach items="${history}" var="operation">
                    <li class="list-group-item">
                        <span class="fw-semibold">${operation.a}</span>
                        <span class="text-info">${operation.type}</span>
                        <span class="fw-semibold">${operation.b}</span> =
                        <span class="text-primary">${operation.result}</span>
                    </li>
                </c:forEach>
            </ul>
        </c:if>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>