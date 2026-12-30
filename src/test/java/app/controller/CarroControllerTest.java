package app.controller;

import app.dto.request.CarroRequest;
import app.dto.response.CarroResponse;
import app.entity.MarcaEntity;
import app.entity.ProprietarioEntity;
import app.service.CarroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@SpringBootTest
public class CarroControllerTest {

    @Autowired
    CarroController carroController;

    @MockitoBean
    CarroService carroService;

    @Nested
    @DisplayName("Testes do método findAll")
    class FindAll {

        private List<CarroResponse> carros;

        @BeforeEach
        void setup() {
            carros = List.of(
                    new CarroResponse(
                            1L,
                            "Uno",
                            new MarcaEntity(1L, "Fiat"),
                            new ProprietarioEntity(1L, "Alejandro"),
                            2010
                    )
            );

            when(carroService.findAll()).thenReturn(carros);
        }

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<List<CarroResponse>> response = carroController.findAll();

            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar todas as tarefas")
        void shouldReturnAllTasks() {
            ResponseEntity<List<CarroResponse>> response = carroController.findAll();

            assertEquals(carros, response.getBody());
            assertEquals(1, response.getBody().size());
        }

        @Test
        @DisplayName("Deve chamar findAll uma única vez")
        void shouldCallFindAllOnce() {
            carroController.findAll();

            verify(carroService, times(1)).findAll();
        }
    }

    @Nested
    @DisplayName("Testes do método findById")
    class FindById {

        @BeforeEach
        void setup() {
            CarroResponse carro = new CarroResponse(
                    1L,
                    "Uno",
                    new MarcaEntity(1L, "Fiat"),
                    new ProprietarioEntity(1L, "Alejandro"),
                    2010
            );

            when(carroService.findById(1L)).thenReturn(carro);
        }

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<CarroResponse> response = carroController.findById(1L);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar a tarefa")
        void shouldReturnTaskFindById() {
            CarroResponse response = carroController.findById(1L).getBody();
            assertEquals(new CarroResponse(1L,
                    "Uno",
                    new MarcaEntity(1L, "Fiat"),
                    new ProprietarioEntity(1L, "Alejandro"),
                    2010
            ), response);
        }

        @Test
        @DisplayName("Deve chamar findById uma única vez")
        void shouldCallFindByIdce() {
            carroController.findById(1L);

            verify(carroService, times(1)).findById(1L);
        }
    }

    @Nested
    @DisplayName("Testes do método save")
    class Save {

        CarroRequest request = new CarroRequest(
                "Uno",
                new MarcaEntity(1L, "Fiat"),
                new ProprietarioEntity(1L, "Alejandro"),
                2010
        );

        CarroResponse response = new CarroResponse(
                1L,
                "Uno",
                new MarcaEntity(1L, "Fiat"),
                new ProprietarioEntity(1L, "Alejandro"),
                2010
        );

        @BeforeEach
        void setup() {
            when(carroService.save(request)).thenReturn(response);
        }

        @Test
        @DisplayName("Deve retornar status 201 CREATED")
        void shouldReturnStatus201() {
            ResponseEntity<CarroResponse> result = carroController.save(request);
            assertEquals(HttpStatus.CREATED, result.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar a tarefa criada")
        void shouldReturnCreatedTask() {
            CarroResponse result = carroController.save(request).getBody();
            assertEquals(response, result);
        }

        @Test
        @DisplayName("Deve chamar save uma única vez")
        void shouldCallSaveOnce() {
            carroController.save(request);
            verify(carroService, times(1)).save(request);
        }
    }

    @Nested
    @DisplayName("Testes do método update")
    class Update {

        CarroRequest request = new CarroRequest(
                "Uno",
                new MarcaEntity(1L, "Fiat"),
                new ProprietarioEntity(1L, "Alejandro"),
                2010
        );

        CarroResponse response = new CarroResponse(
                1L,
                "Uno",
                new MarcaEntity(1L, "Fiat"),
                new ProprietarioEntity(1L, "Alejandro"),
                2010
        );

        @BeforeEach
        void setup() {
            when(carroService.update(request, 1L)).thenReturn(response);
        }

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<CarroResponse> response = carroController.update(request, 1L);
            assertEquals(HttpStatus.OK, response.getStatusCode());
        }

        @Test
        @DisplayName("Deve retornar a tarefa")
        void shouldReturnTaskUpdate() {
            CarroResponse update = carroController.update(request, 1L).getBody();
            assertEquals(response, update);
        }

        @Test
        @DisplayName("Deve chamar update uma única vez")
        void shouldCallUpdateOnce() {
            carroController.update(request, 1L);
            verify(carroService, times(1)).update(request, 1L);
        }
    }

    @Nested
    @DisplayName("Testes do método delete")
    class Delete {

        @Test
        @DisplayName("Deve retornar status 200")
        void shouldReturnStatus200() {
            ResponseEntity<Void> result = carroController.delete(1L);
            assertEquals(HttpStatus.OK, result.getStatusCode());
        }

        @Test
        @DisplayName("Deve chamar delete uma única vez")
        void shouldCallDeleteOnce() {
            carroController.delete(1L);
            verify(carroService, times(1)).delete(1L);
        }
    }
}
