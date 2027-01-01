CREATE DATABASE IF NOT EXISTS loja_auth;
CREATE DATABASE IF NOT EXISTS loja_core;
CREATE DATABASE IF NOT EXISTS loja_auth_test;
CREATE DATABASE IF NOT EXISTS loja_core_test;

GRANT ALL PRIVILEGES ON loja_auth.* TO 'loja'@'%';
GRANT ALL PRIVILEGES ON loja_core.* TO 'loja'@'%';
GRANT ALL PRIVILEGES ON loja_auth_test.* TO 'loja'@'%';
GRANT ALL PRIVILEGES ON loja_core_test.* TO 'loja'@'%';