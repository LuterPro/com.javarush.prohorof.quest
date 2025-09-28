<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Космическое приключение</title>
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
            border: 1px solid #00ffff;
        }
        h1 { color: #00ffff; text-align: center; }
        .player-info {
            background: #001a33;
            padding: 15px;
            border-radius: 5px;
            margin: 10px 0;
            border: 1px solid #0066cc;
        }
        .scene {
            background: #00264d;
            padding: 20px;
            border-radius: 5px;
            margin: 20px 0;
            border-left: 4px solid #00ffff;
        }
        .choices {
            margin: 30px 0;
            text-align: center;
        }
        .choice-btn {
            display: block;
            width: 100%;
            padding: 15px;
            margin: 10px 0;
            background: #0066cc;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 16px;
            transition: background 0.3s;
        }
        .choice-btn:hover {
            background: #00aaff;
            box-shadow: 0 0 10px #00aaff;
        }
        .score {
            float: right;
            background: #00cc00;
            padding: 5px 10px;
            border-radius: 3px;
            color: #000;
            font-weight: bold;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>🚀 КОСМИЧЕСКОЕ ПРИКЛЮЧЕНИЕ</h1>

    <div class="player-info">
        Капитан: <strong>${gameState.playerName}</strong>
        <span class="score">Очки: ${gameState.score}</span>
    </div>

    <c:choose>
        <c:when test="${gameState.currentStep == 'start'}">
            <div class="scene">
                <h2>ПРОБУЖДЕНИЕ</h2>
                <p>Вы приходите в себя в кресле пилота. Системы корабля работают в аварийном режиме.
                    За окном - незнакомая звездная система. Сканеры обнаруживают странный сигнал
                    неподалеку от вашего местоположения.</p>
                <p>Что будете делать?</p>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/game" class="choices">
                <input type="hidden" name="action" value="choice">
                <button type="submit" name="choice" value="investigate" class="choice-btn">
                    🔍 Исследовать источник сигнала
                </button>
                <button type="submit" name="choice" value="ignore" class="choice-btn">
                    ⚙️ Игнорировать сигнал и заняться ремонтом корабля
                </button>
            </form>
        </c:when>

        <c:when test="${gameState.currentStep == 'crash'}">
            <div class="scene">
                <h2>ОБЛОМКИ КОРАБЛЯ</h2>
                <p>Вы приближаетесь к источнику сигнала и обнаруживаете обломки неизвестного космического корабля.
                    Он сильно поврежден, но сканеры показывают признаки жизни и работающие технологии на борту.</p>
                <p>Как поступите?</p>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/game" class="choices">
                <input type="hidden" name="action" value="choice">
                <button type="submit" name="choice" value="repair" class="choice-btn">
                    🔧 Попытаться починить свой корабль с помощью найденных технологий
                </button>
                <button type="submit" name="choice" value="search" class="choice-btn">
                    🪐 Отправиться на исследование ближайшей планеты
                </button>
            </form>
        </c:when>

        <c:when test="${gameState.currentStep == 'alien'}">
            <div class="scene">
                <h2>ВСТРЕЧА</h2>
                <p>Во время ремонта вы обнаруживаете, что на обломках есть выживший - представитель
                    неизвестной инопланетной расы. Он выглядит мирно, но вы не знаете его намерений.</p>
                <p>Ваши действия?</p>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/game" class="choices">
                <input type="hidden" name="action" value="choice">
                <button type="submit" name="choice" value="communicate" class="choice-btn">
                    🖖 Попытаться установить контакт
                </button>
                <button type="submit" name="choice" value="attack" class="choice-btn">
                    💥 Атаковать первым для безопасности
                </button>
            </form>
        </c:when>

        <c:when test="${gameState.currentStep == 'planet'}">
            <div class="scene">
                <h2>НЕИЗВЕСТНАЯ ПЛАНЕТА</h2>
                <p>Вы приземляетесь на странной планете с фиолетовыми лесами и двумя солнцами.
                    Атмосфера пригодна для дыхания. Сканеры показывают редкие минералы и следы древней цивилизации.</p>
                <p>Что предпримете?</p>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/game" class="choices">
                <input type="hidden" name="action" value="choice">
                <button type="submit" name="choice" value="explore" class="choice-btn">
                    🗺️ Исследовать руины древней цивилизации
                </button>
                <button type="submit" name="choice" value="mine" class="choice-btn">
                    ⛏️ Добывать редкие минералы
                </button>
            </form>
        </c:when>

        <c:when test="${gameState.currentStep == 'escape'}">
            <div class="scene">
                <h2>ДРЕВНИЕ ТЕХНОЛОГИИ</h2>
                <p>В руинах вы находите древний космопорт с полуразрушенными кораблями и работающими
                    чертежами варп-двигателей. У вас есть шанс построить устройство для возвращения домой.</p>
                <p>Ваш план?</p>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/game" class="choices">
                <input type="hidden" name="action" value="choice">
                <button type="submit" name="choice" value="build" class="choice-btn">
                    🛠️ Построить варп-устройство по древним чертежам
                </button>
                <button type="submit" name="choice" value="wait" class="choice-btn">
                    ⏳ Ждать помощи от Центра управления
                </button>
            </form>
        </c:when>

        <c:when test="${gameState.currentStep == 'blackHole'}">
            <div class="scene">
                <h2>КОСМИЧЕСКАЯ АНОМАЛИЯ</h2>
                <p>Во время добычи минералов вы случайно активируете древний портал, который
                    оказывается черной дырой! Корабль затягивает в гравитационную воронку.</p>
                <p>Спасайтесь!</p>
            </div>
            <form method="post" action="${pageContext.request.contextPath}/game" class="choices">
                <input type="hidden" name="action" value="choice">
                <button type="submit" name="choice" value="calculate" class="choice-btn">
                    🧮 Рассчитать траекторию выхода с помощью бортового компьютера
                </button>
                <button type="submit" name="choice" value="panic" class="choice-btn">
                    🆘 Паниковать и пытаться вырваться на максимальной скорости
                </button>
            </form>
        </c:when>
    </c:choose>
</div>
</body>
</html>