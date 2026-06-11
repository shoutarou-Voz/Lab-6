CREATE DATABASE PolyOE;
GO
USE PolyOE;
GO

IF OBJECT_ID('Favorites', 'U') IS NOT NULL DROP TABLE Favorites;
IF OBJECT_ID('Videos', 'U') IS NOT NULL DROP TABLE Videos;
IF OBJECT_ID('Users', 'U') IS NOT NULL DROP TABLE Users;
GO

CREATE TABLE Users (
    id NVARCHAR(50) PRIMARY KEY,
    password NVARCHAR(255) NOT NULL,
    fullname NVARCHAR(100),
    email NVARCHAR(100),
    admin BIT DEFAULT 0
);

CREATE TABLE Videos (
    id NVARCHAR(50) PRIMARY KEY,
    title NVARCHAR(200),
    poster NVARCHAR(500),
    description NVARCHAR(MAX),
    views INT DEFAULT 0,
    active BIT DEFAULT 1
);

CREATE TABLE Favorites (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    UserId NVARCHAR(50) NOT NULL,
    VideoId NVARCHAR(50) NOT NULL,
    likeDate DATE DEFAULT GETDATE(),
    CONSTRAINT FK_Favorites_Users FOREIGN KEY (UserId) REFERENCES Users(id) ON DELETE NO ACTION,
    CONSTRAINT FK_Favorites_Videos FOREIGN KEY (VideoId) REFERENCES Videos(id) ON DELETE NO ACTION,
    CONSTRAINT UQ_Favorites_User_Video UNIQUE (UserId, VideoId)
);
GO

CREATE OR ALTER PROC spFavoriteByYear (@year INT)
AS
BEGIN
    SET NOCOUNT ON;

    SELECT
        v.title AS groupName,
        COUNT(f.id) AS likes,
        MAX(f.likeDate) AS newest,
        MIN(f.likeDate) AS oldest
    FROM Favorites f
    JOIN Videos v ON v.id = f.VideoId
    WHERE YEAR(f.likeDate) = @year
    GROUP BY v.title
    ORDER BY COUNT(f.id) DESC, v.title;
END;
GO

INSERT INTO Users (id, password, fullname, email, admin) VALUES
('user1', '123', N'Nguyễn Văn A', 'a@example.com', 0),
('user2', '123', N'Trần Thị B', 'b@example.com', 0),
('user3', '123', N'Lê Văn C', 'c@example.com', 0),
('user4', '123', N'Phạm Thị D', 'd@example.com', 0),
('admin', 'admin', N'Administrator', 'admin@example.com', 1);

INSERT INTO Videos (id, title, poster, description, views, active) VALUES
('V01', N'Hài kịch số 1', 'https://picsum.photos/seed/v01/300/180', N'Video hài hước nhẹ nhàng, dễ xem.', 100, 1),
('V02', N'Phim hành động đỉnh cao', 'https://picsum.photos/seed/v02/300/180', N'Cảnh quay mãn nhãn, nhịp phim nhanh.', 200, 1),
('V03', N'Nhạc trẻ dance', 'https://picsum.photos/seed/v03/300/180', N'MV sôi động, phù hợp xem giải trí.', 150, 1),
('V04', N'Ký sự đời sống', 'https://picsum.photos/seed/v04/300/180', N'Nội dung gần gũi, nhẹ nhàng.', 88, 1),
('V05', N'Giải trí tổng hợp', 'https://picsum.photos/seed/v05/300/180', N'Thư giãn sau giờ học.', 320, 1),
('V06', N'Nhạc acoustic', 'https://picsum.photos/seed/v06/300/180', N'Không gian êm dịu, thư thái.', 64, 1),
('V07', N'Thử thách vui nhộn', 'https://picsum.photos/seed/v07/300/180', N'Video chơi thử thách cùng bạn bè.', 170, 1),
('V08', N'Phim ngắn cảm động', 'https://picsum.photos/seed/v08/300/180', N'Câu chuyện ngắn, ý nghĩa.', 98, 0);

INSERT INTO Favorites (UserId, VideoId, likeDate) VALUES
('user1', 'V01', '2023-01-15'),
('user1', 'V02', '2023-02-20'),
('user1', 'V05', '2024-04-11'),
('user2', 'V01', '2023-03-10'),
('user2', 'V03', '2023-03-18'),
('user2', 'V06', '2024-01-05'),
('user3', 'V02', '2023-06-22'),
('user3', 'V04', '2024-02-08'),
('user3', 'V05', '2024-02-12'),
('user4', 'V03', '2023-07-19'),
('user4', 'V07', '2024-03-02'),
('admin', 'V02', '2024-01-10'),
('admin', 'V05', '2024-05-09'),
('admin', 'V07', '2024-05-25'),
('user1', 'V07', '2024-05-28');
