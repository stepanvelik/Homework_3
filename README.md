Валеев Степан Денисович Б9123-09.03.03цтэ
API - REST Countries API
API предоставляет информацию о странах мира:
название страны
код страны
флаг
регион
столицу
население
API не требует ключа
Чеклист:
Обязательное:
Navigation 2 экрана
List / Search экран	
Detail/{id} экран	
Compose + Material3	
Navigation Compose	
ViewModel	
UiState (Loading / Error / Empty / Success)	
Coroutines + Retrofit	
Repository между ViewModel и API	
Запуск запросов в viewModelScope	
Избранное (локально, без БД)	
Избранное переживает поворот экрана
Бонусы:
1) Экран Favourites как отдельный route
2) Логирование запросов (OkHttp logging)
3) “Pull to refresh” / кнопка Refresh
