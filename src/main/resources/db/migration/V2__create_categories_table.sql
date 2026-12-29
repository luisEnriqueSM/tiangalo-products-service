create table categories
(
    id          uuid         not null,
    name        varchar(255) not null,
    primary key (id),
    constraint uq_categories_name UNIQUE (name)
);

alter table products
add constraint fk_products_category_id
foreign key (category_id)
references categories (id);