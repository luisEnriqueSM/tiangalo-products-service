create table products
(
    id          uuid         not null,
    name        varchar(255) not null,
    description varchar(255) not null,
    category_id uuid         not null,
    status      varchar(8)  not null,
    primary key (id),
    constraint chk_products_status CHECK (status IN ('DRAFT', 'ACTIVE', 'INACTIVE'))
);