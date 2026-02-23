-- Seed default sidebar entries (will run when app starts if using Spring Boot default schema generation)
INSERT INTO sidebar (title, icon, section_id, url, sort_order, visible) VALUES ('Dashboard','fa fa-home','dashboard',NULL,1,TRUE);
INSERT INTO sidebar (title, icon, section_id, url, sort_order, visible) VALUES ('Vehicles','fa fa-car','vehicles',NULL,2,TRUE);
INSERT INTO sidebar (title, icon, section_id, url, sort_order, visible) VALUES ('Bookings','fa fa-calendar-check','bookings',NULL,3,TRUE);
INSERT INTO sidebar (title, icon, section_id, url, sort_order, visible) VALUES ('Users','fa fa-users','users',NULL,4,TRUE);
INSERT INTO sidebar (title, icon, section_id, url, sort_order, visible) VALUES ('Logout','fa fa-right-from-bracket','logout','/logout',5,TRUE);
