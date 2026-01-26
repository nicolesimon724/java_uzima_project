# Uzima Borehole Billing System 

A project from 2024 KCSE that utilizes java swing, jdbc with MVC seperation
the system connects to a chosen DBMS and stores client and enterprose details within and can also retrieve and manipulate said data 

## requirements 

* java8+ -lambda support
* MySQL or MariaDB server
*  neovim /vs code/ or a java IDE 
* Appropriate JDBC server 

## how to run 

### lazy as I am?

the program can be clonned from github, with it comes a script if youre on linux, just run 

```
```

``` 

  git clone https://github.com/KellyO-O/uzima_project.git
   chmod +x run.sh 
  ./run.sh 
```
```
```
```
```


### for hardworking ones 

First boot the MySQL server or MariaDB or the Appropriate DBMS;
once booted, run the src/sql/uzima_schema.db to setup a database and tables used 
make sure to resolve the full working path while using source, either go to the directory its located and start the database server there or provide a full working path from either ~windows~ C:// or linux /home/ 
use:


`SOURCE uzima_schema.db`

this runs the .db file, the which sets up the database for the application, eg already functioning databases/tables 

:rocket: additionally you can run it through  ***recommended*** 

`mysql -u root -p < src/sql/uzima_schema.db` 

the project was made on antix linux and uses the command line as the primary launch operation, however it can be run through VS Code.

#### Command Line

using the basic javac command however a -cp (class path flag) is added to denote the jdbc .jar location required to connect to the database
an addition -d flag is used to show the output directory for the .class bytecode
 
we use bash code to compile every .java file in the project, it uses linux built in find command 
  find path/ -name (flag) regex 
 ie: javac  -d output_directory_path/ $(find com/ -name "*.java")

to run the program: 
  java -cp output_directory_path:jdbcpath com.project.App.MainClass 

#### Vs Code 
open the folder and add the jdbc.jar to the settings.json to make it within the runtime compile classpath
and youre done 

#### Other IDEs 
locate the setting to change the configuration runtimes and add the .jar file to refrencedLibraries, or locate the setting to add it to the class path 

__________________________________________________________________________________________________________________________________________ 


>> NOTE on different OSes resolve the directory operator / in linux and \\ on windows


@author:kelly_
