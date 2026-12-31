-- Datos iniciales para una base NUEVA (system_hospital).
-- Ejecutar despues de iniciar el backend, que crea las tablas.
-- Usuarios: mitotest21@gmail.com (ADMIN, DBA) y mitocode21@gmail.com (USER). Clave: 123

INSERT INTO role (id_role, name, description) VALUES
(1, 'ADMIN', 'Administrador'),
(2, 'USER', 'Usuario'),
(3, 'DBA', 'Admin de bd');
SELECT setval(pg_get_serial_sequence('role', 'id_role'), 3);

INSERT INTO user_data (id_user, username, password, enabled) VALUES
(1, 'mitotest21@gmail.com', '$2a$10$ju20i95JTDkRa7Sua63JWOChSBc0MNFtG/6Sps2ahFFqN.HCCUMW.', true),
(2, 'mitocode21@gmail.com', '$2a$10$ju20i95JTDkRa7Sua63JWOChSBc0MNFtG/6Sps2ahFFqN.HCCUMW.', true);

INSERT INTO user_role (id_user, id_role) VALUES (1, 1), (1, 3), (2, 2);

INSERT INTO menu (id_menu, name, icon, url) VALUES
(1, 'Dashboard', 'home', '/pages/dashboard'),
(2, 'Search', 'search', '/pages/search'),
(3, 'Consult Wizard', 'view_carousel', '/pages/consult-wizard'),
(4, 'Specialties', 'star_rate', '/pages/specialty'),
(5, 'Medics', 'healing', '/pages/medic'),
(6, 'Exams', 'assignment', '/pages/exam'),
(7, 'Patients', 'accessibility', '/pages/patient'),
(8, 'Reports', 'assessment', '/pages/report'),
(9, 'Roles', 'group', '/pages/role'),
(10, 'Signos Vitales', 'favorite', '/pages/signos');

INSERT INTO menu_role (id_menu, id_role) SELECT id_menu, 1 FROM menu;
INSERT INTO menu_role (id_menu, id_role) VALUES (1, 2), (3, 2), (4, 2);

-- Funcion que usa la pantalla Reports
CREATE OR REPLACE FUNCTION fn_list () 
 RETURNS TABLE (
 quantity INT,
 consultdate TEXT
) 
AS $$
DECLARE 
    var_r record;
BEGIN
FOR var_r IN(
	select (count(*)::int) as quantity, to_char(c.consult_date, 'dd/MM/yyyy') as consultdate from consult c 
	group by to_char(c.consult_date, 'dd/MM/yyyy') order by to_char(c.consult_date, 'dd/MM/yyyy') asc 
	)  
 LOOP
        quantity := var_r.quantity; 
 		consultdate := var_r.consultdate;
        RETURN NEXT;
 END LOOP;
END; $$ 
LANGUAGE 'plpgsql';
