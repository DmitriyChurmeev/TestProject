create table if not exists products
(
    id bigint default nextval('products_id_seq') primary key,
    `number` varchar unique,
    balance numeric,
    type   varchar,
    user_id bigint
);

alter table products
add constraint f_k_user_id
foreign key (user_id)
references users(id);