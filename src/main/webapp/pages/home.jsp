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

    <div class="container flex-grow-1 d-flex flex-column justify-content-center">
        <div class="col-6 mx-auto h-100 d-flex flex-column justify-content-center">
            <h1 class="h1">Calculator</h1>
            <form action="/" method="post">
                <div class="mb-3">
                    <label for="num1" class="form-label">Number one</label>
                    <input name="num1" type="number" class="form-control" id="num1">
                </div>
                <div class="mb-3">
                    <label for="num2" class="form-label">Number two</label>
                    <input name="num2" type="number" class="form-control" id="num2">
                </div>
                <select name="operation" class="form-select mb-3" aria-label="Default select example">
                    <option selected value="add">+</option>
                    <option value="subtr">-</option>
                    <option value="multi">*</option>
                    <option value="div">/</option>
                </select>
                <button type="submit" class="w-100 btn btn-primary">Calculate</button>
            </form>
            <c:if test="${result != null}">
                <div class="h3 mt-3 text-center w-100">
                    Result: <span class="text-primary">${result}</span>
                </div>
            </c:if>

            <c:if test="${errorMessage != null}">
                <div class="h3 mt-3 text-center w-100">
                    Result: <span class="text-danger">${errorMessage}</span>
                </div>
            </c:if>
        </div>
    </div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>
