# Data Router Service

REST-сервис на Spring Boot, который принимает POST-запросы и распределяет данные между несколькими базами данных PostgreSQL по алгоритму модуля.

---

## Быстрый старт

### Подготовка баз данных

```sql
-- Создаём 3 базы данных
CREATE DATABASE data_db1;
CREATE DATABASE data_db2;
CREATE DATABASE data_db3;

-- Создаём таблицу в каждой БД
CREATE TABLE data_records (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    type INTEGER NOT NULL,
    random_text VARCHAR(1000) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### Запуск приложения

```bash
# Клонируй репозиторий
git clone https://github.com/Yacutt/data-router-service.git
cd data-router-service

# Собери и запусти
./mvnw clean spring-boot:run
```

### Алгоритм маршрутизации
Используется алгоритм по модулю:
```
database_index = type % number_of_databases
```

### API
#### POST /api/data
Сохраняет запись в одну из баз данных согласно алгоритму маршрутизации.
#### Request:
```json
{
  "type": 1,
  "randomText": "example"
}
```
