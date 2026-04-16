package com.mx.ApiRestCinepolis.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.Dao.PeliculasDao;
import com.mx.ApiRestCinepolis.Model.Peliculas;

@Service
public class PeliculasServImp implements PeliculasServ{

	@Autowired
	PeliculasDao peliculasDao;

	@Override
	public boolean guardar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		boolean bandera = false;
		for(Peliculas peli: peliculasDao.findAll()) {
			if(peli.getNombre().equals(pelicula.getNombre())) {
				bandera = true;
				break;
			}
		}
		
		if(!bandera)
			peliculasDao.save(pelicula);
		
		return bandera;	
		
	}

	@Transactional(readOnly = true)
	@Override
	public List<Peliculas> mostrar() {
		// TODO Auto-generated method stub
		List<Peliculas> registroTabla = peliculasDao.findAll();
		return registroTabla;
	}

	@Transactional(readOnly = true)
	@Override
	public Peliculas buscar(Integer idPelicula) {
		// TODO Auto-generated method stub
		
		return peliculasDao.findById(idPelicula).orElse(null);
	}

	@Override
	public boolean editar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		Peliculas peliEn = buscar(pelicula.getId());
		
		if(peliEn != null) {
			peliculasDao.save(pelicula);
			return true;
		}else
		return false;
	}

	@Override
	public boolean eliminar(Integer idPelicula) {
		// TODO Auto-generated method stub
		if(buscar(idPelicula)!= null) {	
		peliculasDao.deleteById(idPelicula);
		return true;
		}
		return false;
	}
	
}
