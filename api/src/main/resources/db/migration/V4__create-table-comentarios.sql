CREATE TABLE IF NOT EXISTS comentarios(
    id BIGINT AUTO_INCREMENT,
    mensaje VARCHAR(350) NOT NULL,
    ticket_id  BIGINT NOT NULL,
    fecha_creacion DATE NOT NULL,
    autor_id BIGINT NOT NULL,
    solucion BOOLEAN NOT NULL,
    PRIMARY KEY(id),
    FOREIGN KEY(ticket_id) REFERENCES tickets(id),
    FOREIGN KEY(autor_id) REFERENCES usuarios(id)
)ENGINE=InnoDB DEFAULT CHARSET=UTF8;