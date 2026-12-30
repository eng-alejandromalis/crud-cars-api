package app.controller;

import app.dto.request.CarroRequest;
import app.dto.response.CarroResponse;
import app.service.CarroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.event.HyperlinkEvent;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/cars")
public class CarroController {

    private final CarroService carroService;

    public CarroController(CarroService carroService) {
        this.carroService = carroService;
    }

    // Salvar Carro
    @PostMapping("/api/save")
    public ResponseEntity<CarroResponse> save(
            @RequestBody CarroRequest request
    ) {
        try {
            CarroResponse response = this.carroService.save(request);
            return new ResponseEntity<>(response,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Buscar todos os carros
    @GetMapping("/api/findAll")
    public ResponseEntity<List<CarroResponse>> findAll() {
        try {
            List<CarroResponse> response = this.carroService.findAll();
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Buscar carro por Id
    @GetMapping("/api/findById/{id}")
    public ResponseEntity<CarroResponse> findById(
            @PathVariable Long id
    ) {
        try {
            CarroResponse response = this.carroService.findById(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Atualizar o carro
    @PutMapping("/api/update/{id}")
    public ResponseEntity<CarroResponse> update(
            @RequestBody CarroRequest request,
            @PathVariable Long id
    ) {
        try {
            CarroResponse response = this.carroService.update(request, id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Deletar carro cadastrado
    @DeleteMapping("/api/delete/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id
    ) {
        try {
            this.carroService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }
}
