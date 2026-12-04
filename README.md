# Locos Tacos

<!-- HOW TO USE THIS TEMPLATE
     Save it as README.md at the root of your project, next to pom.xml. Replace every comment like this one
     with your own text; comments do not show on GitHub, so what you leave untouched shows as an empty heading.
     Two sections are optional and say so: Class Diagram, and Data and configuration. When your project does not
     need one, delete the whole section, heading included. Every other section stays. -->

<!-- One sentence under the title: what the app is, for whom.
     Example: A console app that keeps a store's inventory in a csv file and lets a clerk search it. -->

## Description of the Project
This is My Taco store called Locos Tacos and here you are able to order a meal to your liking with a variety of options to choose from the menu screen
<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->
 


## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example: 
     - Shows every product in the store
     - Searches products by name (bonus) -->

-  A user-friendly interface 
-  Ability to make various orders
- All choices made in order screen have a variety options

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- A user wants to create a diagram for a project so that the assignment can be started

- A user wants to create a store in a coding program so that a final prestation can be shown

- A user wants to have their order for a item tracked so that a proper final result can be printed

- A user wants to have a store running so that customers can make orders

- 

-  

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ take the code copied from the git and put it in your IntelliJ app
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Run the program and go through each choice of the store
5. Check results in the Receipts file created



<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->



## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

![Main menu](C:\Users\bluep\OneDrive\Year Up\Pluralsight\capstones\Locos-Tacos\images\Screenshot 2026-12-04 035346.png)![Screenshot 2026-12-04 035346.png](images/Screenshot%202026-12-04%20035346.png)

![One feature in action](C:\Users\bluep\OneDrive\Year Up\Pluralsight\capstones\Locos-Tacos\images\Screenshot 2026-12-04 040501.png)![Screenshot 2026-12-04 040501.png](images/Screenshot%202026-12-04%20040501.png)
![The Result Of Action](C:\Users\bluep\OneDrive\Year Up\Pluralsight\capstones\Locos-Tacos\images\Screenshot 2026-12-04 040501.png)!![Screenshot 2026-12-04 040608.png](images/Screenshot%202026-12-04%20040608.png)
<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->





## A piece of code I am proud of 
<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->  

```java 
  FileWriter writer =
                    new FileWriter(fileName);

            LocalDateTime now = LocalDateTime.now();

            writer.write("=== LOCOS TACOS RECEIPT ===\n");
            writer.write("Date: " + now + "\n\n");

            writer.write("TACOS\n");

            for (Taco taco : tacos) {
                writer.write(taco.toString() + "\n");
            }

            writer.write("\nDRINKS\n");

            for (Drink drink : drinks) {
                writer.write(drink.toString() + "\n");
            }

            writer.write("\nCHIPS & SALSA\n");

            for (ChipsAndSalsa item : chips) {
                writer.write(item.toString() + "\n");
            }
            
            writer.write("\n------------------------\n");
            writer.write("TOTAL: $" + getTotal() + "\n");

            writer.close();
        
        
```
  I am proud of this code because this one code allows the order method to remember both seprate writer methods and track both orders in just one method script.
## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

-  Fixes are to have more creativity in the design of the project 
-   Add a bonus food or drink item 

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
-  https://raymaroun.github.io/yearup-java-fall2026/week-08/index.html#requirements-checklist

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Jarin Villanueva**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you for taking time viewing my presentation and check out my Taco Store
