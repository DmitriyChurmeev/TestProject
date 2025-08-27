\c db

create schema if not exists test;
create table test.users
(
    id bigserial primary key,
    username varchar(255) unique
);