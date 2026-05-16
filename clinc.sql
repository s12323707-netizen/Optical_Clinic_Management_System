-- MySQL dump 10.13  Distrib 8.0.45, for Win64 (x86_64)
--
-- Host: 164.92.253.36    Database: optometry_clinic_management
-- ------------------------------------------------------
-- Server version	8.0.45-0ubuntu0.24.04.1

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `Appointment`
--

DROP TABLE IF EXISTS `Appointment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Appointment` (
  `AppointmentID` int NOT NULL AUTO_INCREMENT,
  `PatientID` int DEFAULT NULL,
  `EmployeeID` int DEFAULT NULL,
  `Date` date DEFAULT NULL,
  `Time` time DEFAULT NULL,
  `Status` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`AppointmentID`),
  KEY `PatientID` (`PatientID`),
  KEY `EmployeeID` (`EmployeeID`),
  CONSTRAINT `Appointment_ibfk_1` FOREIGN KEY (`PatientID`) REFERENCES `Patient` (`PatientID`),
  CONSTRAINT `Appointment_ibfk_2` FOREIGN KEY (`EmployeeID`) REFERENCES `Employee` (`EmployeeID`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Appointment`
--

LOCK TABLES `Appointment` WRITE;
/*!40000 ALTER TABLE `Appointment` DISABLE KEYS */;
INSERT INTO `Appointment` VALUES (1,1,1,'2026-04-10','09:00:00','Confirmed'),(2,1,1,'2026-05-15','10:30:00','Scheduled'),(3,1,1,'2026-05-15','10:30:00','Scheduled'),(4,1,1,'2026-05-15','10:30:00','Scheduled');
/*!40000 ALTER TABLE `Appointment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Employee`
--

DROP TABLE IF EXISTS `Employee`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Employee` (
  `EmployeeID` int NOT NULL AUTO_INCREMENT,
  `FullName` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `Position` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `Phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `Salary` decimal(10,2) DEFAULT NULL,
  `HireDate` date DEFAULT NULL,
  `SupervisorID` int DEFAULT NULL,
  PRIMARY KEY (`EmployeeID`),
  KEY `SupervisorID` (`SupervisorID`),
  CONSTRAINT `Employee_ibfk_1` FOREIGN KEY (`SupervisorID`) REFERENCES `Employee` (`EmployeeID`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Employee`
--

LOCK TABLES `Employee` WRITE;
/*!40000 ALTER TABLE `Employee` DISABLE KEYS */;
INSERT INTO `Employee` VALUES (1,'Dr. Ahmad Ali','Optometrist','0599000111',1750.00,'2023-01-01',NULL),(2,'Dr. Ahmad Ali','Optometrist','0599000111',1500.00,'2023-01-01',NULL),(3,'Dr. Ahmad Ali','Optometrist','0599000111',1500.00,'2023-01-01',NULL),(4,'Dr. Ahmad Ali','Optometrist','0599000111',1500.00,'2023-01-01',NULL),(5,'Dr.rami','Optometrist','0599005111',1600.00,'2023-02-01',NULL);
/*!40000 ALTER TABLE `Employee` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `EyeTest`
--

DROP TABLE IF EXISTS `EyeTest`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `EyeTest` (
  `TestID` int NOT NULL AUTO_INCREMENT,
  `PatientID` int DEFAULT NULL,
  `EmployeeID` int DEFAULT NULL,
  `Date` date DEFAULT NULL,
  `RightEyeResult` text COLLATE utf8mb4_unicode_ci,
  `LeftEyeResult` text COLLATE utf8mb4_unicode_ci,
  `Diagnosis` text COLLATE utf8mb4_unicode_ci,
  `Notes` text COLLATE utf8mb4_unicode_ci,
  PRIMARY KEY (`TestID`),
  KEY `PatientID` (`PatientID`),
  KEY `EmployeeID` (`EmployeeID`),
  CONSTRAINT `EyeTest_ibfk_1` FOREIGN KEY (`PatientID`) REFERENCES `Patient` (`PatientID`),
  CONSTRAINT `EyeTest_ibfk_2` FOREIGN KEY (`EmployeeID`) REFERENCES `Employee` (`EmployeeID`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `EyeTest`
--

LOCK TABLES `EyeTest` WRITE;
/*!40000 ALTER TABLE `EyeTest` DISABLE KEYS */;
INSERT INTO `EyeTest` VALUES (1,1,1,'2026-05-12','R: -1.50','L: -1.25','Myopia',NULL),(2,1,1,'2026-05-12','R: -1.50','L: -1.25','Myopia',NULL),(3,1,1,'2026-05-12','R: -1.50','L: -1.25','Myopia',NULL),(4,1,1,'2026-05-12','R: -1.50','L: -1.25','Myopia',NULL),(5,1,2,'2026-05-12','3.5','3.4','optical',NULL),(6,5,1,'2026-05-13','6','5.5','diseass',NULL),(7,6,1,'2026-05-13','6','5.5','disseas',NULL),(8,1,1,'2026-05-15','1.5SPH','2.5SPH','Myopia with ast',NULL);
/*!40000 ALTER TABLE `EyeTest` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Invoice`
--

DROP TABLE IF EXISTS `Invoice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Invoice` (
  `InvoiceID` int NOT NULL AUTO_INCREMENT,
  `OrderID` int DEFAULT NULL,
  `Amount` decimal(10,2) DEFAULT NULL,
  `Discount` decimal(10,2) DEFAULT NULL,
  `Total` decimal(10,2) DEFAULT NULL,
  `PaymentStatus` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`InvoiceID`),
  UNIQUE KEY `OrderID` (`OrderID`),
  CONSTRAINT `Invoice_ibfk_1` FOREIGN KEY (`OrderID`) REFERENCES `Orders` (`OrderID`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Invoice`
--

LOCK TABLES `Invoice` WRITE;
/*!40000 ALTER TABLE `Invoice` DISABLE KEYS */;
INSERT INTO `Invoice` VALUES (1,1,100.00,NULL,100.00,'Unpaid'),(6,2,150.00,10.00,140.00,'Partial'),(11,3,400.00,200.00,200.00,'Partial'),(13,4,400.00,200.00,200.00,'Paid'),(17,5,233.00,80.00,153.00,'Paid'),(22,6,500.00,50.00,450.00,'Paid'),(23,9,500.00,50.00,450.00,'Partial');
/*!40000 ALTER TABLE `Invoice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `OrderItem`
--

DROP TABLE IF EXISTS `OrderItem`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `OrderItem` (
  `OrderItemID` int NOT NULL AUTO_INCREMENT,
  `OrderID` int DEFAULT NULL,
  `ProductID` int DEFAULT NULL,
  `Quantity` int DEFAULT NULL,
  `UnitPrice` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`OrderItemID`),
  KEY `OrderID` (`OrderID`),
  KEY `ProductID` (`ProductID`),
  CONSTRAINT `OrderItem_ibfk_1` FOREIGN KEY (`OrderID`) REFERENCES `Orders` (`OrderID`),
  CONSTRAINT `OrderItem_ibfk_2` FOREIGN KEY (`ProductID`) REFERENCES `Product` (`ProductID`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `OrderItem`
--

LOCK TABLES `OrderItem` WRITE;
/*!40000 ALTER TABLE `OrderItem` DISABLE KEYS */;
INSERT INTO `OrderItem` VALUES (1,1,1,1,100.00),(2,1,2,2,25.00),(3,1,1,1,100.00),(4,1,2,2,25.00),(5,3,1,1,100.00),(6,2,2,2,25.00);
/*!40000 ALTER TABLE `OrderItem` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Orders`
--

DROP TABLE IF EXISTS `Orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Orders` (
  `OrderID` int NOT NULL AUTO_INCREMENT,
  `PatientID` int DEFAULT NULL,
  `TestID` int DEFAULT NULL,
  `OrderDate` date DEFAULT NULL,
  `Status` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `TotalPrice` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`OrderID`),
  KEY `PatientID` (`PatientID`),
  KEY `TestID` (`TestID`),
  CONSTRAINT `Orders_ibfk_1` FOREIGN KEY (`PatientID`) REFERENCES `Patient` (`PatientID`),
  CONSTRAINT `Orders_ibfk_2` FOREIGN KEY (`TestID`) REFERENCES `EyeTest` (`TestID`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Orders`
--

LOCK TABLES `Orders` WRITE;
/*!40000 ALTER TABLE `Orders` DISABLE KEYS */;
INSERT INTO `Orders` VALUES (1,1,NULL,'2026-05-12',NULL,100.00),(2,1,1,'2026-05-12','Pending',150.00),(3,1,1,'2026-05-12','Pending',150.00),(4,1,1,'2026-05-12','Pending',150.00),(5,2,1,NULL,NULL,NULL),(6,1,2,NULL,NULL,NULL),(7,3,3,NULL,NULL,NULL),(8,4,4,NULL,NULL,NULL),(9,5,5,NULL,NULL,NULL);
/*!40000 ALTER TABLE `Orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Patient`
--

DROP TABLE IF EXISTS `Patient`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Patient` (
  `PatientID` int NOT NULL AUTO_INCREMENT,
  `FullName` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `BirthDate` date DEFAULT NULL,
  `Gender` enum('Male','Female') COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `Phone` varchar(20) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `Address` text COLLATE utf8mb4_unicode_ci,
  PRIMARY KEY (`PatientID`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Patient`
--

LOCK TABLES `Patient` WRITE;
/*!40000 ALTER TABLE `Patient` DISABLE KEYS */;
INSERT INTO `Patient` VALUES (1,'Layla Khaled','1995-05-12','Female','0595123456','Nablus'),(2,'Layla Khaled','1995-05-12','Female','0595123456','Nablus'),(3,'Layla Khaled','1995-05-12','Female','0595123456','Nablus'),(4,'Layla Khaled','1995-05-12','Female','0595123456','Nablus'),(5,'noor','1995-05-12','Female','0595123456','Quds'),(6,'Baraa','1995-05-12','Female','0595123456','Nablus');
/*!40000 ALTER TABLE `Patient` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Payment`
--

DROP TABLE IF EXISTS `Payment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Payment` (
  `PaymentID` int NOT NULL AUTO_INCREMENT,
  `InvoiceID` int DEFAULT NULL,
  `PaymentDate` date DEFAULT NULL,
  `AmountPaid` decimal(10,2) DEFAULT NULL,
  `PaymentMethod` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`PaymentID`),
  KEY `InvoiceID` (`InvoiceID`),
  CONSTRAINT `Payment_ibfk_1` FOREIGN KEY (`InvoiceID`) REFERENCES `Invoice` (`InvoiceID`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Payment`
--

LOCK TABLES `Payment` WRITE;
/*!40000 ALTER TABLE `Payment` DISABLE KEYS */;
INSERT INTO `Payment` VALUES (1,1,'2026-05-12',50.00,'Cash'),(2,11,'2026-05-12',100.00,'Insurance'),(3,13,'2026-05-12',200.00,'Visa/MasterCard'),(4,17,'2026-05-12',153.00,'Cash'),(5,22,'2026-05-13',450.00,'Cash'),(6,23,'2026-05-15',400.00,'Visa/MasterCard');
/*!40000 ALTER TABLE `Payment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Prescription`
--

DROP TABLE IF EXISTS `Prescription`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Prescription` (
  `PrescriptionID` int NOT NULL AUTO_INCREMENT,
  `TestID` int DEFAULT NULL,
  `RightSphere` decimal(5,2) DEFAULT NULL,
  `RightCylinder` decimal(5,2) DEFAULT NULL,
  `RightAxis` int DEFAULT NULL,
  `LeftSphere` decimal(5,2) DEFAULT NULL,
  `LeftCylinder` decimal(5,2) DEFAULT NULL,
  `LeftAxis` int DEFAULT NULL,
  `Notes` text COLLATE utf8mb4_unicode_ci,
  PRIMARY KEY (`PrescriptionID`),
  UNIQUE KEY `TestID` (`TestID`),
  CONSTRAINT `Prescription_ibfk_1` FOREIGN KEY (`TestID`) REFERENCES `EyeTest` (`TestID`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Prescription`
--

LOCK TABLES `Prescription` WRITE;
/*!40000 ALTER TABLE `Prescription` DISABLE KEYS */;
INSERT INTO `Prescription` VALUES (1,1,-1.50,NULL,NULL,-1.25,NULL,NULL,'Blue-cut lenses'),(2,2,-1.50,-0.50,90,-1.25,-0.25,180,'Anti-reflective coating'),(3,3,-1.50,-0.50,90,-1.25,-0.25,180,'Anti-reflective coating'),(6,4,-1.50,-0.50,90,-1.25,-0.25,180,'Anti-reflective coating'),(7,5,3.50,3.40,90,2.50,2.40,180,'must wear glasses'),(8,6,5.50,4.50,90,5.50,3.50,180,'should wear glass'),(9,7,5.50,3.50,80,4.50,3.50,180,'should wear glass'),(10,8,3.40,3.50,180,5.50,5.60,90,'anti refletin');
/*!40000 ALTER TABLE `Prescription` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `Product`
--

DROP TABLE IF EXISTS `Product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `Product` (
  `ProductID` int NOT NULL AUTO_INCREMENT,
  `ProductName` varchar(100) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `Category` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `Price` decimal(10,2) DEFAULT NULL,
  `StockQuantity` int DEFAULT NULL,
  `OriginCountry` varchar(50) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`ProductID`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `Product`
--

LOCK TABLES `Product` WRITE;
/*!40000 ALTER TABLE `Product` DISABLE KEYS */;
INSERT INTO `Product` VALUES (1,'Classic Frame','Frames',150.00,6,'Italy'),(2,'Classic Frame','Frames',100.00,20,'Italy'),(3,'Blue-Cut Lens','Lenses',50.00,50,'Germany'),(4,'Classic Frame','Frames',100.00,20,'Italy'),(5,'Blue-Cut Lens','Lenses',50.00,50,'Germany'),(6,'Classic Frame','Frames',100.00,20,'Italy'),(14,'blue lenses','Lenses',200.00,3,NULL);
/*!40000 ALTER TABLE `Product` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-16 18:56:15
