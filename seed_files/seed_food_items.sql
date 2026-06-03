-- Enable pg_trgm if not already enabled
CREATE EXTENSION IF NOT EXISTS pg_trgm;

-- Seed 10,000 food items into food_items_library
INSERT INTO food_items_library (
    id,
    name,
    image_url,
    brand,
    serving_size_quantity,
    serving_size_unit,
    serving_weight_grams,
    calories_per_100g,
    protein_per_100g,
    carbohydrates_per_100g,
    fat_per_100g,
    fiber_per_100g,
    sugar_per_100g,
    is_verified,
    food_item_type,
    created_at,
    updated_at,
    created_by_user_id
)
SELECT
    gen_random_uuid(),

    -- Generate varied food names by combining adjectives, foods, and prep styles
    (ARRAY[
        'Grilled','Steamed','Baked','Boiled','Raw','Roasted','Fried','Smoked',
        'Pickled','Dried','Fresh','Frozen','Canned','Organic','Whole','Sliced',
        'Chopped','Minced','Pureed','Marinated'
    ])[1 + (i % 20)]
    || ' ' ||
    (ARRAY[
        'Chicken Breast','Salmon','Brown Rice','Oats','Broccoli','Spinach',
        'Sweet Potato','Egg','Greek Yogurt','Lentils','Quinoa','Almonds',
        'Banana','Apple','Tuna','Beef Mince','Tofu','Cottage Cheese',
        'Black Beans','Chickpeas','Peanut Butter','Whey Protein','Paneer',
        'Kidney Beans','Soy Milk','Whole Wheat Bread','Avocado','Walnuts',
        'Cheddar Cheese','Shrimp','Turkey Breast','Mozzarella','Edamame',
        'Tempeh','Seitan','Cashews','Pumpkin Seeds','Chia Seeds','Flaxseeds',
        'Hemp Seeds','Sunflower Seeds','Peas','Kale','Cauliflower','Zucchini',
        'Asparagus','Brussels Sprouts','Mushrooms','Carrots','Beetroot',
        'Cucumber','Tomato','Bell Pepper','Onion','Garlic','Ginger',
        'Mango','Strawberry','Blueberry','Raspberry','Orange','Pineapple',
        'Watermelon','Grapes','Papaya','Kiwi','Peach','Pear','Plum',
        'White Rice','Pasta','Noodles','Corn','Barley','Millet','Sorghum',
        'Rye Bread','Pita Bread','Sourdough','Bagel','Croissant','Waffle',
        'Pancake','Granola','Muesli','Cornflakes','Milk','Butter','Cream',
        'Olive Oil','Coconut Oil','Dark Chocolate','Hummus','Salsa','Tzatziki',
        'Pesto','Tahini','Almond Milk','Oat Milk','Coconut Milk','Sour Cream',
        'Cream Cheese','Brie','Gouda','Feta','Ricotta','Parmesan'
    ])[1 + (i % 100)],

    NULL,

    -- Brand: assign to ~40% of items
    CASE WHEN i % 5 < 2 THEN
        (ARRAY[
            'NutriMax','FitFuel','GreenLeaf','OrganicFarms','PurePower',
            'HealthBridge','NatureFirst','ProBlend','CleanEats','VitalNutrition',
            'WholeSome','FreshChoice','PeakPerformance','EcoHarvest','BioGrow',
            'FarmFresh','NutriCraft','BodyFuel','GoldenGrain','PurePantry'
        ])[1 + (i % 20)]
    ELSE NULL END,

    -- Serving size quantity
    (ARRAY[25, 30, 50, 100, 150, 200, 250, 1, 2, 3])[1 + (i % 10)]::double precision,

    -- Serving size unit
    (ARRAY['GRAM','GRAM','GRAM','ML','PIECE','SCOOP','SLICE','CUP','TABLESPOON','TEASPOON'])[1 + (i % 10)],

    -- Serving weight grams
    (ARRAY[25, 30, 50, 100, 150, 200, 250, 45, 60, 15])[1 + (i % 10)]::double precision,

    -- Calories per 100g (50-600 range with variation)
    ROUND((50 + (i * 7 + 13) % 550)::numeric, 1)::double precision,

    -- Protein per 100g (0-45g)
    ROUND(((i * 3 + 7) % 450 / 10.0)::numeric, 1)::double precision,

    -- Carbohydrates per 100g (0-85g)
    ROUND(((i * 11 + 5) % 850 / 10.0)::numeric, 1)::double precision,

    -- Fat per 100g (0-60g)
    ROUND(((i * 5 + 3) % 600 / 10.0)::numeric, 1)::double precision,

    -- Fiber per 100g (0-15g)
    ROUND(((i * 2 + 1) % 150 / 10.0)::numeric, 1)::double precision,

    -- Sugar per 100g (0-50g)
    ROUND(((i * 4 + 9) % 500 / 10.0)::numeric, 1)::double precision,

    -- is_verified: 60% true
    (i % 5 != 0 AND i % 3 != 0),

    -- food_item_type
    (ARRAY['VEGETARIAN','VEGAN','NON_VEGETARIAN','VEGETARIAN','VEGAN'])[1 + (i % 5)],

    NOW() - (i % 365 || ' days')::interval,
    NOW() - (i % 30 || ' days')::interval,

    '1cb3f03b-fffd-4f5b-af6a-a7e4a3b9ada8'::uuid

FROM generate_series(0, 9999) AS s(i);
