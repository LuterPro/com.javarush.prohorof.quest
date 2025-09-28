<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Результат игры</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #0a0a2a;
            color: #fff;
            margin: 0;
            padding: 20px;
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
            background: rgba(0, 20, 40, 0.9);
            padding: 30px;
            border-radius: 10px;
            text-align: center;
        }
        .victory {
            border: 3px solid #00ff00;
            box-shadow: 0 0 30px rgba(0, 255, 0, 0.5);
        }
        .defeat {
            border: 3px solid #ff4444;
            box-shadow: 0 0 30px rgba(255, 0, 0, 0.5);
        }
        h1 {
            color: #00ffff;
            font-size: 2.5em;
            margin-bottom: 20px;
        }
        .result-message {
            font-size: 1.5em;
            margin: 20px 0;
            padding: 20px;
            background: rgba(255, 255, 255, 0.1);
            border-radius: 10px;
        }
        .victory-message { color: #00ff00; }
        .defeat-message { color: #ff4444; }
        .score {
            font-size: 2em;
            color: #ffcc00;
            margin: 20px 0;
        }
        .stats {
            background: #001a33;
            padding: 20px;
            border-radius: 10px;
            margin: 20px 0;
        }
        button {
            padding: 15px 30px;
            font-size: 18px;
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
            box-shadow: 0 0 15px #00aaff;
        }
    </style>
</head>
<body>
<div class="container ${gameState.victory ? 'victory' : 'defeat'}">
    <c:choose>
        <c:when test="${gameState.victory}">
            <h1>🎉 ПОБЕДА! 🎉</h1>
            <div class="result-message victory-message">
                <p>Поздравляем, капитан ${gameState.playerName}!</p>
                <p>Вы успешно преодолели все испытания и нашли путь домой!</p>
                <p>Ваше мужество и разумные решения спасли вас из неизвестного сектора космоса.</p>
            </div>
        </c:when>
        <c:otherwise>
            <h1>💀 ПОРАЖЕНИЕ 💀</h1>
            <div class="result-message defeat-message">
                <p>К сожалению, капитан ${gameState.playerName}, ваше приключение закончилось...</p>
                <p>Космос - опасное место, и не все решения оказываются верными.</p>
                <p>Но настоящий исследователь никогда не сдается!</p>
            </div>
        </c:otherwise>
    </c:choose>

    <div class="score">
        Ваш результат: ${gameState.score} очков
    </div>

    <div class="stats">
        <h3>Статистика игрока</h3>
        <p>Игрок: ${player.name}</p>
        <p>Всего сыграно игр: ${player.gamesPlayed}</p>
        <p>Общее количество очков: ${player.totalScore}</p>
        <p>Средний результат:
            <c:choose>
                <c:when test="${player.gamesPlayed > 0}">
                    ${player.totalScore / player.gamesPlayed}
                </c:when>
                <c:otherwise>0</c:otherwise>
            </c:choose>
        </p>
    </div>

    <form method="post" action="${pageContext.request.contextPath}/result">
        <input type="hidden" name="action" value="restart">
        <button type="submit">🎮 Играть снова</button>
    </form>

    <form method="get" action="${pageContext.request.contextPath}/welcome">
        <button type="submit">🏠 На главную</button>
    </form>
</div>
</body>
</html>