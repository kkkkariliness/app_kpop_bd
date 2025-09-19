<!--
fix me: нет русского языка, группа и артист в одном столбце
-->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Альбомы</title>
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

        .add-album-button {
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

        .add-album-button:hover {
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
<h1>Альбомы</h1>
<table>
    <thead>
    <tr>
        <th>Название</th>
        <th>Исполнитель</th>
        <th>Группа</th>
        <th>Дата выпуска</th>
        <th>Действия</th>
    </tr>
    </thead>
    <tbody>
    <#list albums as album>
        <tr>
            <td>${album.title}</td>
            <td>
                <#if album.artist??>
                    ${album.artist.name}
                <#else>
                    Не указано
                </#if>
            </td>
            <td>
                <#if album.group??>
                    ${album.group.name}
                <#else>
                    Не указано
                </#if>
            </td>
            <td>${album.releaseDate}</td>
            <td>
                <a href="/albums/edit/${album.albumID}">Редактировать</a>
                <form action="/albums/delete/${album.albumID}"
                      method="post" style="display:inline;"
                      onsubmit="return confirm('Вы уверены, что хотите удалить этот альбом?');">
                    <button type="submit" style="color: red;">Удалить</button>
                </form>
            </td>
        </tr>
    </#list>
    </tbody>
</table>

<a href="/albums/new" class="add-album-button">Добавить новый альбом</a>
<a href="/" class="home-button">Вернуться на главную</a>

</body>
</html>