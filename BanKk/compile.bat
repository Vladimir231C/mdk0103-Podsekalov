@echo off
setlocal

if not exist bin (
  mkdir bin
)

javac -d bin -sourcepath src/main/java src/main/java/com/music/*.java

endlocal


