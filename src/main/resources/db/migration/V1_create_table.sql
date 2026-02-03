CREATE TABLE profiles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255),
    last_name VARCHAR(255),
    maiden_name VARCHAR(255),
    address VARCHAR(255),
    birth_date VARCHAR(50),
    headline VARCHAR(255),
    summary TEXT,
    industry VARCHAR(255),
    zip_code VARCHAR(50),
    geo_location VARCHAR(255),
    twitter_handles VARCHAR(255),
    websites VARCHAR(255),
    instant_messengers VARCHAR(255)
);

CREATE TABLE experiences (
    id SERIAL PRIMARY KEY,
    company VARCHAR(255),
    role VARCHAR(255),
    description TEXT,
    start_date VARCHAR(50),
    end_date VARCHAR(50)
);

CREATE TABLE certifications (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255),
    url VARCHAR(255),
    authority VARCHAR(255),
    startedOn VARCHAR(50),
    finishedOn VARCHAR(50),
    licenseNumber VARCHAR(255)
);