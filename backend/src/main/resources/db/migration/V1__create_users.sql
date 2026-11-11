CREATE TABLE users (
                       id BIGINT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                       pseudo VARCHAR(50) NOT NULL UNIQUE,
                       cookie_count BIGINT UNSIGNED NOT NULL DEFAULT 0,
                       cookie_max BIGINT UNSIGNED NOT NULL DEFAULT 0,
                       auto_click_upgrade_level INT UNSIGNED NOT NULL DEFAULT 0,
                       click_multiplier_upgrade_level INT UNSIGNED NOT NULL DEFAULT 0
);