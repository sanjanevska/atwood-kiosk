USE kiosk;


-- Allergen Data
INSERT INTO Allergen (name, swedish_name) VALUES
('Gluten', 'Gluten'),
('Lactose', 'Laktos'),
('Peanuts', 'Jordnötter'),
('Shellfish', 'Skaldjur'),
('Eggs', 'Ägg'),
('OAS', 'OAS');

-- Category Data
INSERT INTO Category (name, swedish_name, image, sort_order) VALUES
('Meat', 'Kött', '/images/3.png', 1),
('Vegetarian', 'Vegetarisk', '/images/7.png', 2),
('Vegan', 'Vegan', '/images/14.png', 3),
('Meal', 'Måltider', '/images/meal1.png', 4),
('Sides', 'Tillbehör', '/images/24.png', 5),
('Drinks', 'Dryck', '/images/23.png', 6),
('Desserts', 'Dessert', '/images/28.png', 7),
('Sale','Försäljning', '/images/sale.png', 8);



-- FoodItem Data
INSERT INTO FoodItem (name, swedish_name, price, amount, image, description, swedish_description, portion_size, is_main_item, is_editable) VALUES
('Margherita Pizza', 'Margherita Pizza', 89.99, 1, '/images/8.png', 'Classic cheese pizza', 'Klassisk pizza med ost', 'Medium', true, true),
('Pepperoni Pizza', 'Pepperoni Pizza', 95.99, 1, '/images/1.png', 'Spicy pepperoni with mozzarella', 'Kryddig pepperonipizza med mozzarella', 'Large', true, true),
('Meat Lovers Pizza', 'Extra Kött Pizza', 129.99, 1, '/images/3.png', 'A perfect choice for protein and meat maniacs!', 'Ett perfekt val för protein- och köttfantaster!', 'Large', true, true),
('Spicy Pepperoni Pizza', 'Kryddstark Pepperoni Pizza', 95.99, 1, '/images/2.png', 'Spicy pepperoni with mozzarella', 'Extra kryddig pepperonipizza med mozzarella', 'Large', true, true),
('Jalapeño Pepperoni Pizza', 'Jalapeño Pepperoni Pizza', 98.99, 1, '/images/4.png', 'Pepperoni and jalapeños with cheese', 'Pepperoni och jalapeños med ost', 'Large', true, true),
('Prosciutto Pizza', 'Prosciutto Pizza', 99.99, 1, '/images/5.png', 'Thinly sliced Italian cured ham pizza', 'Pizza med tunnskivad italiensk skinka', 'Large', true, true),
('Bacon Pizza', 'Bacon Pizza', 95.49, 1, '/images/6.png', 'Smoky bacon with mozzarella', 'Rökt bacon med mozzarella', 'Large', true, true),
('Kebab Pizza with Fries', 'Kebab Pizza med Pommes', 99.99, 1, '/images/17.png', 'Spiced kebab meat with crispy fries', 'Kryddat kebabkött med krispiga pommes frites', 'Large', true, true),
('Pesto Pizza', 'Pesto Pizza', 92.99, 1, '/images/11.png', 'Basil pesto, cheese & cherry tomatoes', 'Basilikapesto, ost & körsbärstomater', 'Medium', true, true),
('Quattro Formaggi Pizza', 'Quattro Formaggi Pizza', 94.99, 1, '/images/38.png', 'Mozzarella, cheddar, blue cheese & parmesan', 'Mozzarella, cheddar, blåmögelost & parmesan', 'Large', true, true),
('Pesto Verde Pizza', 'Pesto Verde Pizza', 92.99, 1, '/images/37.png', 'Basil pesto, cheese & cherry tomatoes', 'Basilikapesto, ost & körsbärstomater', 'Medium', true, true),
('Verdure Classic Pizza', 'Verdure Classic Pizza', 89.99, 1, '/images/13.png', 'Classic veggie mix with mozzarella', 'Klassisk grönsaksblandning med mozzarella', 'Large', true, true),
('Mediterranea Pizza', 'Mediterranea Pizza', 93.99, 1, '/images/35.png', 'Tomatoes, olives, bell peppers & onions', 'Tomater, oliver, paprika & lök', 'Large', true, true),
('Griglia Mista Pizza', 'Griglia Mista Pizza', 90.99, 1, '/images/34.png', 'Grilled veggies with cheese', 'Grillade grönsaker med ost', 'Large', true, true),
('Bosco Bianco Pizza', 'Bosco Bianco Pizza', 91.99, 1, '/images/36.png', 'Cheese, mushrooms, and spinach', 'Ost, svamp och spenat', 'Medium', true, true),
('Zucchini Fresca Pizza', 'Zucchini Fresca Pizza', 89.49, 1, '/images/33.png', 'Corn, zucchini, and tomato sauce', 'Majs, zucchini och tomatsås', 'Medium', true, true),
('Vegan Delight Pizza', 'Vegansk Delikatess Pizza', 93.49, 1, '/images/14.png', 'Plant-based pizza with vegan cheese', 'Växtbaserad pizza med vegansk ost', 'Large', true, true),
('Garden Vegan Pizza', 'Vegansk Trädgårdspizza', 91.99, 1, '/images/39.png', 'Plant-based pizza with fresh vegetables', 'Växtbaserad pizza med färska grönsaker', 'Large', true, true),
('Vegan Margherita Pizza', 'Vegansk Margherita Pizza', 89.99, 1, '/images/9.png', 'Vegan cheese, tomato & basil', 'Vegansk ost, tomater & basilika', 'Medium', true, true),
('Plant Protein Supreme Pizza', 'Växtprotein Supreme Pizza', 97.99, 1, '/images/41.png', 'Packed full with plant-based protein', 'Fullproppad med växtbaserat protein', 'Large', true, true),
('Spicy Vegan Inferno Pizza', 'Kryddstark Vegansk Inferno Pizza', 96.99, 1, '/images/42.png', 'Spicy vegan sausage with veggies', 'Kryddstark vegansk korv med grönsaker', 'Large', true, true),
('Cheesy Fries', 'Pommes med Ost', 45.49, 1, '/images/48.png', 'Fries with melted cheese', 'Pommes frites med smält ost', 'Small', false, false),
('Fries', 'Pommes Frites', 22.49, 1, '/images/24.png', 'Crispy seasoned potato fries', 'Krispiga kryddade pommes frites', 'Small', false, false),
('Loaded Fries', 'Loaded Fries', 31.99, 1, '/images/27.png', 'Fries topped with cheese, sauce & toppings', 'Pommes frites toppade med ost, sås och en mängd olika pålägg', 'Medium', false, false),
('Chili Cheese Fries', 'Pommes med Chiliost', 27.49, 1, '/images/26.png', 'Fries with melted cheese and chili', 'Pommes frites med smält ost och chili', 'Small', false, false),
('Onion rings', 'Lökringar', 25.99, 1, '/images/25.png', 'Crispy battered onion rings', 'Krispigt panerade lökringar', 'Small', false, false),
('Nuggets', 'Nuggets', 29.99, 1, '/images/32.png', 'Golden chicken nuggets', 'Gyllene kycklingnuggets', 'Small', false, false),
('Fried Mushrooms', 'Stekt Svamp', 26.99, 1, '/images/40.png', 'Crispy fried mushroom bites', 'Krispigt friterade svampbitar', 'Small', false, false),
('Milkshake', 'Milkshake', 24.99, 1, '/images/30.png', 'Thick and creamy milkshake', 'Tjock och krämig milkshake', '400ml', false, false),
('Icecream', 'Glass', 19.99, 1, '/images/28.png', 'Creamy vanilla ice cream scoop', 'Krämig vaniljglass', '100ml', false, false),
('Chocolate Muffin', 'Chokladmuffin', 22.99, 1, '/images/46.png', 'Rich and moist chocolate muffin', 'Fyllig och saftig chokladmuffin', '1 pc', false, false),
('Vanilla Muffin', 'Vaniljmuffin', 21.99, 1, '/images/45.png', 'Soft vanilla muffin with a golden top', 'Mjuk vaniljmuffin med gyllene topp', '1 pc', false, false),
('Cookie', 'Cookie', 17.49, 1, '/images/43.png', 'Chewy chocolate chip cookie', 'Tuggig cookie med chokladchips', '1 pc', false, false),
('Coca-Cola', 'Coca-Cola', 15.99, 1, '/images/18.png', 'Chilled soft drink', 'Kyld läsk', '500ml', false, false),
('Sprite', 'Sprite', 15.99, 1, '/images/19.png', 'Lemon-lime soda', 'Citron-lime läsk', '500ml', false, false),
('Fanta', 'Fanta', 15.99, 1, '/images/20.png', 'Fruity orange soft drink', 'Fruktig apelsinläsk', '500ml', false, false),
('7UP', '7UP', 15.99, 1, '/images/21.png', 'Crisp lemon-lime soda', 'Krispig citron-lime läsk', '500ml', false, false),
('Pepsi', 'Pepsi', 15.99, 1, '/images/44.png', 'Classic cola flavor soft drink', 'Läsk med klassisk colasmak', '500ml', false, false),
('Lemonade', 'Lemonad', 15.99, 1, '/images/47.png', 'Refreshing citrus soda', 'Uppfriskande citrusläsk', '500ml', false, false),
('Iced Tea', 'Iste', 15.99, 1, '/images/23.png', 'Cool and refreshing iced tea', 'Kallt och uppfriskande iste', '500ml', false, false),
('Water', 'Vatten', 9.99, 1, '/images/22.png', 'Refreshing bottled water', 'Uppfriskande vatten på flaska', '500ml', false, false),
('Meal1', 'Måltid1', 130.99, 1, '/images/meal1.png', 'Pepperoni Pizza with Fries and Drink', 'Pepperoni Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal2', 'Måltid2', 130.99, 1, '/images/meal2.png', 'Spicy Pepperoni Pizza with Fries and Drink', 'Kryddstark Pepperoni Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal3', 'Måltid3', 130.99, 1, '/images/meal3.png', 'Meat lover Pizza with Fries and Drink', 'Extra Kött Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal4', 'Måltid4', 130.99, 1, '/images/meal4.png', 'Jalapeño Pepperoni Pizza with Fries and Drink', 'Jalapeño Pepperoni Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal5', 'Måltid5', 130.99, 1, '/images/meal5.png', 'Prosciutto Pizza with Fries and Drink', 'Prosciutto Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal6', 'Måltid6', 130.99, 1, '/images/meal6.png', 'Bacon Pizza with Fries and Drink', 'Bacon Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal7', 'Måltid7', 130.99, 1, '/images/meal7.png', 'Quattro Formaggi Pizza with Fries and Drink', 'Quattro Formaggi Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal8', 'Måltid8', 130.99, 1, '/images/meal8.png', 'Margherita Pizza with Fries and Drink', 'Margherita Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal9', 'Måltid9', 130.99, 1, '/images/meal9.png', 'Vegan Margherita Pizza with Fries and Drink', 'Vegansk Margherita Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal10', 'Måltid10', 130.99, 1, '/images/meal10.png', 'Pepperoni Pizza with Fries and Drink', 'Pepperoni Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal11', 'Måltid11', 130.99, 1, '/images/meal11.png', 'Pesto Pizza with Fries and Drink', 'Pesto Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal12', 'Måltid12', 130.99, 1, '/images/meal12.png', 'Mushroom and Pepperoni Pizza with Fries and Drink', 'Svamp och Pepperoni Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal13', 'Måltid13', 130.99, 1, '/images/meal13.png', 'Verdure Classic Pizza with Fries and Drink', 'Verdure Classic Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal14', 'Måltid14', 130.99, 1, '/images/meal14.png', 'Vegan Delight Pizza with Fries and Drink', 'Vegansk Delikatess Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal15', 'Måltid15', 130.99, 1, '/images/meal15.png', 'Garden Vegan Pizza with Fries and Drink', 'Vegansk Trädgårdspizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal16', 'Måltid16', 130.99, 1, '/images/meal16.png', 'Plant base Pizza with Fries and Drink', 'Växtbaserad Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Meal17', 'Måltid17', 130.99, 1, '/images/meal17.png', 'Kebab Pizza with Fries and Drink', 'Kebab Pizza med Pommes och Dryck', 'Medium', TRUE, TRUE),
('Tiramisu', 'Tiramisu', 38.99, 1, '/images/70.png', 'Classic Italian dessert with coffee and mascarpone', 'Klassisk italiensk dessert med kaffe och mascarpone', 'Medium', FALSE, FALSE),
('Brownie', 'Brownie', 28.49, 1, '/images/63.png', 'Fudgy chocolate brownie with a soft center', 'Fudgy chokladbrownie med mjuk kärna', '1 pc', FALSE, FALSE),
('Apple Pie', 'Äppelpaj', 32.99, 1, '/images/58.png', 'Warm apple pie with cinnamon and flaky crust', 'Varm äppelpaj med kanel och flagnande skorpa', 'Medium', FALSE, FALSE),
('Lemon Tart', 'Citrontarte', 30.99, 1, '/images/60.png', 'Tangy lemon tart with buttery crust', 'Syrlig citrontarte med smörig skorpa', 'Medium', FALSE, FALSE),
('Panna Cotta', 'Panna Cotta', 34.49, 1, '/images/61.png', 'Creamy Italian dessert topped with berries', 'Krämig italiensk dessert toppad med bär', 'Medium', FALSE, FALSE),
('Cheesecake', 'Ostkaka',  36.99,1,'/images/59.png', 'Creamy cheesecake with crunchy crust', 'Krämig ostkaka med knaprig skorpa', 'Medium', FALSE, FALSE),
('Vegan Truffle Pizza', 'Vegansk Tryffelpizza', 98.49, 1, '/images/49.png', 'Vegan cheese, mushrooms, and a hint of truffle oil', 'Vegansk ost, svamp och en gnutta tryffelolja', 'Large', TRUE, TRUE),
('Vegan Mediterranean Pizza', 'Vegansk Medelhavspizza', 93.99, 1, '/images/71.png', 'Olives, sun-dried tomatoes, red onions, and vegan feta', 'Oliver, soltorkade tomater, rödlök och vegansk fetaost', 'Large', TRUE, TRUE),
('Vegan Thai Curry Pizza', 'Vegansk Thai Curry Pizza', 96.49, 1, '/images/72.png', 'Spicy Thai curry base with tofu and veggies', 'Kryddstark thaicurrybas med tofu och grönsaker', 'Large', TRUE, TRUE),
('Vegan Garlic Lovers Pizza', 'Vegansk Extra Vitlök Pizza', 92.99, 1, '/images/50.png', 'Roasted garlic, vegan parmesan, and caramelized onions', 'Rostad vitlök, vegansk parmesan och karamelliserad lök', 'Medium', TRUE, TRUE),
('Vegan Hawaiian Pizza', 'Vegansk Pizza Hawaii', 92.99, 1, '/images/51.png', 'Vegan ham, pineapple, and dairy-free cheese on tomato base', 'Vegansk skinka, ananas och mjölkfri ost på tomatbas', 'Large', TRUE, TRUE),
('Mango Juice', 'Mangosaft', 16.99, 1, '/images/52.png', 'Sweet and refreshing mango juice', 'Söt och uppfriskande', '500ml', FALSE, FALSE),
('Apple Juice', 'Äppeljuice', 16.99, 1, '/images/53.png', 'Chilled natural apple juice', 'Kyld naturlig äppeljuice', '500ml', FALSE, FALSE),
('Orange Juice', 'Apelsinjuice', 16.99, 1, '/images/54.png', 'Freshly squeezed orange juice', 'Färskpressad apelsinjuice', '500ml', FALSE, FALSE),
('Sparkling Water', 'Kolsyrat Vatten', 12.99, 1, '/images/55.png', 'Carbonated mineral water', 'Kolsyrat mineralvatten', '500ml', FALSE, FALSE),
('Energy Drink', 'Energidryck', 19.99, 1, '/images/56.png', 'High-caffeine energy booster', 'Energibooster med hög koffeinhalt', '500ml', FALSE, FALSE),
('Cold Brew Coffee', 'Kallbryggt Kaffe', 21.99, 1, '/images/57.png', 'Smooth and bold cold brewed coffee', 'Smidigt och starkt kallbryggt kaffe', '400ml', FALSE, FALSE);



-- Ingredient Data
INSERT INTO Ingredient (name, swedish_name, is_removable, price, image) VALUES
('Blue Cheese', 'Blåmögelost', TRUE, 1.50, '/images/ingredients/blueCheese.png'),
('Parmesan Cheese', 'Parmesanost', TRUE, 1.40, '/images/ingredients/parmesanCheese.png'),
('Shredded Cheese', 'Riven Ost', TRUE, 1.50, '/images/ingredients/shreddedcheese.png'),
('Tomato Sauce', 'Tomatsås', TRUE, 0.80, '/images/ingredients/tomatoSauce.png'),
('Mozzarella', 'Mozzarella', TRUE, 1.60, '/images/ingredients/mozarella.png'),
('Pepperoni', 'Pepperoni', TRUE, 2.00, '/images/ingredients/pepperoni.png'),
('Basil Pesto', 'Basilikapesto', TRUE, 1.20, '/images/ingredients/basilPesto.png'),
('Cherry Tomatoes', 'Körsbärstomater', TRUE, 0.70, '/images/ingredients/cherryTomato.png'),
('Bell Peppers', 'Paprika', TRUE, 0.90, '/images/ingredients/bellPeppers.png'),
('Black Olives', 'Svarta Oliver', TRUE, 1.00, '/images/ingredients/blackOlives.png'),
('Onions', 'Lök', TRUE, 0.60, '/images/ingredients/onion.png'),
('Grilled Vegetables', 'Grillade Grönsaker', TRUE, 1.80, '/images/ingredients/grilledVegtables.png'),
('Mushrooms', 'Svamp', TRUE, 1.10, '/images/ingredients/mushroom.png'),
('Spinach', 'Spenat', TRUE, 0.80, '/images/ingredients/spinach.png'),
('Corn', 'Majs', TRUE, 0.70, '/images/ingredients/corn.png'),
('Zucchini', 'Zucchini', TRUE, 1.00, '/images/ingredients/zucchini.png'),
('Vegan Cheese', 'Vegansk Ost', TRUE, 1.60, '/images/ingredients/veganCheese.png'),
('Fresh Basil', 'Färsk Basilika', TRUE, 0.50, '/images/ingredients/basil.png'),
('Plant-Based Protein', 'Växtbaserat Protein', TRUE, 2.00, NULL),
('Vegan Sausage', 'Vegansk Korv', TRUE, 1.90, '/images/ingredients/veganSausage.png'),
('Chili Flakes', 'Chiliflakes', TRUE, 0.40, '/images/ingredients/chiliFlakes.png'),
('Jalapeños', 'Jalapeños', TRUE, 0.90, '/images/ingredients/jalapeños.png'),
('Prosciutto', 'Skinka', TRUE, 2.20, '/images/ingredients/prosciutto.png'),
('Bacon', 'Bacon', TRUE, 2.00, '/images/ingredients/bacon.png'),
('Kebab Meat', 'Kebabkött', TRUE, 2.30, '/images/ingredients/kebabMeat.png'),
('Orange Flavoring', 'Apelsinsmak', FALSE, 0.00, NULL),
('Citrus Flavoring', 'Citrussmak', FALSE, 0.00, NULL),
('Batter', 'Smet', FALSE, 0.00, NULL),
('Chicken Nuggets', 'Kycklingnuggets', FALSE, 2.10, NULL),
('Breadcrumbs', 'Ströbröd', FALSE, 0.50, NULL),
('Seasoning', 'Kryddning', FALSE, 0.00, NULL),
('Milk', 'Mjölk', FALSE, 0.00, NULL),
('Vanilla Ice Cream', 'Vaniljglass', FALSE, 1.70, NULL),
('Chocolate', 'Choklad', FALSE, 1.30, NULL),
('Flour', 'Mjöl', FALSE, 0.00, NULL),
('Vanilla Extract', 'Vaniljextrakt', FALSE, 0.00, NULL),
('Chocolate Chips', 'Chokladbitar', TRUE, 1.20, NULL),
('Cookie Dough', 'Kakdeg', FALSE, 1.80, NULL),
('Tea Extract', 'Te-extrakt', FALSE, 0.00, NULL),
('Cola Flavoring', 'Colasmak', FALSE, 0.00, NULL),
('Fries', 'Pommes Frites', TRUE, 20.99, '/images/ingredients/Fries.png'),
('Lemon juice', 'Citronsaft', FALSE, 0.00, NULL),
('Truffle Oil', 'Tryffelolja', TRUE, 2.00, '/images/ingredients/truffleoil.png'),
('Vegan Feta', 'Vegansk Fetaost', TRUE, 1.60, '/images/ingredients/veganfeta.png'),
('Sun-Dried Tomatoes', 'Soltorkade Tomater', TRUE, 1.20, '/images/ingredients/driedtomato.png'),
('Tofu', 'Tofu', TRUE, 1.50, '/images/ingredients/tofu.png'),
('Thai Curry Sauce', 'Thai Currysås', FALSE, 1.30, NULL),
('Caramelized Onions', 'Karamelliserad Lök', TRUE, 1.00, '/images/ingredients/caraonion.png'),
('Roasted Garlic', 'Rostad Vitlök', TRUE, 0.80, '/images/ingredients/roastedgarlic.png'),
('Pineapple', 'Ananas', TRUE, 0.90, '/images/ingredients/pineapple.png'),
('Vegan Ham', 'Vegansk Skinka', TRUE, 1.90, '/images/ingredients/veganham.png'),
('Vegan Sponge Cake', 'Vegansk Sockerkaka', FALSE, 1.50, NULL),
('Vegan Mascarpone', 'Vegansk Mascarpone', FALSE, 1.70, NULL),
('Cocoa Powder', 'Kakaopulver', FALSE, 0.80, NULL),
('Coconut Oil', 'Kokosolja', FALSE, 0.90, NULL),
('Apples', 'Äpplen', FALSE, 0.70, NULL),
('Vegan Pie Crust', 'Vegansk Pajbotten', FALSE, 1.30, NULL),
('Coconut Cream', 'Kokosgrädde', FALSE, 1.60, NULL),
('Mixed Berries', 'Mixade Bär', FALSE, 1.10, NULL),
('Mango Concentrate', 'Mangokoncentrat', FALSE, 0.00, NULL),
('Apple Concentrate', 'Äppelkoncentrat', FALSE, 0.00, NULL),
('Sparkling Water', 'Kolsyrat Vatten', FALSE, 0.00, NULL),
('Caffeine Extract', 'Koffeinextrakt', FALSE, 0.00, NULL),
('Taurine', 'Taurin', FALSE, 0.00, NULL),
('Coffee', 'Kaffe', FALSE, 1.00, NULL);


-- ItemIngredients Mapping
INSERT INTO ItemIngredients (item_id, ingredient_id) VALUES
-- Margherita Pizza (1)
(1, 4), (1, 5),

-- Pepperoni Pizza (2)
(2, 4), (2, 5), (2, 6),

-- Meat Lovers Pizza (3)
(3, 4), (3, 5), (3, 6), (3, 22), (3, 23),

-- Spicy Pepperoni Pizza (4)
(4, 4), (4, 5), (4, 6), (4, 21),

-- Jalapeno Pepperoni Pizza (5)
(5, 4), (5, 5), (5, 6), (5, 22),

-- Prosciutto (6)
(6, 4), (6, 5), (6, 23),

-- Bacon (7)
(7, 4), (7, 5), (7, 24),

-- Kebab Pizza with Fries (8)
(8, 25), (8, 2), (8, 41),

-- Pesto Pizza (9)
(9, 7), (9, 5),

-- Quattro Formaggi Pizza (10)
(10, 5), (10, 1), (10, 2), (10, 3),

-- Pesto Verde Pizza (11)
(11, 7), (11, 5), (11, 8),

-- Verdure Classico Pizza (12)
(12, 4), (12, 5), (12, 9), (12, 10), (12, 11),

-- Mediterranea Pizza (13)
(13, 4), (13, 5), (13, 8), (13, 9), (13, 11),

-- Griglia Mista Pizza (14)
(14, 4), (14, 5), (14, 12),

-- Bosco Bianco Pizza (15)
(15, 4), (15, 5), (15, 16), (15, 9),

-- Zucchini Fresca Pizza (16)
(16, 4), (16, 5), (16, 15), (16, 16),

-- Vegan Delight Pizza (17)
(17, 4), (17, 17), (17, 18),

-- Garden Vegan Pizza (18)
(18, 4), (18, 17), (18, 11), (18, 9), (18, 16),

-- Vegan Margherita Pizza (19)
(19, 4), (19, 17), (19, 18),

-- Plant Protein Supreme Pizza (20)
(20, 4), (20, 17), (20, 19),

-- Spicy Vegan Inferno Pizza (21)
(21, 4), (21, 17), (21, 20), (21, 11), (21, 21),

-- Cheesy Fries (22)
(22, 1),

-- Fries (23)
(23, 31),

-- Loaded Fries (24)
(24, 24), (24, 31), (24, 2),

-- Chillycheese (25)
(25, 1), (25, 15), (25, 21),

-- Onion Rings (26)
(26, 11), (26, 28), (26, 30),

-- Nuggets (27)
(27, 28), (27, 29), (27, 30),

-- Fried Mushrooms (28)
(28, 13), (28, 30), (28, 28),

-- Milkshake (29)
(29, 32), (29, 33), (29, 34),

-- Icecream (30)
(30, 36), (30, 32),

-- Chocolate Muffin (31)
(31, 32), (31, 35), (31, 34),

-- Vanilla Muffin (32)
(32, 32),(32, 35),(32, 34), (32, 36),

-- Cookie (33)
(33, 32), (33, 34), (33, 37), (33, 38),

-- Coca-Cola (34)
(34, 40),(34,62),

-- Sprite (35)
(35, 27), (35, 62),

-- Fanta (36)
(36, 26),(36, 62),

-- Lemonade (37)
(39, 42),

-- 7UP (38)
(37, 27),(37,62),

-- Water (39)
(41, NULL),

-- Iced Tea (40)
(40, 39),

-- Pepsi (41)
(38, 40),
-- Meal1 (42)
(42, 4), (42, 5),(42,6),
-- Meal2 (43)
(43, 5), (43, 6),(43,21),

-- Meal3 (44)
(44, 5), (44, 6), (44, 22),(44,4),

-- Meal4 (45)
(45, 5), (45, 6), (45, 22), (45, 4),

-- Meal5 (46)
(46, 5), (46, 4), (46, 23),

-- Meal6 (47)
(47, 5), (47, 4), (47, 24),

-- Meal7 (48)
(48, 5), (48, 1), (48, 2), (48, 3),

-- Meal8 (49)
(49, 5), (49, 4),(49,18),
-- Meal9 (50)
(50, 4), (50, 17), (50, 18),(50,45),
-- Meal10 (51)
(51, 2), (51, 13),

-- Meal11 (52)
(52, 7), (52, 5), (52, 7),

-- Meal12 (53)
(53, 3), (53, 9), (53, 13),
-- Meal13 (54)
(54, 4), (54, 5), (54, 9),(54,10),(54,12),

-- Meal14 (55)
(55, 4), (55, 17), (55, 18),

-- Meal15 (56)
(56, 4), (56, 17), (56, 11), (56, 9),(56,16),

-- Meal16 (57)
(57, 2), (57, 7), (57, 9),(57,10),

-- Meal17 (58)
(58, 25), (58, 2), (58, 41),

(59, 17), (59, 13), (59, 20),

-- Vegan Mediterranean Pizza (60)
(66, 9), (66, 10), (66, 11), (66, 45),

-- Vegan Thai Curry Pizza (61)
(67, 17), (67, 20), (67, 9),

-- Vegan Garlic Lovers Pizza (62)
(68, 17), (68, 49),

-- Vegan Hawaiian Pizza (63)
(69, 17), (69, 50), (69, 51),

-- Mango Juice (64)
(70, 60),

-- Apple Juice (65)
(71, 61),

-- Orange Juice (66)
(72, 26),

-- Sparkling Water (67)
(73, NULL),

-- Energy Drink (68)
(74, 63),

-- Cold Brew Coffee (69)
(75, 65), (75, 32),

(64,53), (64,36),
(63,32),(63,58),
(62,42),(62, 58 ),(62,57),
(61,56),(61,32),(61,35),
(60,34),(60,35),(60,32),
(59,54),(59,34),(59,32),
(65,43),(65,44);





-- IngredientAllergens Mapping
-- Corrected IngredientAllergens mapping
INSERT INTO IngredientAllergens (ingredient_id, allergen_id) VALUES
(1, 2),  -- Blue Cheese -> Lactose
(2, 2),  -- Parmesan Cheese -> Lactose
(3, 2),  -- Shredded Cheese -> Lactose
(5, 2),  -- Mozzarella -> Lactose
(28, 5),  -- batter-> Eggs (simulated)
(29, 1), -- Breadcrumbs -> Gluten
(32, 2), -- Milk -> Lactose
(33, 2), -- Vanilla Ice Cream -> Lactose
(34, 3); -- Chocolate -> Peanuts (possible cross-contamination)


-- FoodItemCategories Mapping

INSERT INTO FoodItemCategories (food_item_id, category_id) VALUES

-- Meat category (1)
(2, 1),  -- Pepperoni Pizza
(3, 1),  -- Meat Lovers Pizza
(4, 1),  -- Spicy Pepperoni Pizza
(5, 1),  -- Jalapeno Pepperoni Pizza
(6, 1),  -- Prosciutto
(7, 1),  -- Bacon
(8, 1),  -- Kebab Pizza with Fries

-- Vegetarian category (2)
(1, 2),  -- Margherita Pizza
(9, 2),  -- Pesto Pizza
(10, 2), -- Quattro Formaggi Pizza
(11, 2), -- Pesto Verde Pizza
(12, 2), -- Verdure Classic Pizza
(13, 2), -- Mediterranea Pizza
(14, 2), -- Griglia Mista Pizza
(15, 2), -- Bosco Bianco Pizza
(16, 2), -- Zucchini Fresca Pizza

-- Vegan category (3)
(17, 3), -- Vegan Delight Pizza
(18, 3), -- Garden Vegan Pizza
(19, 3), -- Vegan Margherita Pizza
(20, 3), -- Spicy Vegan Inferno Pizza
(21, 3), -- Plant Protein Supreme Pizza
(65, 3), -- Vegan Truffle Pizza (assumed 77)
(66, 3), -- Vegan Mediterranean Pizza (assumed 78)
(67, 3), -- Vegan Thai Curry Pizza (assumed 79)
(68, 3), -- Vegan Garlic Lovers Pizza (assumed 80)
(69, 3), -- Vegan Hawaiian Pizza (assumed 81)

-- Meal category (4) -- ALL meal combos ONLY here
(42, 4),  -- Pepperoni pizza (Meal),,,,
(43, 4),  -- Spicy Pepperoni pizza (Meal)
(44, 4),  -- Meat lover pizza (Meal)
(45, 4),  -- Jalapeno Pepperoni pizza (Meal)
(46, 4),  -- Prosciutto Pizza (Meal)
(47, 4),  -- Bacon Pizza (Meal)
(48, 4),  -- Quattro Formaggi (Meal)
(49, 4),  -- Margherita Pizza (Meal)
(50, 4),  -- Pesto Pizza (Meal)
(51, 4),  -- Vegan Margherita (Meal)
(52, 4),  -- Meal10 (Pepperoni Pizza with Fries and Drink)
(53, 4),  -- Mushroom and Pepperoni Pizza (Meal)
(54, 4),  -- Verdure Classic Pizza (Meal)
(55, 4),  -- Vegan Delight Pizza (Meal)
(56, 4),  -- Garden Vegan Pizza (Meal)
(57, 4),  -- Plant base Pizza (Meal)
(58, 4),  -- Kebab Pizza (Meal)

-- Sides category (5)
(22, 5), -- Cheesy Fries
(23, 5), -- Fries
(24, 5), -- Loaded Fries
(25, 5), -- Chillycheese
(26, 5), -- Onion rings
(27, 5), -- Nuggets
(28, 5), -- Fried Mushrooms

-- Drinks category (6)
(34, 6), -- Coca-Cola
(35, 6), -- Sprite
(36, 6), -- Fanta
(37, 6), -- 7UP
(38, 6), -- Pepsi
(39, 6), -- Lemonade
(40, 6), -- Iced Tea
(41, 6), -- Water
(70, 6), -- Mango Juice (assumed 82)
(71, 6), -- Apple Juice (assumed 83)
(72, 6), -- Orange Juice (assumed 84)
(73, 6), -- Sparkling Water (assumed 85)
(74, 6), -- Energy Drink (assumed 86)
(75, 6), -- Cold Brew Coffee (assumed 87)

-- Dessert category (7)
(29, 7), -- Milkshake
(30, 7), -- Icecream
(31, 7), -- Chocolate Muffin
(32, 7), -- Vanilla Muffin
(33, 7), -- Cookie
(59, 7), -- Tiramisu (assumed 71)
(60, 7), -- Brownie (assumed 72)
(61, 7), -- Apple Pie (assumed 73)
(62, 7), -- Lemon Tart (assumed 74)
(63, 7),-- Panna Cotta
(64,7);


INSERT INTO Coupon (code, discount_percent, valid_from, valid_until, is_active)
VALUES 
-- Valid for one month (e.g., June 2025)
('JUNE5', 5.00, '2025-06-01', '2025-06-30', TRUE),
-- Valid forever (no end date)
('WELCOME10', 10.00, NULL, NULL, TRUE),
-- Valid for a week (example: for a flash sale)
('FLASH15', 15.00, '2025-05-28', '2025-06-21', TRUE),
-- Valid for 3 months
('SUMMER20', 20.00, '2025-05-28', '2025-08-31', TRUE),
('MEGA40', 40.00, NULL, NULL, TRUE);

INSERT INTO AdminLogin (username, password) VALUES
("user", "pass");

