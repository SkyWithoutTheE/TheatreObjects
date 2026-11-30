# TheatreObjects

This program allows users to manage, gather, and organize objects needed for theatrical productions.


## Why This Project?

It is difficult to collect and check off needed materials, costumes, and props for a theatrical production. Often multiple lists are created and not everything is on every list, which may cause problems during the actual shows.

## How it Works

Users can input what objects they need for a production, such as a prop or costume, as well as any requirements, and the program will put it into a list that the user can view later. The user can check items that have been gathered or made off the list. The list and objects are serialized to a text file to be imported again at a later time, allowing the user to take the list with them to different machines.


## Tech Stack 
- **Language:** Java 
- **Libraries:** Java's serialization library, IO library, and lang library.
- **External tools:** None at the moment but if development continues, possible Google App Scripts.

## Setup

If you want to run the program as quickly as possible (There is a compiled .jar file in the git repository for my non-technial friends):
```bash
git clone https://github.com/SkyWithoutTheE/TheatreObjects
java -jar TheatreObjects.jar
```

If you want to inspect the code then compile (Windows Powershell) :
```bash
https://github.com/SkyWithoutTheE/TheatreObjects/tree/Set-Class_Feature
cd TheatreObjects\src
javac *.java
```

If you want to inspect the code then compile (Linux/Mac) :
```bash
https://github.com/SkyWithoutTheE/TheatreObjects/tree/Set-Class_Feature
cd TheatreObjects/src
javac *.java
```

## Usage

Cd to the TheatreObjects directory or the src directory if you compiled yourself.
```bash
java -jar TheatreObjects.jar
```

## Roadmap

- [x] Basic interface
- [ ] Actor class
- [x] Third class of TheatreObject
- [x] Separation of objects based on shows
- [ ] GUI
- [ ] Collaboration support

## Author

Skyler Fairchild, [Github](https://github.com/SkyWithoutTheE)
