-- 1. Criar a tabela de Hóspedes (Guests)
CREATE TABLE Guests (
                        id SERIAL PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        cpf VARCHAR(14) UNIQUE NOT NULL,
                        phone VARCHAR(20),
                        email VARCHAR(100)
);

-- 2. Criar a tabela de Quartos (Rooms)
CREATE TABLE Rooms (
                       id SERIAL PRIMARY KEY,
                       number INT UNIQUE NOT NULL,
                       type VARCHAR(50) NOT NULL,
                       daily_rate DECIMAL(10, 2) NOT NULL,
                       status VARCHAR(50) DEFAULT 'Available'
);

-- 3. Criar a tabela de Reservas (Reservations)
CREATE TABLE Reservations (
                              id SERIAL PRIMARY KEY,
                              guest_id INT NOT NULL,
                              room_id INT NOT NULL,
                              check_in DATE NOT NULL,
                              check_out DATE,
                              total_amount DECIMAL(10, 2) DEFAULT 0.0,
                              CONSTRAINT fk_guest FOREIGN KEY (guest_id) REFERENCES Guests(id) ON DELETE CASCADE,
                              CONSTRAINT fk_room FOREIGN KEY (room_id) REFERENCES Rooms(id) ON DELETE CASCADE
);

-- Inserir dados iniciais para teste (Opcional, mas ajuda o professor)
INSERT INTO Rooms (number, type, daily_rate, status) VALUES (101, 'Luxury', 150.00, 'Available');
INSERT INTO Guests (name, cpf, phone, email) VALUES ('Paloma', '000.000.000-00', '51999999999', 'paloma@email.com');