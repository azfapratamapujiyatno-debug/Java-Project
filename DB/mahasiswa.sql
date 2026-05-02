-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jul 04, 2025 at 03:27 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `uas`
--

-- --------------------------------------------------------

--
-- Table structure for table `mahasiswa`
--

CREATE TABLE `mahasiswa` (
  `id` int(11) NOT NULL,
  `nim` varchar(15) DEFAULT NULL,
  `nama` varchar(50) DEFAULT NULL,
  `kelas` varchar(10) DEFAULT NULL,
  `nohp` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `mahasiswa`
--

INSERT INTO `mahasiswa` (`id`, `nim`, `nama`, `kelas`, `nohp`) VALUES
(1, '22001', 'ali hidayat', 'TI-1A', '081234567890'),
(2, '22002', 'Azfa Pratama', '06TPLP010', '0858862523'),
(3, '22003', 'Citra Lestari', 'TI-1A', '083456789012'),
(4, '22004', 'Dedi Permana', 'TI-1C', '084567890123'),
(5, '22005', 'Eka Wijaya', 'TI-1B', '085678901234'),
(6, '22006', 'Fajar Nugroho', 'TI-1A', '086789012345'),
(7, '22007', 'Gina Maulida', 'TI-1C', '087890123456'),
(8, '22008', 'Hadi Pratama', 'TI-1B', '088901234567'),
(9, '22009', 'Intan Sari', 'TI-1A', '089012345678'),
(10, '22010', 'Joko Susilo', 'TI-1C', '081098765432'),
(11, '22011', 'Kiki Anggraeni', 'TI-1B', '082109876543'),
(12, '22012', 'Lukman Hakim', 'TI-1A', '083210987654'),
(13, '22013', 'Maya Fitri', 'TI-1C', '084321098765'),
(14, '22014', 'Nanda Wijaya', 'TI-1B', '085432109876'),
(15, '22015', 'Oki Prasetyo', 'TI-1A', '086543210987'),
(16, '22016', 'Putri Ayu', 'TI-1C', '087654321098'),
(17, '22017', 'Rian Saputra', 'TI-1B', '088765432109'),
(18, '22018', 'Santi Dewi', 'TI-1A', '089876543210'),
(19, '22019', 'Teguh Rahman', 'TI-1C', '081987654321'),
(20, '22020', 'Ulfa Azzahra', 'TI-1B', '082876543210');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
