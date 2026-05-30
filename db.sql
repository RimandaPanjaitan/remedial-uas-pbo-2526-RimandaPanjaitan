CREATE DATABASE parkit;

CREATE TABLE parking_area (
    name VARCHAR(100) PRIMARY KEY,
    capacity INT NOT NULL,
    allowed_type VARCHAR(20) NOT NULL
);

CREATE TABLE vehicle (
    plate_number VARCHAR(20) PRIMARY KEY,
    owner VARCHAR(100) NOT NULL,
    type VARCHAR(20) NOT NULL,
    parking_area_name VARCHAR(100),

    CONSTRAINT fk_parking_area
    FOREIGN KEY (parking_area_name)
    REFERENCES parking_area(name)
);

INSERT INTO parking_area(name, capacity, allowed_type)
VALUES
('Area Mobil A', 10, 'car'),
('Area Motor A', 20, 'motorcycle');

INSERT INTO vehicle(plate_number, owner, type, parking_area_name)
VALUES
('BK1234AA', 'Rimanda', 'car', 'Area Mobil A'),
('BK5678BB', 'Budi', 'motorcycle', 'Area Motor A');

SELECT * FROM parking_area;
SELECT * FROM vehicle;