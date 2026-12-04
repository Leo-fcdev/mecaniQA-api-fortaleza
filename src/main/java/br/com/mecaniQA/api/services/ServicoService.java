package br.com.mecaniQA.api.services;

import br.com.mecaniQA.api.dtos.ServicoDTO;
import br.com.mecaniQA.api.models.Servico;
import br.com.mecaniQA.api.repositories.ServicoRepository;
import br.com.mecaniQA.api.mappers.ServicoMapper;
import br.com.mecaniQA.api.exceptions.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.exceptions.RegraNegocioException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ServicoService {

    private final ServicoRepository servicoRepository;
    private final ServicoMapper servicoMapper;

    public ServicoService(ServicoRepository servicoRepository, ServicoMapper servicoMapper) {
        this.servicoRepository = servicoRepository;
        this.servicoMapper = servicoMapper;
    }

    @Transactional
    public ServicoDTO salvar(ServicoDTO dto) {
        // Regras de negócio: Validações antes de tocar no banco
        if (dto.getNomeServico() == null || dto.getNomeServico().trim().isEmpty()) {
            throw new RegraNegocioException("O nome do serviço é obrigatório.");
        }
        if (dto.getCustoTabelado() < 0) {
            throw new RegraNegocioException("O custo do serviço não pode ser negativo.");
        }

        Servico servico = servicoMapper.toEntity(dto);
        Servico servicoSalvo = servicoRepository.save(servico);

        return servicoMapper.toDTO(servicoSalvo);
    }

    @Transactional(readOnly = true)
    public List<ServicoDTO> listarTodos() {
        return servicoRepository.findAll().stream()
                .map(servicoMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ServicoDTO buscarPorId(Long id) {
        Optional<Servico> servicoOpt = servicoRepository.findById(id);

        if (servicoOpt.isPresent()) {
            return servicoMapper.toDTO(servicoOpt.get());
        }

        throw new RecursoNaoEncontradoException("Serviço não encontrado com o ID: " + id);
    }

    @Transactional
    public ServicoDTO atualizar(Long id, ServicoDTO dto) {
        if (!servicoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Serviço não encontrado para atualização.");
        }

        Servico servico = servicoMapper.toEntity(dto);
        servico.setId(id); // Garante que o ID da requisição será respeitado

        Servico servicoAtualizado = servicoRepository.save(servico);
        return servicoMapper.toDTO(servicoAtualizado);
    }

    @Transactional
    public void deletar(Long id) {
        if (!servicoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Serviço não encontrado para exclusão.");
        }
        servicoRepository.deleteById(id);
    }
}
