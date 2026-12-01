package com.senai.fia;

import com.senai.fia.model.Carro;
import com.senai.fia.model.Piloto;
import com.senai.fia.model.Pista;
import com.senai.fia.model.TempoDeVolta;
import com.senai.fia.repository.PilotoRepository;
import com.senai.fia.service.CarroService;
import com.senai.fia.service.PilotoService;
import com.senai.fia.service.PistaService;
import com.senai.fia.service.TempoDeVoltaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cglib.core.Local;

import java.sql.Time;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

    @Autowired
	PilotoService pilotoService;
    @Autowired
    CarroService carroService;
	@Autowired
	TempoDeVoltaService tempoDeVoltaService;
    @Autowired
    private PistaService pistaService;

    public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Carro carro = new Carro();
		carro.setModelo("Vrum vrum");
		carro.setMarca("Corolla");
		carro.setIdentificador("TTR-7243");
		carro.setAno(2019);
		carro.setPeso(1500.00);
		carro.setWhp(250.0);
		carroService.save(carro);

		System.out.println("\nCarros:");

		List<Carro> carros = carroService.getAll();

		for(Carro c : carros){
			System.out.println(c.getModelo());
		}

		System.out.println("\nPilotos:");

		Piloto piloto = new Piloto();
		piloto.setNome("Edsson pereira");
		piloto.setIdade(34);
		piloto.setNumero(01);
		piloto.setCarteira("FIA 6554");
		piloto.setPontuacao(1988.00);
		pilotoService.save(piloto);

		List<Piloto> pilotos = pilotoService.getAll();

		for(Piloto p : pilotos){
			System.out.println(p.getNome());
		}

		System.out.println("\nTempos de voltas:");

		TempoDeVolta tempoDeVolta = new TempoDeVolta();
		tempoDeVolta.setTempo(900);
		tempoDeVolta.setPista("Imbituba Corridas");
		tempoDeVolta.setPiloto(piloto);
		tempoDeVolta.setCarro(carro);
		tempoDeVoltaService.save(tempoDeVolta);

		List<TempoDeVolta> temposDeVoltas = tempoDeVoltaService.getAll();

		for(TempoDeVolta t : temposDeVoltas){
			System.out.println(t.getTempo());
		}

		System.out.println("\nPistas:");

		Pista pista = new Pista();
		pista.setNome("Imbituba Corridas");
		pista.setPais("Brasil");
		pista.setMetros(9999);
		pista.setTipo("Off road");
		pistaService.save(pista);

		List<Pista> pistas = pistaService.getAll();

		for(Pista ps : pistas){
			System.out.println(ps.getNome());
		}

		System.out.print("\n");

	}
}
