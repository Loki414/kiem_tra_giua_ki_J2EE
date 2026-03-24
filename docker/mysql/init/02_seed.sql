INSERT IGNORE INTO role (name) VALUES
    ('ADMIN'),
    ('PATIENT');

INSERT IGNORE INTO patient (username, password, email) VALUES
    ('admin', '123456', 'admin@clinic.local'),
    ('patient1', '123456', 'patient1@clinic.local');

INSERT IGNORE INTO patient_role (patient_id, role_id)
SELECT p.id, r.role_id
FROM patient p
JOIN role r ON r.name = 'ADMIN'
WHERE p.username = 'admin';

INSERT IGNORE INTO patient_role (patient_id, role_id)
SELECT p.id, r.role_id
FROM patient p
JOIN role r ON r.name = 'PATIENT'
WHERE p.username = 'patient1';

INSERT INTO department (name) VALUES
    ('Khoa Noi tong hop'),
    ('Khoa Tim mach'),
    ('Khoa Da lieu'),
    ('Khoa Nhi');

INSERT INTO doctor (name, image, specialty, department_id) VALUES
    ('BS. Nguyen Van An', 'https://images.unsplash.com/photo-1612276529731-4b21494e6d71?auto=format&fit=crop&w=600&q=80', 'Noi khoa', 1),
    ('BS. Tran Thi Bich', 'https://images.unsplash.com/photo-1559839734-2b71ea197ec2?auto=format&fit=crop&w=600&q=80', 'Tim mach', 2),
    ('BS. Le Hoang Duc', 'https://images.unsplash.com/photo-1537368910025-700350fe46c7?auto=format&fit=crop&w=600&q=80', 'Da lieu', 3),
    ('BS. Pham Ngoc Huyen', 'https://images.unsplash.com/photo-1594824475317-2f22b13a3f84?auto=format&fit=crop&w=600&q=80', 'Nhi khoa', 4),
    ('BS. Do Minh Khoa', 'https://images.unsplash.com/photo-1612531386530-97286d97c2d2?auto=format&fit=crop&w=600&q=80', 'Noi soi tieu hoa', 1),
    ('BS. Vu Thanh Tam', 'https://images.unsplash.com/photo-1582750433449-648ed127bb54?auto=format&fit=crop&w=600&q=80', 'Chan doan hinh anh', 1),
    ('BS. Hoang Gia Bao', 'https://images.unsplash.com/photo-1622253692010-333f2da6031d?auto=format&fit=crop&w=600&q=80', 'Tim mach can thiep', 2),
    ('BS. Nguyen Thanh Thao', 'https://images.unsplash.com/photo-1651008376811-b90baee60c1f?auto=format&fit=crop&w=600&q=80', 'Nhi ho hap', 4),
    ('BS. Truong Quoc Viet', 'https://images.unsplash.com/photo-1622902046580-2b47f47f5471?auto=format&fit=crop&w=600&q=80', 'Da lieu tham my', 3),
    ('BS. Phan Thu Ha', 'https://images.unsplash.com/photo-1551601651-2a8555f1a136?auto=format&fit=crop&w=600&q=80', 'Noi tiet', 1),
    ('BS. Dang Minh Tu', 'https://images.unsplash.com/photo-1618498082410-b4aa22193b38?auto=format&fit=crop&w=600&q=80', 'Nhi tieu hoa', 4);
