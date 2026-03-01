<!DOCTYPE html>
<html>
<head>
    <title>Liked Users</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">

<h2>Liked Users</h2>

<#if likedUsers?size == 0>
    <p>You haven't liked anyone yet.</p>
<#else>
    <ul class="list-group">
        <#list likedUsers as user>
            <li class="list-group-item d-flex justify-content-between align-items-center">
                ${user.name}
                <a href="/messages/${user.id}" class="btn btn-primary btn-sm">
                    Open Chat
                </a>
            </li>
        </#list>
    </ul>
</#if>

<br>
<a href="/users" class="btn btn-secondary">Back to Users</a>

</body>
</html>