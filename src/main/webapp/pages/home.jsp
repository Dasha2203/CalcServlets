<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" integrity="sha384-tViUnnbYAV00FLIhhi3v/dWt3Jxw4gZQcNoSCxCIFNJVCx7/D55/wXsrNIRANwdD" crossorigin="anonymous">
</head>
<body class="min-vh-100">

<div class="container">
    <h1>Calculator</h1>
    <form>
        <div class="mb-3">
            <label for="num1" class="form-label">Number one</label>
            <input type="number" class="form-control" id="num1">
        </div>
        <div class="mb-3">
            <label for="num2" class="form-label">Number two</label>
            <input type="number" class="form-control" id="num2">
        </div>
        <div class="mb-3 form-check">
            <input type="checkbox" class="form-check-input" id="exampleCheck1">
            <label class="form-check-label" for="exampleCheck1">Check me out</label>
        </div>
        <select class="form-select" aria-label="Default select example">
            <option selected>Select operator</option>
            <option value="add">+</option>
            <option value="subtr">-</option>
            <option value="multi">*</option>
            <option value="div">/</option>
        </select>
        <button type="submit" class="btn btn-primary">Calculate</button>
    </form>

    <div class="h3">
        Result: <span>${result}</span>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>
