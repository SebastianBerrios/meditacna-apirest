create table doctors (
    id bigint not null auto_increment,
    name varchar(100) not null,
    lastName varchar(100) not null,
    age varchar(100) not null,
    gender varchar(100) not null,
    dni varchar(8) not null unique,
    speciality varchar(100) not null,
    phone varchar(12) not null,
    email varchar(100) not null unique,
    street varchar(100) not null unique,
    number varchar(100) not null unique,
    complemet varchar(100) not null unique,
    reference varchar(100) not null unique,
    department varchar(100) not null unique,
    province varchar(100) not null unique,
    district varchar(100) not null unique,

    primary key(id)
);