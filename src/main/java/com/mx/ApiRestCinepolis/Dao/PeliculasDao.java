package com.mx.ApiRestCinepolis.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ApiRestCinepolis.Model.Peliculas;


	public interface PeliculasDao extends JpaRepository<Peliculas, Integer>{
		
	}

