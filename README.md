# Cinco De Taco





##  Application that allow consumers to order signature tacos or create there drink with the choice of bevarage, chips, and more to go with it.




## Features

- Create custom tacos with different sizes and shell options.
- Select meats, cheeses, regular toppings, and sauces.
- Add extra meat and cheese for an additional cost.
- Choose from three premade signature tacos.
- Customize existing tacos by removing toppings.
- Order drinks and chips with salsa.
- Review, confirm, or cancel an order.
- Validate customer input to prevent invalid selections.


## User Stories

- As a customer, I want to customize my taco so that I can choose my preferred ingredients.
- As a customer, I want to select a taco size and shell so that I can order the type of taco I prefer.
- As a customer, I want to select premade tacos so that I can order without building a taco from scratch.
- As a customer, I want to add drinks and sides so that I can complete my meal.
- As a customer, I want to view my order total so that I know how much I am spending.

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>


### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/Main.java`.
5. Right-click inside the file and choose **Run 'Main.main()'**.

### Data and configuration



- receipts folder belongs in the project root, next to pom.xml. Will be read by program at Start.
## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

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

![Main menu](images/menu.png)

![One feature in action](images/receipt.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
public void customizeTaco(Taco taco) {
    while (true) {
        //taking Whatever topping was selelected in editOrder
        System.out.println("|----------------------------|");
        System.out.println("Editing: " + taco.getName());
        System.out.println("|----------------------------|");

        List<Topping> toppings = taco.getToppings();

        if (toppings.isEmpty()) {
            System.out.println("This taco has no toppings.");
            return;
        }

        //prints out all topping for selected taco
        for (int i = 0; i < toppings.size(); i++) {
            System.out.println((i + 1) + ") "
                    + toppings.get(i).getName());
        }

        System.out.println("0) Finish editing");
        System.out.println("Select a topping to remove:");

        try {
            int choice = scanner.nextInt();

            if (choice == 0) {
                return;
            }

            //Goes threw list of that tacos toppings
            if (choice >= 1 && choice <= toppings.size()) {
                Topping selectedTopping = toppings.get(choice - 1);

                //Removes toopings based on input
                taco.removeTopping(selectedTopping);

                System.out.println(selectedTopping.getName()
                        + " has been removed.");

                System.out.println("Updated price: $" + taco.getPrice());

            } else {
                System.out.println("Invalid option.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}
public void editOrder() {
    List<Taco> tacos = new ArrayList<>();

    //Checks threw all currently order items but only grabs tacos
    for (MenuItem item : order.getOrderedItems()) {
        if (item instanceof Taco taco) {
            tacos.add(taco);
        }
    }

    if (tacos.isEmpty()) {
        System.out.println("No tacos to edit.");
        return;
    }

    while (true) {
        System.out.println("Which taco would you like to edit?");

        //prints all currently order tacos
        for (int i = 0; i < tacos.size(); i++) {
            System.out.println((i + 1) + ") " + tacos.get(i));
        }

        System.out.println("0) Return to order");

        try {
            int choice = scanner.nextInt();
            System.out.println();

            if (choice == 0) {
                return;
            }

            //If taco has 1 or more toppings and option of remove topping is an option (not greater than taco size)
            if (choice >= 1 && choice <= tacos.size()) {
                Taco selectedTaco = tacos.get(choice - 1);
                customizeTaco(selectedTaco);
            } else {
                System.out.println("Invalid option.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}

```
- I choose this because in this whole project this was for sure the hardest thing to get right.
## Future Work



- I would like to add animation
- Improve the visual design of the console interface.
- Allow Receipt to combine multiple of the same item with jus ta number next to it.
- Add Transaction summary

## Resources



- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- https://gsapify.com/gsap-animations/
- https://codefronts.com/components/

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Isaiah Covington**