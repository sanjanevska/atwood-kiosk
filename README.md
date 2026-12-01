# Atwood Kiosk

A self-service fast-food kiosk built with **Java and JavaFX**, backed by a **MySQL** database. University group project.

**What it does:** customers browse the menu by category, customise items, upgrade to meals, apply coupons, pay by card or at the register, and get an order number and receipt. A hidden admin mode lets staff manage menu items, ingredients, sales and coupons. The interface is available in English and Swedish.

## Tech stack

Java 21 · JavaFX 23 (FXML) · MySQL 8 (Docker) · Gradle · JDBC

## Getting started

You need JDK 21 and [Docker](https://docs.docker.com/get-docker/).

```bash
# 1. Start the database (creates the tables and loads the demo data on first start)
docker compose up -d

# 2. Run the app
./gradlew :app:run        # Windows: gradlew.bat :app:run
```

The database listens on `localhost:3307`. To use other credentials, create a `.env` file with `KIOSK_DB_ROOT_PASSWORD` and `KIOSK_DB_APP_PASSWORD` for Docker, and set `KIOSK_DB_URL`, `KIOSK_DB_USER` and `KIOSK_DB_PASSWORD` in the environment that runs the app. Without them, local development defaults are used.

To reset the database to the demo data: `docker compose down -v && docker compose up -d`.

The demo admin account is defined in `sql/insert_data.sql`.

## Known limitations

- Admin passwords are stored and compared as plain text. This is fine for a demo but would need hashing in a real system.
- Source files are in one flat package and a few class names do not follow Java naming conventions.
- There is almost no automated test coverage.

## Team

University group project. Contributors: Sanja Janevska, Kaj Gülzau, Farida Atayee, Amelia Gruzlewska, Manya Mirzaei, Fatima Zehra Sirma. 

---

## Our solution

We're creating a self-service fast-food kiosk that can be adapted to various cuisines. The specific structure and functions that it has are based on our observations of other fast-food kiosks, which we then adjusted to fit our needs better.

Generally, the customer can choose individual items from the main menu or choose a specific category to be able to view the items belonging in it. Different items can be combined into predetermined meals, which cost less than buying all items individually. Both the meals and individual items can be customised to fit the customer's taste preferences best.  
After selecting all items, the customer can then move on to the checkout and choose between different payment options. Once the payment is made, they receive an order number that can be used to track the status of their order, as well as a receipt.  
The kiosk also has a second mode for administrators that can be accessed through a hidden button. Here, the admins can perform changes to the kiosk and the menu, as well as access necessary data (such as the purchase history).

The specific details of how the kiosk should work are documented in the following sketches and diagrams:

## Sketches
First sketch/ first view:  
Slideshow of current bestsellers or newly added. Option to eat in or takeaway. Option for Swedish or English language. Show all allowed payment methods (visa,mastercard,klarna,swish etc.)  
![First sketch](./images/1.jpeg)

Second sketch/ main view:  
(Look from top) Restaurant name and logo, then options to pick from (slightly bigger window for the one you’re currently in, like chicken here), items with pictures, names, prices and possible existence in cart shown. Possibility to slide down or up to see more food options. Shopping cart in the bottom, showing items, allowing for delete, edit or change amount of products added. Coupons tab if someone has a code for promo. Checkout option showing amount of money to be spent. Option to minimize the shopping cart window if more space to view items is needed, as well as option to show the cart again.:  
![Second sketch](./images/2.jpeg)

Third sketch/ product description(after clicking on it):  
Shows name, one sentence description of the product (delicious burger with fresh salad and pickled tomatoes, with swedish grillumi), ingredients and may contain (allergens). Option to edit the item or add it straight to cart. Has a back option (not shown on the sketch).  
![Third sketch](./images/3.jpeg)

Fourth sketch/edit window(after clicking edit in previous sketch):  
Shows item and its name. Option to add ingredients (after clicking on it, show the price for the amount of ingredients, for example: cheese, 1 , +5sek). Option to remove ingredients already existing in premade food items. If there’s a lot of options to pick from, add the option to “see more”. Option to go back to previous sketch or add item to cart.  
![Fourth sketch](./images/4.jpeg)

Fifth sketch, upgrade to meal (if customer picked only a single item that has option to have a meal with it):  
Have a base option (like medium fries and medium cola), be allowed to pick different meal options to add, like different drinks of different size (larger options or fancy options with additional price), same with side. Works similar to the previous sketch. The shopping cart is minimized by default, showing only the price and arrow, which allows seeing the whole shopping cart. Option to say no thanks to upgrade or back to the burger editing window.  
![Fifth sketch](./images/5.jpeg)

Sixth sketch, recommendations pop-up:  
Show random sides, usually bought together with the item picked by customer OR bestsellers/recommendations. Show minimized cart again and option to say no thanks.  
![Sixth sketch](./images/6.jpeg)

Seventh sketch, shopping cart - after clicking on check out:  
Show all options added before. Allow for going back to the main view (sketch 2) or check out. Allow for deleting, editing or changing the amount of items in the cart. Show each individual item’s price, if changed to a more pricey option, show that too (like a large drink). Show the sum of the whole set of items (like in a meal) and sum it up at the end. Show the payment options in the corner again.  
![Seventh sketch](./images/7.jpeg)

Eighth sketch, payment options:  
Show options to pay at register or to pay with card, with pictures for help  
![Eight sketch](./images/8.jpeg)

9.1 sketch, after picking “pay with card”:  
“Verify payment “ and print the message “your payment has succeeded!” (or if it didn't, go to 9.3) Show option to have receipt printed, after clicking yes, print whole order and number, after saying no print just the number. Show the order number and estimated wait time (and perhaps add text like “may the force be with you” or variation like “may the food be soon with you”). After a while (maybe 30 seconds) go back to main screen, or allow to start new order immediately.  
![9.1 Sketch](./images/9.1.jpeg)

9.2 sketch, after clicking “pay at register” AND 9.3 sketch, after the card payment has failed:  

9.2: same receipt rules. Show the order number and give instructions to go to the cashier and show the number to them (and perhaps add text like “may the force be with you” or variation like “may the food be soon with you”). After a while (maybe 30 seconds) go back to the main screen, or allow it to start a new order immediately.

9.3 show failed message. Give a chance to retry, option to pay at register (9.2) or to cancel the whole order(and go back to main screen).  
![9.2 and 9.3 Sketch](./images/9.2%20and%209.3.jpeg)  

## Class Diagrams
First designs of different class diagrams:

1. Cart  
The shopping cart that the selected items are added into  
![Cart diagram](./images/cart.PNG)  

2. EditView  
The screen where the customer can customise items or menus  
![EditView diagram](./images/editview.PNG)  

3. FoodItem  
Item that is an actual dish (e.g. a burger)  
![FoodItem diagram](./images/fooditem.PNG)  

4. Item  
Parent class for all different kinds of items  
Note: Class diagrams for subclasses have not been adapted to this class yet, will be changed later.  
![Item diagram](./images/item.PNG)  

5. Admin  
Represents the admin user account with authentication details, access rights, and customization capabilities for the kiosk interface.  
![Admin diagram](./images/admin.png.jpg)  

6. AdminView  
Manages all admin-related operations in the kiosk, such as combo management, promotions, seasonal items, payments, orders, diagnostics, and maintenance settings.  
![AdminView diagram](./images/adminView.png)  

![Class diagram ](./images/umldiagram.png)
