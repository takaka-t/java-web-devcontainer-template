-- ------------------------------------------------------------
-- Sample table
-- ------------------------------------------------------------

create table if not exists sample_messages (
    id integer generated always as identity primary key,
    message varchar(255) not null,
    created_at timestamp not null default current_timestamp
);

-- ------------------------------------------------------------
-- Sample data
-- ------------------------------------------------------------

insert into sample_messages (message)
values
    ('Hello from PostgreSQL'),
    ('Java Web Ant Dev Container Template is ready.')
on conflict do nothing;
