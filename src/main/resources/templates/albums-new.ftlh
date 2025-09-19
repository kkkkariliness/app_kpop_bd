<!--
fix me: нет русского языка, есть лишнее поле, которого нет в базе данных
-->
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <title>Создать новый альбом</title>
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
<h1>Создать новый альбом</h1>

<form id="albumForm" action="/albums/save" method="post">
    <label for="title">Название альбома:</label>
    <input type="text" id="title" name="title" value="${album.title!''}">
    <#if errors?? && errors.title??>
        <div id="titleError" class="error-message">${errors.title}</div>
    <#else>
        <div id="titleError" class="error-message" style="display:none;"></div>
    </#if>


    <label for="group">Группа:</label>
    <select id="group" name="group.groupID">
        <option value="">-- Выберите группу --</option>
        <#list groups as group>
            <option value="${group.groupID}" <#if album.group?? && album.group.groupID?? && album.group.groupID == group.groupID>selected</#if>>
                ${group.name}
            </option>
        </#list>
    </select>

    <label for="artist">Исполнитель:</label>
    <select id="artist" name="artist.artistID">
        <option value="">-- Выберите исполнителя --</option>
    </select>

    <label for="releaseDate">Дата выпуска:</label>
    <input type="date" id="releaseDate" name="releaseDate" value="<#if album.releaseDate??>${album.releaseDate}</#if>">
    <#if errors?? && errors.releaseDate??>
        <div id="releaseDateError" class="error-message">${errors.releaseDate}</div>
    <#else>
        <div id="releaseDateError" class="error-message" style="display:none;"></div>
    </#if>

    <button type="submit" class="action-button create-button">Создать альбом</button>
</form>

<a href="/albums" class="action-button back-button">Вернуться к альбомам</a>

<script>
    document.addEventListener('DOMContentLoaded', function () {
        const allArtists = JSON.parse('${allArtistsJson?no_esc}');
        const artistSelect = document.getElementById('artist');
        const groupSelect = document.getElementById('group');

        function populateArtists(artistsToDisplay) {
            const currentArtistId = artistSelect.value;
            artistSelect.innerHTML = '<option value="">-- Выберите исполнителя --</option>';
            artistsToDisplay.forEach(artist => {
                const option = document.createElement('option');
                option.value = artist.artistID;
                option.textContent = artist.name;
                artistSelect.appendChild(option);
            });
            if (artistsToDisplay.some(artist => artist.artistID == currentArtistId)) {
                artistSelect.value = currentArtistId;
            } else {
                artistSelect.value = '';
            }
        }

        groupSelect.addEventListener('change', function () {
            const selectedGroupId = this.value;
            artistSelect.value = '';

            let filteredArtists;
            if (selectedGroupId) {
                filteredArtists = allArtists.filter(artist => artist.groupID == Number(selectedGroupId));
            } else {
                filteredArtists = allArtists;
            }
            populateArtists(filteredArtists);
        });

        artistSelect.addEventListener('change', function () {
            const selectedArtistId = this.value;
            if (selectedArtistId) {
                const selectedArtist = allArtists.find(artist => artist.artistID == Number(selectedArtistId));
                if (selectedArtist && selectedArtist.groupID) {
                    groupSelect.value = selectedArtist.groupID;
                } else {
                    groupSelect.value = '';
                }
            }
        });

        function initializeNewAlbumForm() {
            const initialGroupId = '${(album.group.groupID?c)!""}';
            const initialArtistId = '<#if album.artist?? && album.artist.artistID??>${album.artist.artistID?c}</#if>';
            if (initialArtistId) {
                artistSelect.value = initialArtistId;
            }
            if (initialGroupId) {
                groupSelect.value = initialGroupId;
            } else {
                groupSelect.value = '';
            }

            groupSelect.dispatchEvent(new Event('change'));

            if (initialArtistId) {
                if(artistSelect.querySelector('option[value="' + initialArtistId + '"]')) {
                    artistSelect.value = initialArtistId;
                }
            }
        }

        initializeNewAlbumForm();
    });
</script>

</body>
</html>