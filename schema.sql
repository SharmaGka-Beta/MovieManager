CREATE database IF NOT EXISTS moviedb;
USE moviedb;

CREATE TABLE IF NOT EXISTS movies(
	id INT NOT NULL AUTO_INCREMENT,
	mname VARCHAR(50) NOT NULL,
	lead VARCHAR(50) NOT NULL,
	runtime INT NOT NULL,
	release DATE NOT NULL,
	genre VARCHAR(15) NOT NULL,
	PRIMARY KEY (id)
);

ALTER TABLE movies
ADD CONSTRAINT unq_name_release_lead UNIQUE (mname, release, lead);

