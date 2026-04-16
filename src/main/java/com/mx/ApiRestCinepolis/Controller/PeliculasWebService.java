package com.mx.ApiRestCinepolis.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mx.ApiRestCinepolis.Model.Peliculas;
import com.mx.ApiRestCinepolis.Service.PeliculasServImp;

@RestController
@RequestMapping(path ="cinepolis/peliculas")
@CrossOrigin
public class PeliculasWebService {

	@Autowired
	PeliculasServImp peliculasServImp;
	
	//http://localhost:9000/cinepolis/peliculas/mostrar
	@GetMapping(path = "mostrar")
	public List<Peliculas> mostrar(){
		return peliculasServImp.mostrar();
	}
	
	//http://localhost:9000/cinepolis/peliculas/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Peliculas pelicula){
		try {
			
			boolean response = peliculasServImp.guardar(pelicula);
			if(response == true)
				return new ResponseEntity<String>("No se guardo ya existe ese registro", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.CREATED);
			
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar" + e.getMessage(), HttpStatus.OK);
		}
	}
	
	
	//http://localhost:9000/cinepolis/peliculas/buscar
	@PostMapping(path = "buscar")
	public ResponseEntity<?> buscar(@RequestBody Peliculas pelicula){
		Peliculas peliculaEnc = peliculasServImp.buscar(pelicula.getId());
		
		if(peliculaEnc == null)
			return new ResponseEntity<String>("No existe ese registro", HttpStatus.OK);
		else
			return new ResponseEntity<Peliculas>(peliculaEnc, HttpStatus.OK);
	
	}
	
	//http://localhost:9000/cinepolis/peliculas/editar
	@PutMapping(path = "editar")
	public ResponseEntity<?> editar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculasServImp.editar(pelicula);
			
			if(response == false)
				return new ResponseEntity<String>("No existe ese registro para editar", HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar" + e.getMessage(), HttpStatus.OK);
		}
	}
	
	
	
	

	//http://localhost:9000/cinepolis/peliculas/eliminar
	@PostMapping(path = "eliminar")
	public ResponseEntity<String> eliminar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculasServImp.eliminar(pelicula.getId());
			
			if(response == false)
				return new ResponseEntity<String>("No existe ese registro para eliminar", HttpStatus.OK);
			else
				return new ResponseEntity<String>("Se elimino", HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar " + e.getMessage(), HttpStatus.OK);
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
