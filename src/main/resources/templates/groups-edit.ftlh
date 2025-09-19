<!--
fix me: нет русского языка
-->
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Редактировать группу</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f4f4f4;
            color: #333;
        }

        h1 {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
        }

        form {
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
            max-width: 500px;
            margin: 0 auto 20px auto;
        }

        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
        }

        input[type="text"],
        input[type="number"],
        input[type="date"],
        select {
            width: 100%;
            padding: 8px;
            margin-bottom: 15px;
            border: 1px solid #ddd;
            border-radius: 4px;
            box-sizing: border-box;
        }

        .error-message {
            color: #d9534f;
            font-size: 14px;
            margin-top: -10px;
            margin-bottom: 10px;
            display: block;
        }

        .action-button {
            display: inline-block;
            padding: 10px 20px;
            font-size: 16px;
            cursor: pointer;
            text-align: center;
            text-decoration: none;
            color: white;
            border: none;
            border-radius: 5px;
            margin-top: 10px;
            transition: background-color 0.3s ease;
        }

        .update-button {
            background-color: #4CAF50;
        }

        .update-button:hover {
            background-color: #45a049;
        }

        .back-button {
            background-color: #007bff;
            margin-top: 20px;
            display: block;
            width: fit-content;
            margin-left: auto;
            margin-right: auto;
        }

        .back-button:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
<h1>Редактировать группу</h1>

<form id="groupForm" action="/groups/update/${group.groupID}" method="post">
    <label for="name">Название:</label>
    <input type="text" id="name" name="name" value="${group.name!}" required>
    <#if errors?? && errors.name??>
        <div class="error-message">${errors.name}</div>
    </#if>
    <br>

    <label for="debutYear">Год дебюта:</label>
    <input type="number" id="debutYear" name="debutYear" value="${group.debutYear!?c}" required>
    <#if errors?? && errors.debutYear??>
        <div class="error-message">${errors.debutYear}</div>
    </#if>
    <br>

    <label for="company">Компания:</label>
    <input type="text" id="company" name="company" value="${group.company!}" required>
    <#if errors?? && errors.company??>
        <div class="error-message">${errors.company}</div>
    </#if>
    <br>

    <button type="submit" class="action-button update-button">Обновить</button>
</form>
<a href="/groups" class="action-button back-button">Вернуться к группам</a>

</body>
</html>