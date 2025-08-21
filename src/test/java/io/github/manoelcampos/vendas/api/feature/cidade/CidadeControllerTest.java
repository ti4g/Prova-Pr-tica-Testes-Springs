package io.github.manoelcampos.vendas.api.feature.cidade;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.Optional;

    /**
     * Slice teste: testa apenas uma determinada
     * camada da aplicação. Neste caso, um controller.
     * Ele não inicia a aplicação (não usa uma porta HTTP),
     * fazendo o teste ser bem mais rápido.
     **/
@WebMvcTest(CidadeController.class)
class CidadeControllerTest {
    /**
     * O MockMvcTester é usado para simular
     * requisições HTTP para os metódos do controller.
     * Mock pode traduzir como "simular".
     **/
    @Autowired
    private MockMvcTester client;
    /*@Autowired pede pro spring instancionar o objeto
    mans não da pra usar aqui pois não
    vai existir uma conexão com o banco.
    Se não tem conexão com o banco, não tem
    como o repositorio funcionar e não tem como o serviço
    funcionar também, pois ele depende do repositorio.

    //pivate CidadeService service;
    //private CidadeRepository repository;
    */

    /**
     * Mock tambem significa "objeto fake" (falso). Neste caso, estamos criando um service
     * falso, que finque que é um service real. Ele è falso pois também vai fingir que acesso
     * o banco, mas não acesso pois no Slice Teste nao existe conexão com o banco.
     * O mock apenas finge que está fazendo as coisas. É como uma pesoa que te da uma
     * cédula de dinheiro falsa.Um objeto mock seria como um "FANTOCHE" e o desenvolvedor seria
     * como o ventríloquo
     * Usamos o @MockitoBean para criar um mock
     * (fantoche) do serviço
     * mockito é uma das bibliotecas usadas
     * pelo spring-test.
     * https://site.mockito.org
     * @MockitoBean é a anotação que substitui @MockBean
     * **/

    @MockitoBean
    private CidadeService service;

    @Test
    void findById() {
        final long id = 1;
        final var cidadeEsperada = new Cidade(id);
        Mockito
                .when(service.findById(id))
                    .thenReturn(Optional.of(cidadeEsperada));

        final var response =
                client.get()
                        .uri("/cidade/1")
                        .exchange()//manda a requisição
                        .assertThat()
                                .hasStatusOk()
                                        .bodyJson()
                                                .convertTo(Cidade.class)
                                                        .isEqualTo(cidadeEsperada);
    }
        @Test
        void findByIdInvalido() {
            final long idInvalido = 0;

            final var response =
                    client.get()
                            //URI é basicamente a mesma coisa que URL
                            // ou seja, o endereço
                            .uri("/cidade/{id}", idInvalido)
                            .exchange()//manda a requisição
                            .assertThat()
                            .hasStatus(HttpStatus.BAD_REQUEST);
        }

        @Test
        void deleteById() {
            final long idInvalido = 0;

            final var response =
                    client.delete()
                            //URI é basicamente a mesma coisa que URL
                            // ou seja, o endereço
                            .uri("/cidade/{id}", idInvalido)
                            .exchange()//manda a requisição
                            .assertThat()
                            .hasStatus(HttpStatus.BAD_REQUEST);
        }
        @Test
        void delete() {
            final long id = 1;
            //Mockito.when(service.deleteById(Mockito.anyInt())).thenReturn(true);
            Mockito.when(service.deleteById(id)).thenReturn(true);

            final var response =
                    client.delete()
                            .uri("/cidade/1")
                            .exchange()//manda a requisição
                            .assertThat()
                            .hasStatus(HttpStatus.NO_CONTENT);
        }
}
