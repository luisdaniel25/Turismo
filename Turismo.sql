-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: bd_turismo
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `tbl_usuarios`
--

DROP TABLE IF EXISTS `tbl_usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tbl_usuarios` (
  `idusuario` int NOT NULL AUTO_INCREMENT,
  `usuario` varchar(100) NOT NULL,
  `contrasena` varchar(100) NOT NULL,
  PRIMARY KEY (`idusuario`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbl_usuarios`
--

LOCK TABLES `tbl_usuarios` WRITE;
/*!40000 ALTER TABLE `tbl_usuarios` DISABLE KEYS */;
INSERT INTO `tbl_usuarios` VALUES (1,'admin','admin123'),(2,'daniel','pass123'),(3,'maria','qwerty'),(4,'juan','123456'),(5,'sofia','password'),(6,'carlos','test123'),(7,'ana','abc123'),(8,'pedro','contraseña1'),(9,'laura','clave123'),(10,'jose','usuario123');
/*!40000 ALTER TABLE `tbl_usuarios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblagencias`
--

DROP TABLE IF EXISTS `tblagencias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblagencias` (
  `idagencia` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `direccion` varchar(100) NOT NULL,
  `correo` varchar(50) NOT NULL,
  `telefono` varchar(30) NOT NULL,
  `web` varchar(50) DEFAULT NULL,
  `idcompania` int NOT NULL,
  PRIMARY KEY (`idagencia`),
  KEY `idcompania` (`idcompania`),
  CONSTRAINT `tblagencias_ibfk_1` FOREIGN KEY (`idcompania`) REFERENCES `tblcompanias` (`idcompania`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblagencias`
--

LOCK TABLES `tblagencias` WRITE;
/*!40000 ALTER TABLE `tblagencias` DISABLE KEYS */;
INSERT INTO `tblagencias` VALUES (1,'Centro de logistica','AV ferrocarril No. 27-97','magadalena@sena.edu.co','605-423-1521','senacomercial.edu.co',1),(2,'Agencia Norte','Cra 10 No. 12-45','norte@agencia.com','6011111111','www.norte.com',1),(3,'Agencia Sur','Calle 20 No. 15-50','sur@agencia.com','6012222222','www.sur.com',2),(4,'Agencia Oriente','Av 1 No. 30-20','oriente@agencia.com','6013333333','www.oriente.com',3),(5,'Agencia Occidente','Cra 15 No. 40-25','occidente@agencia.com','6014444444','www.occidente.com',4),(6,'Agencia Caribe','Cra 5 No. 55-10','caribe@agencia.com','6055555555','www.caribe.com',5),(7,'Agencia Pacífico','Calle 33 No. 21-22','pacifico@agencia.com','6026666666','www.pacifico.com',6),(8,'Agencia Andina','Cra 44 No. 10-77','andina@agencia.com','6077777777','www.andina.com',7),(9,'Agencia Llanos','Calle 18 No. 8-45','llanos@agencia.com','6088888888','www.llanos.com',8),(10,'Agencia Amazonía','Av 60 No. 25-30','amazonia@agencia.com','6099999999','www.amazonia.com',9);
/*!40000 ALTER TABLE `tblagencias` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblclientes`
--

DROP TABLE IF EXISTS `tblclientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblclientes` (
  `idcliente` int NOT NULL AUTO_INCREMENT,
  `tipodocumento` varchar(5) NOT NULL,
  `documento` int NOT NULL,
  `nombres` varchar(50) NOT NULL,
  `apellidos` varchar(50) NOT NULL,
  `eps` varchar(70) NOT NULL,
  `alergias` varchar(100) NOT NULL,
  `fechanacimiento` date NOT NULL,
  `correo` varchar(50) NOT NULL,
  `estadocivil` varchar(13) NOT NULL,
  `telefono` varchar(30) NOT NULL,
  `direccion` varchar(100) NOT NULL,
  PRIMARY KEY (`idcliente`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblclientes`
--

LOCK TABLES `tblclientes` WRITE;
/*!40000 ALTER TABLE `tblclientes` DISABLE KEYS */;
INSERT INTO `tblclientes` VALUES (1,'CC',3001,'Andrés','Silva','Sura','Ninguna','1990-01-01','andres@cliente.com','Soltero','3201111111','Cra 1 No. 1-1'),(2,'CC',3002,'María','Luna','Nueva EPS','Polen','1991-02-02','maria@cliente.com','Casada','3202222222','Cra 2 No. 2-2'),(3,'CC',3003,'Jorge','Ramírez','Sanitas','Mariscos','1992-03-03','jorge@cliente.com','Soltero','3203333333','Cra 3 No. 3-3'),(4,'CC',3004,'Claudia','Gómez','Compensar','Ninguna','1993-04-04','claudia@cliente.com','Casada','3204444444','Cra 4 No. 4-4'),(5,'CC',3005,'Ricardo','Duarte','Coomeva','Gluten','1994-05-05','ricardo@cliente.com','Soltero','3205555555','Cra 5 No. 5-5'),(6,'CC',3006,'Laura','Patiño','Cafesalud','Ninguna','1995-06-06','laura@cliente.com','Casada','3206666666','Cra 6 No. 6-6'),(7,'CC',3007,'Felipe','Cruz','Medimás','Penicilina','1996-07-07','felipe@cliente.com','Soltero','3207777777','Cra 7 No. 7-7'),(8,'CC',3008,'Carolina','Mora','Famisanar','Ninguna','1997-08-08','carolina@cliente.com','Casada','3208888888','Cra 8 No. 8-8'),(9,'CC',3009,'David','Martínez','Aliansalud','Lácteos','1998-09-09','david@cliente.com','Soltero','3209999999','Cra 9 No. 9-9'),(10,'CC',3010,'Natalia','Jiménez','SaludTotal','Ninguna','1999-10-10','natalia@cliente.com','Casada','3210000000','Cra 10 No. 10-10'),(11,'CC',3001,'Andrés','Silva','Sura','Ninguna','1990-01-01','andres@cliente.com','Soltero','3201111111','Cra 1 No. 1-1'),(12,'CC',3002,'María','Luna','Nueva EPS','Polen','1991-02-02','maria@cliente.com','Casada','3202222222','Cra 2 No. 2-2'),(13,'CC',3003,'Jorge','Ramírez','Sanitas','Mariscos','1992-03-03','jorge@cliente.com','Soltero','3203333333','Cra 3 No. 3-3'),(14,'CC',3004,'Claudia','Gómez','Compensar','Ninguna','1993-04-04','claudia@cliente.com','Casada','3204444444','Cra 4 No. 4-4'),(15,'CC',3005,'Ricardo','Duarte','Coomeva','Gluten','1994-05-05','ricardo@cliente.com','Soltero','3205555555','Cra 5 No. 5-5'),(16,'CC',3006,'Laura','Patiño','Cafesalud','Ninguna','1995-06-06','laura@cliente.com','Casada','3206666666','Cra 6 No. 6-6'),(17,'CC',3007,'Felipe','Cruz','Medimás','Penicilina','1996-07-07','felipe@cliente.com','Soltero','3207777777','Cra 7 No. 7-7'),(18,'CC',3008,'Carolina','Mora','Famisanar','Ninguna','1997-08-08','carolina@cliente.com','Casada','3208888888','Cra 8 No. 8-8'),(19,'CC',3009,'David','Martínez','Aliansalud','Lácteos','1998-09-09','david@cliente.com','Soltero','3209999999','Cra 9 No. 9-9'),(20,'CC',3010,'Natalia','Jiménez','SaludTotal','Ninguna','1999-10-10','natalia@cliente.com','Casada','3210000000','Cra 10 No. 10-10');
/*!40000 ALTER TABLE `tblclientes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblcompanias`
--

DROP TABLE IF EXISTS `tblcompanias`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblcompanias` (
  `idcompania` int NOT NULL AUTO_INCREMENT,
  `razonsocial` varchar(100) NOT NULL,
  `direccion` varchar(100) NOT NULL,
  `correo` varchar(50) NOT NULL,
  `telefono` varchar(30) NOT NULL,
  `fechacreacion` date NOT NULL,
  `web` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`idcompania`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblcompanias`
--

LOCK TABLES `tblcompanias` WRITE;
/*!40000 ALTER TABLE `tblcompanias` DISABLE KEYS */;
INSERT INTO `tblcompanias` VALUES (1,'Samsung','AV libertador No. 55-37','Samsung.co','256-56565','1978-01-11','www.samsung.com'),(2,'Samsung','Av Libertador No. 55-37','samsung@co.com','25656565','1978-01-11','www.samsung.com'),(3,'Apple','Calle 100 No. 12-30','apple@co.com','3102223333','1980-03-15','www.apple.com'),(4,'Sony','Cra 50 No. 20-45','sony@co.com','3154445555','1975-05-22','www.sony.com'),(5,'LG','Av 68 No. 23-67','lg@co.com','6013214321','1982-08-01','www.lg.com'),(6,'Huawei','Cra 7 No. 25-33','huawei@co.com','6017659876','1990-04-20','www.huawei.com'),(7,'Dell','Calle 45 No. 18-50','dell@co.com','6058884444','1995-06-12','www.dell.com'),(8,'HP','Av Caracas No. 72-14','hp@co.com','3125558888','1988-07-30','www.hp.com'),(9,'Lenovo','Cra 30 No. 45-77','lenovo@co.com','6013345566','1999-09-09','www.lenovo.com'),(10,'Microsoft','Av Americas No. 80-10','ms@co.com','3114456677','1981-11-25','www.microsoft.com'),(11,'Intel','Calle 10 No. 22-80','intel@co.com','3002224455','1976-12-12','www.intel.com');
/*!40000 ALTER TABLE `tblcompanias` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblmedios`
--

DROP TABLE IF EXISTS `tblmedios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblmedios` (
  `idmedio` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) NOT NULL,
  `observacion` text,
  `idtipomedio` int NOT NULL,
  PRIMARY KEY (`idmedio`),
  KEY `idtipomedio` (`idtipomedio`),
  CONSTRAINT `tblmedios_ibfk_1` FOREIGN KEY (`idtipomedio`) REFERENCES `tbltipomedios` (`idtipomedio`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblmedios`
--

LOCK TABLES `tblmedios` WRITE;
/*!40000 ALTER TABLE `tblmedios` DISABLE KEYS */;
INSERT INTO `tblmedios` VALUES (1,'Facebook','Red social',1),(2,'Facebook','Red social',1),(3,'Instagram','Fotografías',1),(4,'WhatsApp','Mensajería instantánea',1),(5,'RCN','Canal nacional',2),(6,'Caracol','Canal nacional',2),(7,'W Radio','Emisora nacional',3),(8,'El Tiempo','Diario nacional',4),(9,'El Espectador','Periódico nacional',4),(10,'Correo Gmail','Correo gratuito',5),(11,'App Turismo','Aplicación de viajes',7);
/*!40000 ALTER TABLE `tblmedios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tbloperadores`
--

DROP TABLE IF EXISTS `tbloperadores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tbloperadores` (
  `idoperador` int NOT NULL AUTO_INCREMENT,
  `tipodocumento` varchar(5) NOT NULL,
  `documento` int NOT NULL,
  `nombres` varchar(50) NOT NULL,
  `apellidos` varchar(50) NOT NULL,
  `direccion` varchar(100) NOT NULL,
  `correo` varchar(50) NOT NULL,
  `telefono` varchar(30) NOT NULL,
  `idvehiculo` int NOT NULL,
  PRIMARY KEY (`idoperador`),
  KEY `idvehiculo` (`idvehiculo`),
  CONSTRAINT `tbloperadores_ibfk_1` FOREIGN KEY (`idvehiculo`) REFERENCES `tblvehiculos` (`idvehiculo`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbloperadores`
--

LOCK TABLES `tbloperadores` WRITE;
/*!40000 ALTER TABLE `tbloperadores` DISABLE KEYS */;
INSERT INTO `tbloperadores` VALUES (1,'CC',1001,'Carlos','Pérez','Cra 10 No. 11-22','carlos@operador.com','3001111111',1),(2,'CC',1002,'Ana','Gómez','Cra 20 No. 12-30','ana@operador.com','3002222222',2),(3,'CC',1003,'Luis','Martínez','Cra 30 No. 15-40','luis@operador.com','3003333333',3),(4,'CC',1004,'Marta','Torres','Cra 40 No. 20-50','marta@operador.com','3004444444',4),(5,'CC',1005,'Pedro','Jiménez','Cra 50 No. 25-60','pedro@operador.com','3005555555',5),(6,'CC',1006,'Lucía','Rodríguez','Cra 60 No. 30-70','lucia@operador.com','3006666666',6),(7,'CC',1007,'Juan','López','Cra 70 No. 35-80','juan@operador.com','3007777777',7),(8,'CC',1008,'Laura','Hernández','Cra 80 No. 40-90','laura@operador.com','3008888888',8),(9,'CC',1009,'Diego','Morales','Cra 90 No. 45-100','diego@operador.com','3009999999',9),(10,'CC',1010,'Paula','Rojas','Cra 100 No. 50-110','paula@operador.com','3010000000',10);
/*!40000 ALTER TABLE `tbloperadores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblpaquetes`
--

DROP TABLE IF EXISTS `tblpaquetes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblpaquetes` (
  `codigo` int NOT NULL AUTO_INCREMENT,
  `iddestino` int NOT NULL,
  `idorigen` int NOT NULL,
  `fechaventa` date NOT NULL,
  `fechaejecucion` date NOT NULL,
  `horaventa` time NOT NULL,
  `horasalida` time NOT NULL,
  `observacion` text,
  `idcliente` int NOT NULL,
  `idagencia` int NOT NULL,
  `idoperador` int NOT NULL,
  `idvehiculo` int NOT NULL,
  `idmedio` int NOT NULL,
  PRIMARY KEY (`codigo`),
  KEY `idcliente` (`idcliente`),
  KEY `idagencia` (`idagencia`),
  KEY `idoperador` (`idoperador`),
  KEY `idvehiculo` (`idvehiculo`),
  KEY `idmedio` (`idmedio`),
  CONSTRAINT `tblpaquetes_ibfk_1` FOREIGN KEY (`idcliente`) REFERENCES `tblclientes` (`idcliente`),
  CONSTRAINT `tblpaquetes_ibfk_2` FOREIGN KEY (`idagencia`) REFERENCES `tblagencias` (`idagencia`),
  CONSTRAINT `tblpaquetes_ibfk_3` FOREIGN KEY (`idoperador`) REFERENCES `tbloperadores` (`idoperador`),
  CONSTRAINT `tblpaquetes_ibfk_4` FOREIGN KEY (`idvehiculo`) REFERENCES `tblvehiculos` (`idvehiculo`),
  CONSTRAINT `tblpaquetes_ibfk_5` FOREIGN KEY (`idmedio`) REFERENCES `tblmedios` (`idmedio`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblpaquetes`
--

LOCK TABLES `tblpaquetes` WRITE;
/*!40000 ALTER TABLE `tblpaquetes` DISABLE KEYS */;
INSERT INTO `tblpaquetes` VALUES (1,1,2,'2025-01-01','2025-02-01','10:00:00','15:00:00','Viaje nacional',1,1,1,1,1),(2,2,3,'2025-01-05','2025-02-05','11:00:00','16:00:00','Paquete Caribe',2,2,2,2,2),(3,3,4,'2025-01-10','2025-02-10','09:30:00','14:30:00','Viaje Andes',3,3,3,3,3),(4,4,5,'2025-01-15','2025-02-15','08:45:00','13:45:00','Viaje Cultural',4,4,4,4,4),(5,5,6,'2025-01-20','2025-02-20','12:00:00','18:00:00','Excursión Escolar',5,5,5,5,5),(6,6,7,'2025-01-25','2025-02-25','07:00:00','12:00:00','Viaje Familiar',6,6,6,6,6),(7,7,8,'2025-02-01','2025-03-01','13:00:00','19:00:00','Viaje Marítimo',7,7,7,7,7),(8,8,9,'2025-02-05','2025-03-05','14:00:00','20:00:00','Paquete Internacional',8,8,8,8,8),(9,9,10,'2025-02-10','2025-03-10','15:00:00','21:00:00','Paquete de Lujo',9,9,9,9,9),(10,10,1,'2025-02-15','2025-03-15','16:00:00','22:00:00','Viaje Express',10,10,10,10,10),(11,1,2,'2025-01-01','2025-02-01','10:00:00','15:00:00','Viaje nacional',1,1,1,1,1),(12,2,3,'2025-01-05','2025-02-05','11:00:00','16:00:00','Paquete Caribe',2,2,2,2,2),(13,3,4,'2025-01-10','2025-02-10','09:30:00','14:30:00','Viaje Andes',3,3,3,3,3),(14,4,5,'2025-01-15','2025-02-15','08:45:00','13:45:00','Viaje Cultural',4,4,4,4,4),(15,5,6,'2025-01-20','2025-02-20','12:00:00','18:00:00','Excursión Escolar',5,5,5,5,5),(16,6,7,'2025-01-25','2025-02-25','07:00:00','12:00:00','Viaje Familiar',6,6,6,6,6),(17,7,8,'2025-02-01','2025-03-01','13:00:00','19:00:00','Viaje Marítimo',7,7,7,7,7),(18,8,9,'2025-02-05','2025-03-05','14:00:00','20:00:00','Paquete Internacional',8,8,8,8,8),(19,9,10,'2025-02-10','2025-03-10','15:00:00','21:00:00','Paquete de Lujo',9,9,9,9,9),(20,10,1,'2025-02-15','2025-03-15','16:00:00','22:00:00','Viaje Express',10,10,10,10,10);
/*!40000 ALTER TABLE `tblpaquetes` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblpromotores`
--

DROP TABLE IF EXISTS `tblpromotores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblpromotores` (
  `idpromotor` int NOT NULL AUTO_INCREMENT,
  `tipodocumento` varchar(5) NOT NULL,
  `documento` int NOT NULL,
  `nombres` varchar(50) NOT NULL,
  `apellidos` varchar(50) NOT NULL,
  `direccion` varchar(100) NOT NULL,
  `correopersonal` varchar(50) NOT NULL,
  `correocorp` varchar(50) NOT NULL,
  `fechanacimiento` date NOT NULL,
  `telefono` varchar(30) NOT NULL,
  PRIMARY KEY (`idpromotor`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblpromotores`
--

LOCK TABLES `tblpromotores` WRITE;
/*!40000 ALTER TABLE `tblpromotores` DISABLE KEYS */;
INSERT INTO `tblpromotores` VALUES (1,'CC',2001,'Sofía','García','Calle 1 No. 2-3','sofia@gmail.com','sofia@corp.com','1990-01-01','3111111111'),(2,'CC',2002,'Mateo','Fernández','Calle 4 No. 5-6','mateo@gmail.com','mateo@corp.com','1988-02-02','3222222222'),(3,'CC',2003,'Valentina','Díaz','Calle 7 No. 8-9','vale@gmail.com','vale@corp.com','1995-03-03','3333333333'),(4,'CC',2004,'Sebastián','Ruiz','Calle 10 No. 11-12','sebas@gmail.com','sebas@corp.com','1987-04-04','3444444444'),(5,'CC',2005,'Isabella','Ramírez','Calle 13 No. 14-15','isa@gmail.com','isa@corp.com','1992-05-05','3555555555'),(6,'CC',2006,'Martín','Ortiz','Calle 16 No. 17-18','martin@gmail.com','martin@corp.com','1996-06-06','3666666666'),(7,'CC',2007,'Camila','Castro','Calle 19 No. 20-21','camila@gmail.com','camila@corp.com','1991-07-07','3777777777'),(8,'CC',2008,'Samuel','Gutiérrez','Calle 22 No. 23-24','samuel@gmail.com','samuel@corp.com','1989-08-08','3888888888'),(9,'CC',2009,'Mariana','Mendoza','Calle 25 No. 26-27','mariana@gmail.com','mariana@corp.com','1993-09-09','3999999999'),(10,'CC',2010,'Daniel','Cárdenas','Calle 28 No. 29-30','daniel@gmail.com','daniel@corp.com','1994-10-10','3100000000');
/*!40000 ALTER TABLE `tblpromotores` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tbltipomedios`
--

DROP TABLE IF EXISTS `tbltipomedios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tbltipomedios` (
  `idtipomedio` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) NOT NULL,
  `observacion` text,
  PRIMARY KEY (`idtipomedio`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbltipomedios`
--

LOCK TABLES `tbltipomedios` WRITE;
/*!40000 ALTER TABLE `tbltipomedios` DISABLE KEYS */;
INSERT INTO `tbltipomedios` VALUES (1,'Celular','Digital'),(2,'Celular','Medio digital'),(3,'Televisión','Medio audiovisual'),(4,'Radio','Medio sonoro'),(5,'Prensa','Medio impreso'),(6,'Correo','Correo electrónico'),(7,'Cartelera','Medio físico'),(8,'Aplicación','App móvil'),(9,'Web','Página web'),(10,'Revista','Medio impreso'),(11,'Publicidad','Publicidad exterior');
/*!40000 ALTER TABLE `tbltipomedios` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tbltipotransporte`
--

DROP TABLE IF EXISTS `tbltipotransporte`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tbltipotransporte` (
  `idtipotransporte` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(30) NOT NULL,
  `observacion` text,
  PRIMARY KEY (`idtipotransporte`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tbltipotransporte`
--

LOCK TABLES `tbltipotransporte` WRITE;
/*!40000 ALTER TABLE `tbltipotransporte` DISABLE KEYS */;
INSERT INTO `tbltipotransporte` VALUES (1,'Terrestre',NULL),(2,'Aereo',NULL),(3,'Maritimo',NULL),(4,'Terrestre','Transporte por tierra'),(5,'Aéreo','Transporte por aire'),(6,'Marítimo','Transporte por mar'),(7,'Fluvial','Transporte por río'),(8,'Mixto','Varios medios'),(9,'Ferroviario','Por tren'),(10,'Ciclovía','Medios alternativos'),(11,'Espacial','Transporte aeroespacial'),(12,'Cableado','Teleférico'),(13,'Motorizado','Motos y similares');
/*!40000 ALTER TABLE `tbltipotransporte` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `tblvehiculos`
--

DROP TABLE IF EXISTS `tblvehiculos`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `tblvehiculos` (
  `idvehiculo` int NOT NULL AUTO_INCREMENT,
  `matricula` varchar(7) NOT NULL,
  `marca` varchar(30) NOT NULL,
  `puestos` int NOT NULL,
  `modelo` varchar(30) NOT NULL,
  `numeromotor` varchar(40) NOT NULL,
  `categoria` varchar(15) NOT NULL,
  `idtipotransporte` int NOT NULL,
  PRIMARY KEY (`idvehiculo`),
  KEY `idtipotransporte` (`idtipotransporte`),
  CONSTRAINT `tblvehiculos_ibfk_1` FOREIGN KEY (`idtipotransporte`) REFERENCES `tbltipotransporte` (`idtipotransporte`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `tblvehiculos`
--

LOCK TABLES `tblvehiculos` WRITE;
/*!40000 ALTER TABLE `tblvehiculos` DISABLE KEYS */;
INSERT INTO `tblvehiculos` VALUES (1,'ASFDS53','Boeing',300,'A-70','434364589','Avion',2),(2,'AAA111','Toyota',5,'Corolla','NM12345','Carro',1),(3,'BBB222','Mazda',5,'CX5','NM22345','Camioneta',1),(4,'CCC333','Chevrolet',40,'Bus','NM32345','Bus',1),(5,'DDD444','Honda',2,'CBR','NM42345','Moto',1),(6,'EEE555','Boeing',180,'737','NM52345','Avión',2),(7,'FFF666','Airbus',220,'A320','NM62345','Avión',2),(8,'GGG777','Chalupa',12,'RioMag','NM72345','Lancha',3),(9,'HHH888','Ferry',200,'F100','NM82345','Barco',3),(10,'III999','Renfe',600,'AVE','NM92345','Tren',6),(11,'JJJ000','Cabify',4,'Sedan','NM10234','Taxi',1);
/*!40000 ALTER TABLE `tblvehiculos` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-08-25 13:42:08
