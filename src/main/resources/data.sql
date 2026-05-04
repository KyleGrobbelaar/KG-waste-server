-- Seed Waste Categories
INSERT INTO waste_categories (name, description) VALUES ('Plastic', 'All types of plastic waste including bottles, bags, containers, and packaging materials.');
INSERT INTO waste_categories (name, description) VALUES ('Glass', 'Glass bottles, jars, and other glass containers. Does not include mirrors or window glass.');
INSERT INTO waste_categories (name, description) VALUES ('Organic', 'Biodegradable waste from food scraps, garden waste, and other natural materials.');
INSERT INTO waste_categories (name, description) VALUES ('Paper', 'Newspapers, cardboard, office paper, magazines, and other paper-based products.');
INSERT INTO waste_categories (name, description) VALUES ('Metal', 'Aluminium cans, tin cans, foil, and other metal containers.');

-- Seed Disposal Guidelines
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Rinse Plastic Containers', 'Always rinse plastic containers before placing them in the recycling bin to avoid contamination.', 1);
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Check Plastic Number', 'Look for the recycling number on the bottom of plastic items. Numbers 1 and 2 are most commonly accepted.', 1);
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Remove Lids and Labels from Glass', 'Remove metal lids from glass jars. Labels can usually be left on as they are removed during processing.', 2);
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Do Not Mix Broken Glass', 'Broken glass should be wrapped safely and placed in general waste, not the recycling bin.', 2);
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Compost Food Scraps', 'Place fruit and vegetable scraps, coffee grounds, and eggshells into a compost bin or organic waste collection.', 3);
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Flatten Cardboard Boxes', 'Flatten all cardboard boxes before placing them in recycling to save space and improve collection efficiency.', 4);
INSERT INTO disposal_guidelines (title, description, waste_category_id) VALUES ('Crush Metal Cans', 'Crush aluminium and tin cans to save space in your recycling bin. Rinse them first.', 5);

-- Seed Recycling Tips
INSERT INTO recycling_tips (title, tip, waste_category_id) VALUES ('Reuse Plastic Bags', 'Keep a stash of plastic bags for reuse when shopping. Better yet, switch to reusable cloth bags.', 1);
INSERT INTO recycling_tips (title, tip, waste_category_id) VALUES ('Buy Products in Recyclable Packaging', 'Choose products packaged in easily recyclable plastics (types 1 and 2) whenever possible.', 1);
INSERT INTO recycling_tips (title, tip, waste_category_id) VALUES ('Repurpose Glass Jars', 'Clean glass jars make excellent storage containers for pantry items, spices, or craft supplies.', 2);
INSERT INTO recycling_tips (title, tip, waste_category_id) VALUES ('Start a Home Compost', 'Composting organic waste at home reduces landfill contribution and creates nutrient-rich soil for your garden.', 3);
INSERT INTO recycling_tips (title, tip, waste_category_id) VALUES ('Use Both Sides of Paper', 'Print on both sides of paper and use scrap paper for notes to reduce paper consumption.', 4);
INSERT INTO recycling_tips (title, tip, waste_category_id) VALUES ('Collect Aluminium Cans', 'Aluminium can be recycled indefinitely without losing quality. Collect cans separately for maximum recycling efficiency.', 5);
