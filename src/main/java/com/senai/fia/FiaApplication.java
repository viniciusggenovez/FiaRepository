package com.senai.fia;

import com.senai.fia.entity.Carro;
import com.senai.fia.entity.Piloto;
import com.senai.fia.entity.Pista;
import com.senai.fia.entity.TempoDeVolta;
import com.senai.fia.repository.CarroRepository;
import com.senai.fia.repository.PilotoRepository;
import com.senai.fia.repository.PistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.senai.fia.repository.TempoDeVoltaRepository;

import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
	PilotoRepository pilotoRepository;

	@Autowired
	private CarroRepository carroRepository;

	@Autowired
	TempoDeVoltaRepository tempoDeVoltaRepository;

	@Autowired
	PistaRepository pistaRepository;

	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Piloto piloto = new Piloto();
		piloto.setNome("Vinicius");
		piloto.setCarteira("FIA 2026");
		piloto.setNumero(8);
		piloto.setPontuacao(0.0);
		piloto.setIdade(21);


		Carro carro = new Carro();
		carro.setModelo("Porche 911");
		carro.setMarca("Porche");
		carro.setWhp(440);
		carro.setAno(2026);
		carro.setIdentificacao("Tiger");
		carro.setPeso(1505);


		Pista pista = new Pista();
		pista.setNome("Pista de Monaco");
		pista.setPais("Monaco");
		pista.setMetros(2700.00);
		pista.setTipo("Offroad");


		TempoDeVolta tempoDeVolta = new TempoDeVolta();
		tempoDeVolta.setTempo(LocalTime.of(0,1,35));
		tempoDeVolta.setPista_id(pista.getId());
		tempoDeVolta.setPiloto_id(piloto.getId());
		tempoDeVolta.setCarro_id(carro.getId());



		pilotoRepository.save(piloto);
		carroRepository.save(carro);
		tempoDeVoltaRepository.save(tempoDeVolta);
		pistaRepository.save(pista);

		List<TempoDeVolta> tempoDeVoltas = tempoDeVoltaRepository.findAll();

		for (TempoDeVolta t : tempoDeVoltas) {
			System.out.println(t);


			List<Piloto> pilotos = pilotoRepository.findAll();


			for (Piloto p : pilotos) {
				System.out.println(p);


				List<Carro> carros = carroRepository.findAll();


				for (Carro c : carros) {
					System.out.println(c);

					List<Pista> pistas = pistaRepository.findAll();


					for (Pista g : pistas) {
						System.out.println(g);
					}
				}
			}
		}
	}
}