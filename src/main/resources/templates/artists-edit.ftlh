<!--
fix me: нет русского языка
-->
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Редактировать исполнителя</title>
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
<h1>Редактировать исполнителя</h1>

<form id="artistForm" action="/artists/update/${artist.artistID}" method="post">
    <label for="name">Имя:</label>
    <input type="text" id="name" name="name" value="${artist.name!}" required>
    <#if errors?? && errors.name??>
        <div class="error-message">${errors.name}</div>
    </#if>
    <br>

    <label for="gender">Пол:</label>
    <select id="gender" name="gender">
        <option value="Male" <#if artist.gender == "Male">selected</#if>>Мужской</option>
        <option value="Female" <#if artist.gender == "Female">selected</#if>>Женский</option>
        <option value="Other" <#if artist.gender == "Other">selected</#if>>Другой</option>
    </select>
    <#if errors?? && errors.gender??>
        <div class="error-message">${errors.gender}</div>
    </#if>
    <br>

    <label for="birthdate">Дата рождения:</label>
    <input type="date" id="birthdate" name="birthdate" value="${formattedBirthdate!}">
    <#if errors?? && errors.birthdate??>
        <div class="error-message">${errors.birthdate}</div>
    </#if>

    <br>
    <label for="groupID">Группа:</label>
    <select id="groupID" name="group">
        <option value="">Нет</option>
        <#list groups as group>
            <option value="${group.groupID}"
                    <#if artist.group?has_content && artist.group.groupID
                    == group.groupID>selected</#if>>${group.name}</option>
        </#list>
    </select>
    <br>

    <button type="submit" class="action-button update-button">Обновить исполнителя</button>
</form>

<a href="/artists" class="action-button back-button">Вернуться к исполнителям</a>

</body>
</html>