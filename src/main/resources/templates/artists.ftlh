<!--
fix me: нет русского языка
-->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Управление исполнителями</title>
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
<h1>Управление исполнителями</h1>

<table>
    <thead>
    <tr>
        <th>ID</th>
        <th>Имя</th>
        <th>Пол</th>
        <th>Дата рождения</th>
        <th>Группа</th>
        <th>Действия</th>
    </tr>
    </thead>
    <tbody>
    <#list artists as artist>
        <tr>
            <td>${artist.artistID}</td>
            <td>${artist.name}</td>
            <td>${artist.gender}</td>
            <td>${artist.birthdate}</td>
            <td>
                <#if artist.group??>
                    ${artist.group.name}
                <#else>
                    Не указано
                </#if>
            </td>
            <td>
                <a href="/artists/edit/${artist.artistID}">Редактировать</a>
                <form action="/artists/delete/${artist.artistID}"
                      method="post" style="display:inline;"
                      onsubmit="return confirm('Вы уверены, что хотите удалить этого исполнителя?');">
                    <button type="submit" style="color: red;">Удалить</button>
                </form>
            </td>
        </tr>
    </#list>
    </tbody>
</table>

<a href="/artists/new" class="add-button">Добавить нового исполнителя</a>
<a href="/" class="home-button">Вернуться на главную</a>

</body>
</html>