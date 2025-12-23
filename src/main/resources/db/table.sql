create table if not exists public.Users
(
    id       bigserial primary key,
    username varchar(255) unique
);