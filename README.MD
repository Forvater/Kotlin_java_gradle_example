gradle init --type basic

./gradlew clean build

./gradlew run -Pargs="Fiodor"


jdb -sourcepath src/main/kotlin:src/main:java -classpath build/classes/kotlin/main:build/classes/java/main:/home/forvater/Desktop/java_env/kotlin/lib/kotlin-stdlib.jar com.example.MainKt

stop in com.example.MainKt.main


