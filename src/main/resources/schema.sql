-- 備品管理テーブル
CREATE TABLE items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    stock INT NOT NULL DEFAULT 0,
    location VARCHAR(50) NOT NULL,
    note VARCHAR(300),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP 
);

-- 入出庫管理テーブル
CREATE TABLE stock_histories (
	id INT PRIMARY KEY AUTO_INCREMENT,
    item_id INT NOT NULL,
    change_type varchar(10) NOT NULL,
    quantity INT NOT NULL,
    reason varchar(100),
    operated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (item_id) REFERENCES items(id) ON DELETE CASCADE
);

-- 動作確認用の初期データ投入（備品3件・履歴4件）
INSERT INTO items (name, stock, location, note) VALUES
    ('A4コピー用紙(500枚)', 10, '倉庫A-1', '通常在庫は5冊以上を維持'),
    ('ホワイトボードマーカー (黒)', 2, '3Fキャビネット', '在庫少アラート確認用'),
    ('HDMIケーブル (2m)', 5, '会議室棚', '貸出時は担当者名を記入');

INSERT INTO stock_histories (item_id, change_type, quantity, reason) VALUES
    (1, '入庫', 15, '初期購入'),
    (1, '出庫', 5, '2Fプリンター補充(担当:佐藤)'),
    (2, '入庫', 5, '初期購入'),
    (2, '出庫', 3, '講義室A・Bへ配置')[cite: 4];