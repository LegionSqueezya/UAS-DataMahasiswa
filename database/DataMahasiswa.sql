--
-- PostgreSQL database dump
--

\restrict pnetj2uqaLlVovYDWmDh7hzAr5asob0xKt2P4u4TgQanRHzt7cFi0qG2zLK86gn

-- Dumped from database version 18.1
-- Dumped by pg_dump version 18.1

-- Started on 2025-12-15 05:52:40

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET transaction_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 219 (class 1259 OID 16390)
-- Name: mahasiswa; Type: TABLE; Schema: public; Owner: postgres
--

CREATE TABLE public.mahasiswa (
    nama character varying(255) NOT NULL,
    nim character varying(50) NOT NULL,
    alamat text,
    jenis_mahasiswa character varying(50),
    jumlah_sks integer,
    biaya_kuliah numeric(15,2)
);


ALTER TABLE public.mahasiswa OWNER TO postgres;

--
-- TOC entry 5006 (class 0 OID 16390)
-- Dependencies: 219
-- Data for Name: mahasiswa; Type: TABLE DATA; Schema: public; Owner: postgres
--

COPY public.mahasiswa (nama, nim, alamat, jenis_mahasiswa, jumlah_sks, biaya_kuliah) FROM stdin;
Muhammad Ikhsan Arizal	09050622084	Jl. Jemur Gayungan I No. 67	Beasiswa	24	1800000.00
\.


--
-- TOC entry 4856 (class 2606 OID 16402)
-- Name: mahasiswa mahasiswa_nim_key; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.mahasiswa
    ADD CONSTRAINT mahasiswa_nim_key UNIQUE (nim);


--
-- TOC entry 4858 (class 2606 OID 16404)
-- Name: mahasiswa mahasiswa_pkey; Type: CONSTRAINT; Schema: public; Owner: postgres
--

ALTER TABLE ONLY public.mahasiswa
    ADD CONSTRAINT mahasiswa_pkey PRIMARY KEY (nim);


-- Completed on 2025-12-15 05:52:41

--
-- PostgreSQL database dump complete
--

\unrestrict pnetj2uqaLlVovYDWmDh7hzAr5asob0xKt2P4u4TgQanRHzt7cFi0qG2zLK86gn

