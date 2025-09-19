<!--
fix me: нет русского языка
-->
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Добавить нового исполнителя</title>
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

        .create-button {
            background-color: #4CAF50;
        }

        .create-button:hover {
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
<h1>Добавить нового исполнителя</h1>

<form id="artistForm" action="/artists/save" method="post">
    <label for="name">Имя:</label>
    <input type="text" id="name" name="name" value="${artist.name!}" required>
    <#if errors?? && errors.name??>
        <div class="error-message">${errors.name}</div>
    </#if>
    <br>

    <select id="gender" name="gender">
        <option value="Male">Мужской</option>
        <option value="Female">Женский</option>
        <option value="Other">Другой</option>
    </select>
    <br>

    <label for="birthdate">Дата рождения:</label>
    <input type="date" id="birthdate" name="birthdate" required>
    <#if errors?? && errors.birthdate??>
        <div class="error-message">${errors.birthdate}</div>
    </#if>

    <br>
    <label for="groupID">Группа:</label>
    <select id="groupID" name="group">
        <option value="">Нет</option>
        <#list groups as group>
            <option value="${group.groupID}">${group.name}</option>
        </#list>
    </select>
    <br>

    <button type="submit" class="action-button create-button">Добавить исполнителя</button>
</form>

<a href="/artists" class="action-button back-button">Вернуться к исполнителям</a>

</body>
</html>
