package br.com.mecaniQA.api.services;

import br.com.mecaniQA.api.dtos.ItemPedidoPecaDTO;
import br.com.mecaniQA.api.dtos.PedidoPecasDTO;
import br.com.mecaniQA.api.models.ItemPedidoPeca;
import br.com.mecaniQA.api.models.PedidoPecas;
import br.com.mecaniQA.api.models.Peca;
import br.com.mecaniQA.api.repositories.PedidoPecasRepository;
import br.com.mecaniQA.api.repositories.PecaRepository;
import br.com.mecaniQA.api.mappers.PedidoPecasMapper;
import br.com.mecaniQA.api.exceptions.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PedidoPecasService {

    private final PedidoPecasRepository pedidoPecasRepository;
    private final PecaRepository pecaRepository;
    private final PedidoPecasMapper pedidoPecasMapper;

    public PedidoPecasService(PedidoPecasRepository pedidoPecasRepository,
                              PecaRepository pecaRepository,
                              PedidoPecasMapper pedidoPecasMapper) {
        this.pedidoPecasRepository = pedidoPecasRepository;
        this.pecaRepository = pecaRepository;
        this.pedidoPecasMapper = pedidoPecasMapper;
    }

    @Transactional
    public PedidoPecasDTO salvar(PedidoPecasDTO dto) {
        PedidoPecas pedido = pedidoPecasMapper.toEntity(dto);

        // Constrói os itens reais buscando as peças no banco de dados
        pedido.setItens(buscarItensReais(dto.getItens(), pedido));

        PedidoPecas pedidoSalvo = pedidoPecasRepository.save(pedido);

        return converterParaDTOComListas(pedidoSalvo);
    }

    @Transactional(readOnly = true)
    public List<PedidoPecasDTO> listarTodos() {
        return pedidoPecasRepository.findAll().stream()
                .map(this::converterParaDTOComListas)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PedidoPecasDTO buscarPorId(Long id) {
        Optional<PedidoPecas> pedidoOpt = pedidoPecasRepository.findById(id);

        if (pedidoOpt.isPresent()) {
            return converterParaDTOComListas(pedidoOpt.get());
        }

        throw new RecursoNaoEncontradoException("Pedido de Peças não encontrado com o ID: " + id);
    }

    @Transactional
    public PedidoPecasDTO atualizar(Long id, PedidoPecasDTO dto) {
        if (!pedidoPecasRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Pedido de Peças não encontrado para atualização.");
        }

        PedidoPecas pedido = pedidoPecasMapper.toEntity(dto);
        pedido.setId(id);

        // Revalida e busca as peças reais novamente para a atualização
        pedido.setItens(buscarItensReais(dto.getItens(), pedido));

        PedidoPecas pedidoAtualizado = pedidoPecasRepository.save(pedido);

        return converterParaDTOComListas(pedidoAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        if (!pedidoPecasRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Pedido de Peças não encontrado para exclusão.");
        }
        pedidoPecasRepository.deleteById(id);
    }

    // --- Métodos Privados Auxiliares ---

    private List<ItemPedidoPeca> buscarItensReais(List<ItemPedidoPecaDTO> itensDto, PedidoPecas pedidoPai) {
        List<ItemPedidoPeca> itensReais = new ArrayList<>();
        if (itensDto != null && !itensDto.isEmpty()) {
            for (ItemPedidoPecaDTO itemDto : itensDto) {
                // Busca a peça real no banco para evitar os "objetos fantasmas"
                Peca peca = pecaRepository.findById(itemDto.getIdPeca())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Peça não encontrada com o ID: " + itemDto.getIdPeca()));

                ItemPedidoPeca item = new ItemPedidoPeca();
                item.setPeca(peca);
                item.setQuantidade(itemDto.getQuantidade());
                item.setPedidoPecas(pedidoPai); // Estabelece a ligação bidirecional

                itensReais.add(item);
            }
        }
        return itensReais;
    }

    // Garante que o DTO de saída contenha a lista de Itens preenchida para o Front-end
    private PedidoPecasDTO converterParaDTOComListas(PedidoPecas pedido) {
        PedidoPecasDTO dto = pedidoPecasMapper.toDTO(pedido);

        if (pedido.getItens() != null) {
            List<ItemPedidoPecaDTO> itensDto = pedido.getItens().stream().map(item -> {
                ItemPedidoPecaDTO itemDto = new ItemPedidoPecaDTO();
                itemDto.setIdPeca(item.getPeca().getId());
                itemDto.setQuantidade(item.getQuantidade());
                return itemDto;
            }).collect(Collectors.toList());

            dto.setItens(itensDto);
        }

        return dto;
    }
}
