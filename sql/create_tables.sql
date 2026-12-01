    USE kiosk;

    -- Allergen Table
    CREATE TABLE IF NOT EXISTS Allergen (
        id INT AUTO_INCREMENT PRIMARY KEY,
        name VARCHAR(100) NOT NULL,
        swedish_name VARCHAR(100) NOT NULL
        );

-- Category Table
CREATE TABLE IF NOT EXISTS Category (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    swedish_name VARCHAR(100) NOT NULL,
    image VARCHAR(255),
    sort_order INT
    );

    -- FoodItem Table
    CREATE TABLE IF NOT EXISTS FoodItem (
        id INT AUTO_INCREMENT PRIMARY KEY,
        name VARCHAR(100) NOT NULL,
        swedish_name VARCHAR(100) NOT NULL,
        price DECIMAL(6,2) NOT NULL,
        amount INT,
        image VARCHAR(255),
        description TEXT,
        swedish_description TEXT,
        portion_size VARCHAR(100),
        is_main_item BOOLEAN,
        is_editable BOOLEAN
        );

    -- Meal Table
    CREATE TABLE IF NOT EXISTS Meal (
        id INT AUTO_INCREMENT PRIMARY KEY,
        name VARCHAR(100) NOT NULL,
        swedish_name VARCHAR(100) NOT NULL,
        image VARCHAR(255),
        main_item_id INT,
        base_price DECIMAL(6,2),
        FOREIGN KEY (main_item_id) REFERENCES FoodItem(id)
        );

    -- MealSideOptions Table
    CREATE TABLE IF NOT EXISTS MealSideOptions (
        meal_id INT,
        item_id INT,
        FOREIGN KEY (meal_id) REFERENCES Meal(id),
        FOREIGN KEY (item_id) REFERENCES FoodItem(id)
        );

    -- MealDrinkOptions Table
    CREATE TABLE IF NOT EXISTS MealDrinkOptions (
        meal_id INT,
        item_id INT,
        FOREIGN KEY (meal_id) REFERENCES Meal(id),
        FOREIGN KEY (item_id) REFERENCES FoodItem(id)
        );

    -- Ingredient Table
    CREATE TABLE IF NOT EXISTS Ingredient (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    swedish_name VARCHAR(100) NOT NULL,
    is_removable BOOLEAN NOT NULL DEFAULT TRUE,
    price DECIMAL(6,2) NOT NULL DEFAULT 0.00,
    image VARCHAR(255)
    );

    -- ItemIngredients Table
    CREATE TABLE IF NOT EXISTS ItemIngredients (
        item_id INT,
        ingredient_id INT,
        FOREIGN KEY (item_id) REFERENCES FoodItem(id),
        FOREIGN KEY (ingredient_id) REFERENCES Ingredient(id)
        );

    -- IngredientAllergens Table
    CREATE TABLE IF NOT EXISTS IngredientAllergens (
        ingredient_id INT,
        allergen_id INT,
        FOREIGN KEY (ingredient_id) REFERENCES Ingredient(id),
        FOREIGN KEY (allergen_id) REFERENCES Allergen(id)
        );

    -- FoodItemCategories Table
    CREATE TABLE IF NOT EXISTS FoodItemCategories (
        food_item_id INT,
        category_id INT,
        FOREIGN KEY (food_item_id) REFERENCES FoodItem(id),
        FOREIGN KEY (category_id) REFERENCES Category(id)
        );

    -- CardPayment Table
    CREATE TABLE IF NOT EXISTS CardPayment (
        payment_type VARCHAR(50) NOT NULL,
        payment_successful BOOLEAN DEFAULT FALSE,
        attempts_left INT DEFAULT 3,
        receipt_selected BOOLEAN DEFAULT FALSE,
        estimated_wait_time INT DEFAULT 5,
        method_image VARCHAR(255)
        );

    -- MealUpgrade Table
    CREATE TABLE IF NOT EXISTS MealUpgrade (
        upgrade_id INT AUTO_INCREMENT PRIMARY KEY,
        upgrade_name VARCHAR(100) NOT NULL,
        swed_upgrade_name VARCHAR(100) NOT NULL,
        description TEXT,
        swedish_description TEXT,
        additional_cost DECIMAL(6,2) DEFAULT 0.00,
        is_selected BOOLEAN DEFAULT FALSE
        );

    -- PaymentOption Table
    CREATE TABLE IF NOT EXISTS PaymentOption (
        id INT AUTO_INCREMENT PRIMARY KEY,
        method_name VARCHAR(50) NOT NULL,
        swedish_method_name VARCHAR(50) NOT NULL,
        method_image VARCHAR(255) NOT NULL
        );

    CREATE TABLE IF NOT EXISTS PaymentScreen (
        id INT AUTO_INCREMENT PRIMARY KEY,
        payment_method VARCHAR(50) NOT NULL,
        card_type VARCHAR(50) DEFAULT NULL,
        timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );

    CREATE TABLE IF NOT EXISTS RecommendedItems (
    id INT AUTO_INCREMENT PRIMARY KEY,
    food_item_id INT NOT NULL,
    FOREIGN KEY (food_item_id) REFERENCES FoodItem(id)
    );


    CREATE TABLE IF NOT EXISTS RestaurantApp (
        id INT AUTO_INCREMENT PRIMARY KEY,
        language VARCHAR(50) NOT NULL DEFAULT 'English',
        category_name VARCHAR(100) NOT NULL,
        category_description TEXT,
        category_image VARCHAR(255),
        sort_order INT DEFAULT 1,
        is_active BOOLEAN DEFAULT TRUE,
        item_name VARCHAR(100) NOT NULL,
        item_price DECIMAL(6,2) NOT NULL,
        item_amount INT DEFAULT 0,
        item_image VARCHAR(255)
        );

    -- Admin Login
    CREATE TABLE IF NOT EXISTS AdminLogin (
    adminId INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
    );

CREATE TABLE IF NOT EXISTS Coupon (
    id INT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    discount_percent DECIMAL(5,2) NOT NULL CHECK (discount_percent > 0 AND discount_percent <= 100),
    valid_from DATE,
    valid_until DATE,
    is_active BOOLEAN DEFAULT TRUE
);

CREATE TABLE SaleOverrides (
    item_id INT,
    sale_price DOUBLE,
    PRIMARY KEY (item_id),
    FOREIGN KEY (item_id) REFERENCES FoodItem(id)
);
