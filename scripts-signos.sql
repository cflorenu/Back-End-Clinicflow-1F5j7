-- Para una base que YA tiene datos: agrega solo el menu Signos Vitales para ADMIN.
-- Se puede ejecutar mas de una vez.
INSERT INTO menu (id_menu, name, icon, url)
SELECT COALESCE(MAX(id_menu), 0) + 1, 'Signos Vitales', 'favorite', '/pages/signos' FROM menu
HAVING NOT EXISTS (SELECT 1 FROM menu WHERE url = '/pages/signos');

INSERT INTO menu_role (id_menu, id_role)
SELECT m.id_menu, r.id_role FROM menu m, role r
WHERE m.url = '/pages/signos' AND r.name = 'ADMIN'
AND NOT EXISTS (SELECT 1 FROM menu_role mr WHERE mr.id_menu = m.id_menu AND mr.id_role = r.id_role);
