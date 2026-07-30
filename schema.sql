CREATE database IF NOT EXISTS moviedb;
USE moviedb;

CREATE TABLE IF NOT EXISTS movies(
	id INT NOT NULL AUTO_INCREMENT,
	mname VARCHAR(50) NOT NULL,
	lead VARCHAR(50) NOT NULL,
	runtime INT NOT NULL,
	release_date DATE NOT NULL,
	genre VARCHAR(20) NOT NULL,
	poster VARCHAR(500),
	PRIMARY KEY (id)
);

ALTER TABLE movies
ADD CONSTRAINT unq_name_release_lead 
UNIQUE (mname, release_date, lead);

