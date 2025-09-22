-- Tabela para os apostadores
CREATE TABLE apostador (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    data_nascimento DATE NOT NULL,
    nivel_risco VARCHAR(50) NOT NULL
);

-- Tabela para as apostas
CREATE TABLE aposta (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    valor NUMERIC(19, 2) NOT NULL,
    data_hora TIMESTAMP NOT NULL,
    resultado VARCHAR(50) NOT NULL,
    apostador_id BIGINT NOT NULL,
    CONSTRAINT fk_apostador FOREIGN KEY (apostador_id) REFERENCES apostador(id)
);

-- Tabela para recursos de apoio
CREATE TABLE recurso_apoio (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    descricao TEXT,
    link VARCHAR(255),
    telefone VARCHAR(20)
);

-- Inserindo alguns recursos de apoio iniciais
INSERT INTO recurso_apoio (titulo, descricao, link, telefone) VALUES
('Jogadores Anônimos do Brasil', 'Irmandade de pessoas que compartilham suas experiências, forças e esperanças, a fim de resolver seu problema comum e ajudar outros a se recuperarem do problema de jogo.', 'https://www.jogadoresanonimos.org.br/', NULL),
('Centro de Valorização da Vida (CVV)', 'Oferece apoio emocional e prevenção do suicídio, atendendo voluntária e gratuitamente todas as pessoas que querem e precisam conversar, sob total sigilo por telefone, email e chat 24 horas todos os dias.', 'https://www.cvv.org.br/', '188');
