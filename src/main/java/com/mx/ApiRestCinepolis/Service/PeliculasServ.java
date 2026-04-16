package com.mx.ApiRestCinepolis.Service;

import java.util.List;

import com.mx.ApiRestCinepolis.Model.Peliculas;

public interface PeliculasServ {

public boolean guardar(Peliculas pelicula);

	public List<Peliculas> mostrar();
	
	public Peliculas buscar(Integer idPelicula);
	
	public boolean editar (Peliculas pelicula);
	
	public boolean eliminar (Integer idPelicula);
}
