<!--
fix me: нет русского языка
-->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Управление группами</title>
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
            border: 1px solid black;
        }

        th, td {
            border: 1px solid black;
            padding: 8px;
            text-align: left;
        }

        .add-button {
            display: inline-block;
            padding: 10px 20px;
            font-size: 16px;
            cursor: pointer;
            text-align: center;
            text-decoration: none;
            color: white;
            background-color: #4CAF50;
            border: none;
            border-radius: 5px;
            margin-top: 20px;
        }

        .add-button:hover {
            background-color: #45a049;
        }

        .home-button {
            display: inline-block;
            padding: 10px 20px;
            font-size: 16px;
            cursor: pointer;
            text-align: center;
            text-decoration: none;
            color: white;
            background-color: #007bff;
            border: none;
            border-radius: 5px;
            margin-top: 20px;
            margin-left: 10px;
        }

        .home-button:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>
<h1>Управление группами</h1>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Название</th>
        <th>Год дебюта</th>
        <th>Компания</th>
        <th>Действия</th>
    </tr>
    </thead>
    <tbody>
    <#list groups as group>
        <tr>
            <td>${group.groupID}</td>
            <td>${group.name}</td>
            <td>${group.debutYear}</td>
            <td>${group.company}</td>
            <td>
                <a href="/groups/edit/${group.groupID}">Редактировать</a>
                <form action="/groups/delete/${group.groupID}"
                      method="post" style="display:inline;"
                      onsubmit="return confirm('Вы уверены, что хотите удалить эту группу?');">
                    <button type="submit" style="color: red;">Удалить</button>
                </form>
            </td>
        </tr>
    </#list>
    </tbody>
</table>

<a href="/groups/new" class="add-button">Добавить новую группу</a>
<a href="/" class="home-button">Вернуться на главную</a>

</body>
</html>