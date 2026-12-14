UPDATE usuario SET rol = 'USUARIO' WHERE rol IS NULL;

UPDATE usuario SET rol = 'ADMIN' WHERE email = 'admin@swapcloset.com';

UPDATE usuario SET rol = 'MODERADOR' WHERE email = 'moderador@swapcloset.com';
