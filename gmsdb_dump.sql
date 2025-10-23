-- MySQL dump 10.13  Distrib 8.0.28, for Win64 (x86_64)
--
-- Host: localhost    Database: gms
-- ------------------------------------------------------
-- Server version	8.0.28

-- Use to create database or reset database 
drop database if exists `gms`;
create database gms;
use gms;

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `member`
--

DROP TABLE IF EXISTS `member`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `member` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `SSID` varchar(12) NOT NULL,
  `name` varchar(255) NOT NULL,
  `gender` varchar(10) NOT NULL,
  `phoneNum` varchar(11) NOT NULL,
  `email` varchar(255),
  `address` varchar(255) NOT NULL,
  `amountPay` int DEFAULT NULL,
  `memberType` varchar(255) DEFAULT NULL,
  `dateRegister` date NOT NULL,
  `trainer` varchar(255) DEFAULT NULL,
  `payDate` date DEFAULT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `member`
--

LOCK TABLES `member` WRITE;
/*!40000 ALTER TABLE `member` DISABLE KEYS */;
INSERT INTO `member` VALUES (1,'000000000001','Viet Tran','Male','0919342155','viettran@gmail.com','HCM city',810000,'Season','2022-04-22','trainer 1','2022-04-22');
INSERT INTO `member` VALUES (2,'000000000002','Quy Minh','Male','0123737282','quyminh@gmail.com','HCM city',920000,'Season','2022-04-22','trainer 2','2022-04-23');
INSERT INTO `member` VALUES (3,'000000000003','Van Tran','Male','0941615147','vantran@gmail.com','Dong Nai province',3450000,'Year','2022-04-21','trainer 1',NULL);
INSERT INTO `member` VALUES (4,'000000000004','Tuyen Duong','Female','0838147989','tuyenduong@gmail.com','Vinhomes Grandpark',266000,'Month','2022-04-23','none',NULL);
INSERT INTO `member` VALUES (5,'000000000005','Thanh Zan','Female','0862854680','thanhzan@gmail.com','D3/494/3b.Vuon Thom St, Binh Loi town, Binh Chanh district, HCM city',266000,'Month','2022-04-23','none',NULL);
INSERT INTO `member` VALUES (6,'000000000006','Ho Minh Tien','Female','0774740361','minhtien@gmail.com','LA',332500,'Month','2022-04-23','trainer 2',NULL);
/*!40000 ALTER TABLE `member` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payment`
--

DROP TABLE IF EXISTS `payment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payment` (
  `ID` int NOT NULL,
  `memberName` varchar(255) DEFAULT NULL,
  `memberType` varchar(255) DEFAULT NULL,
  `amountPay` int DEFAULT NULL,
  `paymentDate` date DEFAULT NULL,
  `dueDate` date DEFAULT NULL,
  `dayRemaining` varchar(255) DEFAULT NULL,
  `status` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`ID`),
  UNIQUE KEY `ID` (`ID`,`memberName`,`memberType`,`amountPay`,`paymentDate`,`dueDate`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payment`
--

LOCK TABLES `payment` WRITE;
/*!40000 ALTER TABLE `payment` DISABLE KEYS */;
INSERT INTO `payment` VALUES (1,'Viet Tran','Season',810000,'2022-04-22','2025-01-22','29 Days','Paid');
INSERT INTO `payment` VALUES (2,'Quy Minh','Season',920000,'2022-04-23','2025-01-25','30 Days','Paid');
INSERT INTO `payment` VALUES (3,'Van Tran','Year',3450000,NULL,NULL,'0 Days','Not Paid');
INSERT INTO `payment` VALUES (4,'Tuyen Duong','Month',2660000,NULL,NULL,'0 Days','Not Paid');
INSERT INTO `payment` VALUES (5,'Thanh Zan','Month',266000,NULL,NULL,'0 Days','Not Paid');
INSERT INTO `payment` VALUES (6,'Ho Minh Tien','Month',332500,NULL,NULL,'0 Days','Not Paid');
/*!40000 ALTER TABLE `payment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `trainer`
--

DROP TABLE IF EXISTS `trainer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `trainer` (
  `ID` int DEFAULT NULL,
  `SSID` varchar(12) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `age` varchar(3) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `joinDate` date DEFAULT NULL,
  `mobile` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `trainer`
--

LOCK TABLES `trainer` WRITE;
/*!40000 ALTER TABLE `trainer` DISABLE KEYS */;
INSERT INTO `trainer` VALUES (1,'000000000011','trainer 1','25','456 Le Duan Street, Hai Ba Trung Ward, Hanoi','2022-04-15','0138541254');
INSERT INTO `trainer` VALUES (2,'000000000012','trainer 2','30','789 Tran Hung Dao Street, An Hai Dong Ward, Son Tra District, Da Nang','2022-04-21','0400651547');
INSERT INTO `trainer` VALUES (3,'000000000013','trainer 3','20','23 Nguyen Thi Minh Khai Street, Ward 6, District 3, HCM City','2022-04-21','0919651547');
/*!40000 ALTER TABLE `trainer` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

--
-- Table structure for table `product`
--

DROP TABLE IF EXISTS `product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `product` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL,
  `price` int NOT NULL,
  `number` int NOT NULL,
  `type` varchar(255) NOT NULL,
  `company` varchar(255) NOT NULL,
  `address` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `dateManu` date NOT NULL,
  `dateExpire` date,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product`
--

LOCK TABLES `product` WRITE;
/*!40000 ALTER TABLE `product` DISABLE KEYS */;
INSERT INTO `product` VALUES (1,'Applied Nutition ABE Pump','1000000',20,'supplement','company 1','123 Maple Street, Apt 4B, Springfield, IL 62704, United States','company1@gmail.com','2024-12-22','2025-12-22');
INSERT INTO `product` VALUES (2,'Jump rope','200000',30,'equipment','company 2','456 Oak Avenue, Suite 12, Rivertown, TX 75001, United States','company2@gmail.com','2024-12-22','2099-12-31');
INSERT INTO `product` VALUES (3,'5kg dumpbell','300000',25,'equipment','company 2','78 Nguyen Hue Street, District 1, Ho Chi Minh City, Vietnam','company2@gmail.com','2024-12-22','2099-12-31');
INSERT INTO `product` VALUES (4,'Gloves','25000',50,'clothes','company 3','23 Tran Hung Dao Street, Hai Ba Trung District, Hanoi, Vietnam','company3@gmail.com','2024-12-22','2099-12-31');
/*!40000 ALTER TABLE `product` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sales`
--

DROP TABLE IF EXISTS `sales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales` (
  `ID` int NOT NULL AUTO_INCREMENT,
  `productID` int NOT NULL,
  `name` varchar(255) NOT NULL,
  `price` int NOT NULL,
  `totalSell` int NOT NULL,
  `dateSell` date NOT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales`
--

LOCK TABLES `sales` WRITE;
/*!40000 ALTER TABLE `sales` DISABLE KEYS */;
INSERT INTO `sales` VALUES (1,4,'Gloves',25000,200000,'2024-12-01');
INSERT INTO `sales` VALUES (2,3,'Jump rope',200000,200000,'2024-12-10');
INSERT INTO `sales` VALUES (3,3,'Jump rope',200000,1000000,'2024-12-11');
/*!40000 ALTER TABLE `sales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payStatus`
--

DROP TABLE IF EXISTS `payStatus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payStatus`(
	`ID` int NOT NULL AUTO_INCREMENT,
    `payID` int NOT NULL,
    `memberName` varchar(255),
    `amountPay` int NOT NULL,
    `payDate` date NOT NULL,
    PRIMARY KEY (`ID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payStatus`
--

LOCK TABLES `payStatus` WRITE;
/*!40000 ALTER TABLE `payStatus` DISABLE KEYS */;
INSERT INTO `payStatus` VALUES (1,1,'Viet Tran','810000','2024-04-22');
INSERT INTO `payStatus` VALUES (2,2,'Quy Minh','920000','2023-04-23');
/*!40000 ALTER TABLE `payStatus` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `account`
--

DROP TABLE IF EXISTS `account`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `account`(
	`username` VARCHAR(255) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    PRIMARY KEY (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `account`
--

LOCK TABLES `account` WRITE;
/*!40000 ALTER TABLE `account` DISABLE KEYS */;
INSERT INTO `account` VALUES ('admin','admin');
INSERT INTO `account` VALUES ('absolute_admin','absolute_admin');
/*!40000 ALTER TABLE `account` ENABLE KEYS */;
UNLOCK TABLES;