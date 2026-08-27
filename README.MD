gradle init --type basic

./gradlew clean build

./gradlew run -Pargs="Fiodor"


jdb -sourcepath src/main/kotlin:src/main/java -classpath build/classes/kotlin/main:build/classes/java/main:/home/forvater/Desktop/java_env/kotlin/lib/kotlin-stdlib.jar com.example.MainKt

stop in com.example.MainKt.main

-------------------------------------


Better way

./gradlew clean build

./gradlew installDist

cd build/install/mixed-gradle/

jdb -sourcepath ../../../src/main/kotlin:../../../src/main/java -classpath "lib/*" com.example.MainKt


stop in com.example.MainKt.main

stop at com.example.Greeter:8
