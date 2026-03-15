CREATE TABLE country (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(100),
                         continent VARCHAR(100)
);

CREATE TABLE host (
                      id BIGSERIAL PRIMARY KEY,
                      created_at TIMESTAMP,
                      updated_at TIMESTAMP,
                      name VARCHAR(100),
                      surname VARCHAR(100),
                      country_id BIGINT,
                      CONSTRAINT fk_country
                          FOREIGN KEY(country_id)
                              REFERENCES country(id)
);

CREATE TABLE accommodation (
                               id BIGSERIAL PRIMARY KEY,
                               created_at TIMESTAMP,
                               updated_at TIMESTAMP,
                               name VARCHAR(100),
                               category VARCHAR(50),
                               host_id BIGINT,
                               num_rooms INTEGER,
                               condition VARCHAR(50),
                               CONSTRAINT fk_host
                                   FOREIGN KEY(host_id)
                                       REFERENCES host(id)
);
INSERT INTO country(name, continent) VALUES
                                         ('Macedonia','Europe'),
                                         ('Germany','Europe'),
                                         ('USA','North America');

INSERT INTO host(created_at, updated_at, name, surname, country_id) VALUES
                                                                        (NOW(), NOW(), 'Petar', 'Petrovski', 1),
                                                                        (NOW(), NOW(), 'John', 'Doe', 3);

INSERT INTO accommodation(created_at, updated_at, name, category, host_id, num_rooms, condition) VALUES
                                                                                                     (NOW(), NOW(), 'Hotel Alexander', 'HOTEL', 1, 20, 'GOOD'),
                                                                                                     (NOW(), NOW(), 'City Apartment', 'APARTMENT', 2, 3, 'GOOD');