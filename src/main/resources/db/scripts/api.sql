-- liquibase formatted sql

-- changeset oss:1
CREATE TABLE get_request_response (
    id BIGSERIAL PRIMARY KEY
);

-- changeset oss:2
CREATE TABLE request (
    id BIGSERIAL PRIMARY KEY,
    request_id_portal VARCHAR(255),
    branch_id_portal VARCHAR(255),
    request_created_datetime VARCHAR(255),
    client_id_portal VARCHAR(255),
    client_type_id VARCHAR(255),
    client_inn VARCHAR(255),
    client_phone VARCHAR(255),
    client_email VARCHAR(255),
    region_id VARCHAR(255),
    branch_id VARCHAR(255),
    request_type_id VARCHAR(255),
    request_version VARCHAR(255),
    request_change_date VARCHAR(255),
    get_request_response_id BIGINT REFERENCES get_request_response(id)
);

-- changeset oss:3
CREATE TABLE request_attributes (
    id BIGSERIAL PRIMARY KEY,
    section_number VARCHAR(255),
    section_id VARCHAR(255),
    request_id BIGINT REFERENCES request(id)
);

-- changeset oss:4
CREATE TABLE request_attribute (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    value TEXT,
    request_attributes_id BIGINT REFERENCES request_attributes(id)
);

-- changeset oss:5
CREATE TABLE file_info (
    id BIGSERIAL PRIMARY KEY,
    content TEXT,
    content_type VARCHAR(255),
    file_name VARCHAR(255),
    name VARCHAR(255),
    request_attributes_id BIGINT REFERENCES request_attributes(id)
);

-- changeset oss:6
CREATE TABLE users(
    id BIGSERIAL PRIMARY KEY,
    client_surname VARCHAR(50) NOT NULL,
    client_name VARCHAR(50) NOT NULL,
    client_second_name VARCHAR(50) NOT NULL,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(50) UNIQUE NOT NULL,
    phone VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(32) NOT NULL
);

-- changeset oss:7
ALTER TABLE get_request_response ADD COLUMN user_id BIGINT REFERENCES users(id)
