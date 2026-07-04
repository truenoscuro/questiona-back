-- Insertar rol genérico si no existe
INSERT INTO auth_role (id, name, is_active, created_at, created_by)
SELECT 1, 'ADMIN', true, NOW(), 'system'
WHERE NOT EXISTS (SELECT 1 FROM auth_role WHERE name = 'ADMIN');

-- Insertar usuario genérico si no existe
-- Email: admin@questiona.com / Password: admin123
INSERT INTO auth_user (id, email, password, role_id, is_active, created_at, created_by)
SELECT 1, 'admin@questiona.com', '$2a$10$fTw9MMcl4J91f7tJGcYtleze9F65bPzhEvpx5wBdY061rdILtT36y', 1, true, NOW(), 'system'
WHERE NOT EXISTS (SELECT 1 FROM auth_user WHERE email = 'admin@questiona.com');
