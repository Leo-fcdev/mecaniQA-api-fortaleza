package br.com.mecaniQA.api.mappers;

import br.com.mecaniQA.api.dtos.ItemPedidoPecaDTO;
import br.com.mecaniQA.api.dtos.PedidoPecasDTO;
import br.com.mecaniQA.api.models.PedidoPecas;
import org.springframework.stereotype.Component;

@Component
public class PedidoPecasMapper {

    //De-Para: DTO pra Entidade
    public PedidoPecas toEntity(PedidoPecasDTO dto) {
        if (dto == null) return null;

        PedidoPecas pedido = new PedidoPecas();
        pedido.setId(dto.getId());
        pedido.setFornecedor(dto.getFornecedor());
        pedido.setDataPrevisao(dto.getDataPrevisao());
        pedido.setStatus(dto.getStatus());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setFormaPagamento(dto.getFormaPagamento());
        pedido.setObservacoes(dto.getObservacoes());

        return pedido;
    }

    //De-para: Entidade para DTO (Caminho Inverso)
    public PedidoPecasDTO toDTO(PedidoPecas entidade) {
        if (entidade == null) return null;

        PedidoPecasDTO dto = new PedidoPecasDTO();
        dto.setId(entidade.getId());
        dto.setFornecedor(entidade.getFornecedor());
        dto.setDataPedido(entidade.getDataPedido());
        dto.setDataPrevisao(entidade.getDataPrevisao());
        dto.setStatus(entidade.getStatus());
        dto.setValorTotal(entidade.getValorTotal());
        dto.setFormaPagamento(entidade.getFormaPagamento());
        dto.setObservacoes(entidade.getObservacoes());

        return dto;
    }
}
