package br.com.mecaniQA.api;

import br.com.mecaniQA.api.models.CategoriaPeca;
import br.com.mecaniQA.api.models.ItemPedidoPeca;
import br.com.mecaniQA.api.models.OrdemServico;
import br.com.mecaniQA.api.models.Peca;
import br.com.mecaniQA.api.models.PedidoPecas;
import br.com.mecaniQA.api.models.Servico;
import br.com.mecaniQA.api.models.StatusOS;
import br.com.mecaniQA.api.models.StatusPedidoPeca;
import br.com.mecaniQA.api.repositories.OrdemServicoRepository;
import br.com.mecaniQA.api.repositories.PecaRepository;
import br.com.mecaniQA.api.repositories.PedidoPecasRepository;
import br.com.mecaniQA.api.repositories.ServicoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ApiGetRelationshipsTests {

    @Value("${local.server.port}")
    private int port;

    @Autowired
    private PecaRepository pecaRepository;

    @Autowired
    private ServicoRepository servicoRepository;

    @Autowired
    private OrdemServicoRepository ordemServicoRepository;

    @Autowired
    private PedidoPecasRepository pedidoPecasRepository;

    @Test
    void getDeveCarregarRelacionamentosSemRecursaoOuLazyInitialization() throws Exception {
        Peca peca = new Peca();
        peca.setNome("Filtro de óleo teste");
        peca.setCodigoDeBarras("TESTE-GET-001");
        peca.setFornecedor("Fornecedor teste");
        peca.setQtdEstoque(5);
        peca.setPrecoCusto(20.00);
        peca.setPrecoVenda(35.00);
        peca.setCategoriaPeca(CategoriaPeca.MOTOR);
        peca = pecaRepository.save(peca);

        Servico servico = new Servico();
        servico.setNomeServico("Revisão teste");
        servico.setTempoEstimado(60);
        servico.setCustoTabelado(50.00);
        servico = servicoRepository.save(servico);

        OrdemServico ordem = new OrdemServico();
        ordem.setIdCliente(123L);
        ordem.setStatus(StatusOS.ABERTO);
        ordem.setValorTotal(85.00);
        ordem.setDesconto(0.00);
        ordem.setPecas(List.of(peca));
        ordem.setServicos(List.of(servico));
        ordem = ordemServicoRepository.save(ordem);

        PedidoPecas pedido = new PedidoPecas();
        pedido.setFornecedor("Fornecedor teste");
        pedido.setStatus(StatusPedidoPeca.ORCANDO);
        pedido.setValorTotal(40.00);
        ItemPedidoPeca item = new ItemPedidoPeca();
        item.setPeca(peca);
        item.setQuantidade(2);
        item.setPedidoPecas(pedido);
        pedido.setItens(List.of(item));
        pedido = pedidoPecasRepository.save(pedido);

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> ordens = client.send(HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:" + port + "/api/ordens-servico/" + ordem.getId()))
                        .GET().build(), HttpResponse.BodyHandlers.ofString());
        HttpResponse<String> pedidos = client.send(HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:" + port + "/api/pedidos-pecas/" + pedido.getId()))
                        .GET().build(), HttpResponse.BodyHandlers.ofString());
        HttpResponse<String> naoEncontrado = client.send(HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:" + port + "/api/pecas/999999"))
                        .GET().build(), HttpResponse.BodyHandlers.ofString());
        HttpResponse<String> regraInvalida = client.send(HttpRequest.newBuilder()
                        .uri(URI.create("http://localhost:" + port + "/api/pecas"))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString("{\"nome\":\"\",\"precoVenda\":-1}"))
                        .build(), HttpResponse.BodyHandlers.ofString());

        assertEquals(200, ordens.statusCode());
        assertTrue(ordens.body().contains("\"pecas\":[" + peca.getId()));
        assertTrue(ordens.body().contains("\"servicos\":[" + servico.getId()));
        assertTrue(!ordens.body().contains("\"ordemServico\""));

        assertEquals(200, pedidos.statusCode());
        assertTrue(pedidos.body().contains("\"idPeca\":" + peca.getId()));
        assertTrue(pedidos.body().contains("\"quantidade\":2"));
        assertTrue(!pedidos.body().contains("\"pedidoPecas\""));

        assertEquals(404, naoEncontrado.statusCode());
        assertTrue(naoEncontrado.body().contains("\"timestamp\""));
        assertTrue(naoEncontrado.body().contains("\"status\":404"));
        assertTrue(naoEncontrado.body().contains("\"erro\":\"Not Found\""));
        assertTrue(naoEncontrado.body().contains("\"caminho\":\"/api/pecas/999999\""));

        assertEquals(400, regraInvalida.statusCode());
        assertTrue(regraInvalida.body().contains("\"status\":400"));
        assertTrue(regraInvalida.body().contains("\"erro\":\"Bad Request\""));
        assertTrue(regraInvalida.body().contains("\"mensagem\":\"O nome da peça é obrigatório.\""));
    }
}
