## Идеальная декомпозиция

## Корабль — представлять корабль на игровом поле 

Поля:

- размер
- количество попаданий

Методы:

- isDestroyed
- 


## Игровое поле

- Map<Coordinates, Ship> ships
- Map<Coordinates, ShotResult> shots

- ShotResult hit(Coordinates c)


## ShotResult
- промах
- ранен
- потоплен

---

## Упрощённый вариант

### Unit

Тип:

- целый
- подбитый
- промах


### Игровое поле

- ширина
- высота
- Map<Coordinates, Unit> units


### Игрок

- имя
- игровое поле


### Game — процессор

### Renderer

### Фабрика досок

### Shooter — делает выстрел


























