create table categories(
    id INTEGER AUTO_INCREMENT,
    name varchar(255) not null,
    primary key (id)
);

create table products(
    id INTEGER AUTO_INCREMENT,
    category_id INTEGER not null,
    title varchar(255) not null,
    description varchar(255) not null,
    status varchar(255),
    quantity INTEGER not null,
    price decimal(10,2) not null,
    image_name varchar(255) null,
    enabled boolean not null default false,
    primary key (id),
    foreign key (category_id) references categories(id) on delete cascade
);

create table users(
    id BIGINT AUTO_INCREMENT,
    name varchar(255) not null,
    phone varchar(255) not null unique,
    password varchar(255) not null,
    user_role varchar(255) not null,
    delivery_location varchar(255) null,
    address varchar(255) null,
    primary key (id)
);

create table orders(
    id BIGINT AUTO_INCREMENT,
    user_id bigint null,
    name varchar(255) not null,
    phone varchar(255) not null,
    delivery_location varchar(255) not null,
    address varchar(255) not null,
    delivery_charge decimal(10,2) null,
    order_status varchar(255) not null,
    created_at datetime not null,
    primary key (id),
    foreign key (user_id) references users(id)
);

create table orders_products(
    id BIGINT AUTO_INCREMENT,
    order_id bigint not null,
    product_id INTEGER null,
    quantity INTEGER not null,
    price decimal(10,2) not null,
    discount decimal(10,2) null,
    primary key (id),
    foreign key (order_id) references orders(id) on delete cascade,
    foreign key (product_id) references products(id)
);

create table charges(
    id INTEGER AUTO_INCREMENT,
    discount decimal(10,2) not null,
    delivery decimal(10,2) not null,
    primary key (id)
);

insert into charges (discount, delivery) values (0, 0);

create table banners(
    id INTEGER AUTO_INCREMENT,
    title varchar(255) null,
    image_name varchar(255) null,
    enabled boolean not null default false,
    primary key (id)
);