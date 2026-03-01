<!DOCTYPE html>
<html>
<head>
    <title>Messages</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-4">

<h2>Chat with ${user.name}</h2>

<div class="border rounded p-3 mb-3" style="height: 300px; overflow-y: scroll;">
    <#if messages?size == 0>
        <p>No messages yet.</p>
    <#else>
        <#list messages as message>
            <div class="mb-2">
                <strong>${message.fromName}:</strong>
                ${message.text}
            </div>
        </#list>
    </#if>
</div>

<form method="post">
    <div class="input-group">
        <input type="text" name="text" class="form-control" placeholder="Type message..." required>
        <button class="btn btn-success" type="submit">Send</button>
    </div>
</form>

<br>
<a href="/liked" class="btn btn-secondary">Back to Liked</a>

</body>
</html>