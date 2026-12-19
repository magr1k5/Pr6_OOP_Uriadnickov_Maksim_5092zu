# Pr6_OOP_Uriadnickov_Maksim_5092zu

Практическая работа 6 по Java, вариант 3.

Транспорт: создание объектов через фабрики и единый реестр транспортных средств.

## Запуск

Нужен JDK 17 или новее. В IntelliJ IDEA отметьте `src` как Sources Root и запустите `Main`.

Из PowerShell в папке проекта

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src -Recurse -Filter *.java
javac -encoding UTF-8 --release 17 -d out $files.FullName
java -cp out Main
```
