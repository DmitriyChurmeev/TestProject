create table if not exists user_limits
(
    id bigserial primary key,
    user_id BIGINT UNIQUE NOT NULL,
    daily_limit DECIMAL(15,2) NOT NULL,
    current_daily_limit DECIMAL(15,2) NOT NULL DEFAULT 10000.00
);