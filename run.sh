#!/bin/bash

#simple script to compile all the classes and run them,

#start the database and then source the file, for jdbc to have an already working database
#however twin, if it resets everytime, how does it save stuff, just add a persistence flag

canNameVariablesHoweverIWant="/tmp/dbmade"

if [ ! -f "$canNameVariablesHoweverIWant" ]; then
  sql="src/main/sql/uzima_schema.sql"
  db="uzima.db"
  sqlite3 "$db" <"$sql"
  touch "$canNameVariablesHoweverIWant"

fi
#if you have jdtls like i do; due to the autobuild you can just, you can replace project name with your own

#always good to make a .log file twin
logFile=".logs"

if [ ! -f "$logFile" ]; then
  touch "$logFile"
  echo -e "${logFile}\nbin\nout/" >.gitignore
fi

binFileIsHeree="bin"

if [ -d "$binFileIsHeree" ]; then

  java -cp bin:lib/sqlite.jar com.uzima.app.Main >>"$logFile" 2>&1

  echo "Running From jdtls symlink : done"
  exit 0
else
  project=$(basename "$PWD")
  echo $project
  bin=$(find "$HOME"/.local/share/java/workspace/${project} -type d -path "*/bin")
  echo "$bin"

  ln -s "$bin" bin
  if [ $? -ne 0 ]; then

    echo "no jdtls found"

  else
    echo "Symlink has been made"
    java -cp bin:lib/sqlite.jar com.uzima.app.Main >>"$logFile" 2>&1
    echo "running from jdtls symlink : done"
    exit 0
  fi

fi

javac -d out/ -sourcepath src/main/java $(find src/main/java/com -name "*.java") >>"$logFile"

#problem as usual, the image folder isnt added to the compiled classes, and lazy I am, i did not add logic against null values
#said null values are from the Classname.class.getResource which returns a url of resources

#copy images
cp -r src/main/java/com/uzima/ui/images/ out/com/uzima/ui/

#run it
java -cp out:lib/sqlite.jar com.uzima.app.Main >>"$logFile" 2>&1

echo "running from compiled out/ directory done"
