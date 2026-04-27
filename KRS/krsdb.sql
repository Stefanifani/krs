-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Apr 22, 2026 at 04:24 PM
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
-- Database: `krsdb`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `admin_id` varchar(10) NOT NULL,
  `user_id` varchar(20) NOT NULL,
  `nama_lengkap` varchar(50) NOT NULL,
  `email` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`admin_id`, `user_id`, `nama_lengkap`, `email`) VALUES
('001', '003', 'Hendra Ignasius', 'hendra@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `dosen`
--

CREATE TABLE `dosen` (
  `nip` varchar(10) NOT NULL,
  `user_id` varchar(20) NOT NULL,
  `nama_lengkap` varchar(50) NOT NULL,
  `email` varchar(50) NOT NULL,
  `jabatan` enum('Kaprodi','Dosen','','') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `dosen`
--

INSERT INTO `dosen` (`nip`, `user_id`, `nama_lengkap`, `email`, `jabatan`) VALUES
('23110001', '002', 'Ari', 'ari@gmail.com', 'Kaprodi'),
('23110002', '002', 'Andi Wisnu', 'andi@gmail.com', 'Dosen');

-- --------------------------------------------------------

--
-- Table structure for table `jadwal`
--

CREATE TABLE `jadwal` (
  `jadwal_id` varchar(10) NOT NULL,
  `mata_kuliah_id` varchar(10) NOT NULL,
  `hari` date NOT NULL,
  `jam_mulai` varchar(50) NOT NULL,
  `jam_selesai` varchar(50) NOT NULL,
  `ruangan` varchar(50) NOT NULL,
  `nip` varchar(10) NOT NULL,
  `kelas_id` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `kelas`
--

CREATE TABLE `kelas` (
  `kelas_id` varchar(10) NOT NULL,
  `mata_kuliah_id` varchar(10) NOT NULL,
  `nip` varchar(10) NOT NULL,
  `kapasitas` int(3) NOT NULL,
  `kuota_terisi` int(3) NOT NULL,
  `nama_kelas` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `krs`
--

CREATE TABLE `krs` (
  `krs_id` varchar(10) NOT NULL,
  `nim` varchar(10) NOT NULL,
  `tanggal_krs` date NOT NULL,
  `jumlah_sks` int(2) NOT NULL,
  `status` enum('Approved','Pending','Canceled','') NOT NULL,
  `catatan` varchar(200) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `krs_detail`
--

CREATE TABLE `krs_detail` (
  `krs_detail_id` varchar(10) NOT NULL,
  `krs_id` varchar(10) NOT NULL,
  `jadwal_id` varchar(10) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `mahasiswa`
--

CREATE TABLE `mahasiswa` (
  `nim` varchar(10) NOT NULL,
  `user_id` varchar(20) NOT NULL,
  `nama_lengkap` varchar(50) NOT NULL,
  `prodi` varchar(50) NOT NULL,
  `tanggal_lahir` date NOT NULL,
  `email` varchar(50) NOT NULL,
  `max_sks` int(3) NOT NULL,
  `angkatan` varchar(4) NOT NULL,
  `semester_aktif` varchar(5) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `mahasiswa`
--

INSERT INTO `mahasiswa` (`nim`, `user_id`, `nama_lengkap`, `prodi`, `tanggal_lahir`, `email`, `max_sks`, `angkatan`, `semester_aktif`) VALUES
('24110001', '001', 'Anselmus Toby Adiputra', 'Sistem dan Teknologi Informasi', '2006-04-01', 'anselmus@gmail.com', 24, '2024', '4'),
('24110002', '005', 'Nicholas Farrell', 'Sistem dan Teknologi Informasi', '2006-04-01', 'nicholas@gmail.com', 24, '2024', '4');

-- --------------------------------------------------------

--
-- Table structure for table `mata kuliah`
--

CREATE TABLE `mata kuliah` (
  `mata_kuliah_id` varchar(10) NOT NULL,
  `nip` varchar(10) NOT NULL,
  `nama_mk` varchar(50) NOT NULL,
  `sks` varchar(3) NOT NULL,
  `semester` varchar(2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `mata kuliah`
--

INSERT INTO `mata kuliah` (`mata_kuliah_id`, `nip`, `nama_mk`, `sks`, `semester`) VALUES
('001', '23110002', 'Digital Creation', '3', '4'),
('002', '23110002', 'Statistika dan Probabilitas', '3', '4');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `user_id` varchar(20) NOT NULL,
  `username` varchar(20) NOT NULL,
  `password` varchar(50) NOT NULL,
  `role` enum('Admin','Mahasiswa','Dosen','Kaprodi') NOT NULL,
  `email` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`user_id`, `username`, `password`, `role`, `email`) VALUES
('001', 'Toby', '123', 'Mahasiswa', 'anselmus@gmail.com'),
('002', 'Andi', '123', 'Dosen', 'andi@gmail.com'),
('003', 'Hendra', '123', 'Admin', 'hendra@gmail.com'),
('004', 'Ari', '123', 'Kaprodi', 'ari@gmail.com'),
('005', 'Nico', '123', 'Mahasiswa', 'nicholas@gmail.com');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`admin_id`),
  ADD KEY `admin_fk` (`user_id`);

--
-- Indexes for table `dosen`
--
ALTER TABLE `dosen`
  ADD PRIMARY KEY (`nip`),
  ADD KEY `dosen_fk` (`user_id`);

--
-- Indexes for table `jadwal`
--
ALTER TABLE `jadwal`
  ADD PRIMARY KEY (`jadwal_id`),
  ADD KEY `jadwal1_fk` (`mata_kuliah_id`),
  ADD KEY `jadwal2_fk` (`nip`),
  ADD KEY `jadwal3_fk` (`kelas_id`);

--
-- Indexes for table `kelas`
--
ALTER TABLE `kelas`
  ADD PRIMARY KEY (`kelas_id`),
  ADD KEY `kelas1_fk` (`mata_kuliah_id`),
  ADD KEY `kelas2_fk` (`nip`);

--
-- Indexes for table `krs`
--
ALTER TABLE `krs`
  ADD PRIMARY KEY (`krs_id`),
  ADD KEY `krs_fk` (`nim`);

--
-- Indexes for table `krs_detail`
--
ALTER TABLE `krs_detail`
  ADD PRIMARY KEY (`krs_detail_id`),
  ADD KEY `krsd1_fk` (`krs_id`),
  ADD KEY `krsd2_fk` (`jadwal_id`);

--
-- Indexes for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD PRIMARY KEY (`nim`),
  ADD KEY `mahasiswa_fk` (`user_id`);

--
-- Indexes for table `mata kuliah`
--
ALTER TABLE `mata kuliah`
  ADD PRIMARY KEY (`mata_kuliah_id`),
  ADD KEY `matkul_fk` (`nip`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`user_id`);

--
-- Constraints for dumped tables
--

--
-- Constraints for table `admin`
--
ALTER TABLE `admin`
  ADD CONSTRAINT `admin_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `dosen`
--
ALTER TABLE `dosen`
  ADD CONSTRAINT `dosen_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `jadwal`
--
ALTER TABLE `jadwal`
  ADD CONSTRAINT `jadwal1_fk` FOREIGN KEY (`mata_kuliah_id`) REFERENCES `mata kuliah` (`mata_kuliah_id`),
  ADD CONSTRAINT `jadwal2_fk` FOREIGN KEY (`nip`) REFERENCES `dosen` (`nip`),
  ADD CONSTRAINT `jadwal3_fk` FOREIGN KEY (`kelas_id`) REFERENCES `kelas` (`kelas_id`);

--
-- Constraints for table `kelas`
--
ALTER TABLE `kelas`
  ADD CONSTRAINT `kelas1_fk` FOREIGN KEY (`mata_kuliah_id`) REFERENCES `mata kuliah` (`mata_kuliah_id`),
  ADD CONSTRAINT `kelas2_fk` FOREIGN KEY (`nip`) REFERENCES `dosen` (`nip`);

--
-- Constraints for table `krs`
--
ALTER TABLE `krs`
  ADD CONSTRAINT `krs_fk` FOREIGN KEY (`nim`) REFERENCES `mahasiswa` (`nim`);

--
-- Constraints for table `krs_detail`
--
ALTER TABLE `krs_detail`
  ADD CONSTRAINT `krsd1_fk` FOREIGN KEY (`krs_id`) REFERENCES `krs` (`krs_id`),
  ADD CONSTRAINT `krsd2_fk` FOREIGN KEY (`jadwal_id`) REFERENCES `jadwal` (`jadwal_id`);

--
-- Constraints for table `mahasiswa`
--
ALTER TABLE `mahasiswa`
  ADD CONSTRAINT `mahasiswa_fk` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `mata kuliah`
--
ALTER TABLE `mata kuliah`
  ADD CONSTRAINT `matkul_fk` FOREIGN KEY (`nip`) REFERENCES `dosen` (`nip`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
