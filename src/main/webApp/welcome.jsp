<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Космическое приключение</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            color: #fff;
            margin: 0;
            padding: 20px;
            background: #0a0a2a url('data:image/svg+xml,<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 100 100"><circle cx="20" cy="30" r="1" fill="white" opacity="0.7"/><circle cx="60" cy="70" r="1" fill="white" opacity="0.5"/><circle cx="80" cy="20" r="1" fill="white" opacity="0.8"/></svg>');
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
            background: rgba(0, 20, 40, 0.9);
            padding: 30px;
            border-radius: 10px;
            border: 1px solid #00ffff;
            box-shadow: 0 0 20px rgba(0, 255, 255, 0.3);
        }
        h1 {
            color: #00ffff;
            text-align: center;
            text-shadow: 0 0 10px #00ffff;
        }
        .story {
            line-height: 1.6;
            margin: 20px 0;
            font-size: 16px;
        }
        .form-group {
            margin: 30px 0;
            text-align: center;
        }
        input[type="text"] {
            padding: 10px;
            font-size: 16px;
            width: 300px;
            background: #001a33;
            border: 1px solid #00ffff;
            color: white;
            border-radius: 5px;
        }
        button {
            padding: 12px 30px;
            font-size: 16px;
            background: #0066cc;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            margin: 10px;
            transition: background 0.3s;
        }
        button:hover {
            background: #00aaff;
            box-shadow: 0 0 10px #00aaff;
        }
        .error {
            color: #ff4444;
            text-align: center;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>🚀 ЗАТЕРЯННЫЙ В КОСМОСЕ 🚀</h1>

    <div class="story">
        <p>Год 2245. Вы - пилот космического корабля "Искатель", выполняющий рутинную исследовательскую миссию
            в отдаленном секторе Галактики Андромеды. Ваш корабль оснащен передовыми технологиями,
            но даже они не смогли предсказать внезапную аномалию пространства-времени.</p>

        <p>Во время прыжка через гиперпространство произошел сбой навигационной системы.
            Корабль вышел из варп-режима в неизвестной звездной системе. Системы повреждены,
            энергия на исходе, а связь с Центром управления потеряна.</p>

        <p>Вы просыпаетесь от сигналов тревоги. На мониторах - незнакомые созвездия.
            Сканеры показывают несколько интересных объектов поблизости: неизвестная планета,
            странные энергетические сигналы и обломки какого-то корабля.</p>

        <p>Ваша миссия теперь изменилась: <strong>выжить и найти путь домой</strong>.
            Каждое решение может привести к спасению или стать вашей последней ошибкой...</p>
    </div>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form method="post" class="form-group">
        <div>
            <label>
                <input type="text" name="playerName" placeholder="Введите ваше имя, капитан!" required>
            </label>
        </div>
        <button type="submit">Начать приключение</button>
    </form>
</div>
</body>
</html>