cd src
dir /s /B *.java > sources.txt
"C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe" -d ..\out @sources.txt
cd ..
"C:\Program Files\Java\jdk1.8.0_202\bin\java.exe" -cp out TestPuzzles
