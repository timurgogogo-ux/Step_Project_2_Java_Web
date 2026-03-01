<!DOCTYPE html>
<html>
<head>
    <title>Users</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">
    <h1>${user.name}</h1>
    <img src="${user.photoUrl}" width="200" class="mb-3"/>
    <form method="post">
        <button name="action" value="yes" class="btn btn-success">Yes</button>
        <button name="action" value="no" class="btn btn-danger">No</button>
    </form>
</body>
</html>