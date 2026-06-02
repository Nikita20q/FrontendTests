#language: ru
Функция: Text Input - Тестирование ввода текста

  Сценарий: Изменение текста кнопки через ввод
    Дано загружаем страницу "TextInput"
    Когда вводим текст "NewButton" в поле "TextField"
    И кликаем на кнопку "pressButton"
    Тогда текст кнопки "pressButton" равен "NewButton"
