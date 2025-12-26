-- Создание таблицы авторов
CREATE TABLE IF NOT EXISTS author (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    biography VARCHAR(2000)
);

-- Создание таблицы книг
CREATE TABLE IF NOT EXISTS book (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author_id BIGINT NOT NULL,
    publication_year INT NOT NULL,
    isbn VARCHAR(17) NOT NULL UNIQUE,
    description VARCHAR(2000),
    genre VARCHAR(100),
    page_count INT NOT NULL,
    publisher VARCHAR(200),
    language VARCHAR(50) DEFAULT 'English',
    price DECIMAL(10, 2),
    FOREIGN KEY (author_id) REFERENCES author(id) ON DELETE CASCADE
);

-- Создание таблицы отзывов
CREATE TABLE IF NOT EXISTS review (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    book_id BIGINT NOT NULL,
    reviewer_name VARCHAR(100) NOT NULL,
    content VARCHAR(2000) NOT NULL,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    review_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (book_id) REFERENCES book(id) ON DELETE CASCADE
);