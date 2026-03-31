package banco.sistema_bancario.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import banco.sistema_bancario.model.Conta;
import banco.sistema_bancario.repository.ContaRepository;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
@Service
public class ContaService {
    @Autowired
    private ContaRepository repository;
    
    public Conta criarConta(Conta conta){
    	if (conta.getSaldo() < 0 ) {
    		throw new RuntimeException("Saldo inicial não pode ser negativo");
    	}
    return repository.save(conta);
}
public List<Conta> listarContas(){
	return repository.findAll();
}

public Conta buscarPorId(Long id) {
	return repository.findById(id).orElse(null);
	
}
public void deletar(Long id) {
	repository.deleteById(id);
}
public Conta atualizar(Conta conta) {
	return repository.save(conta);
	
}
public Conta depositar(Long id, double valor) {
	if (valor <= 0) {
		throw new RuntimeException("Valor inválido para depósito");
	}
	Conta conta = repository.findById(id).orElseThrow();
	
	conta.setSaldo(conta.getSaldo() + valor);
	
	return repository.save(conta);
}
public Conta sacar(Long id, double valor) {
	System.out.println("ENTROU NO MÉTODO SACAR");
	Conta conta = repository.findById(id).orElseThrow();
	
	if (conta.getSaldo() < valor ) {
	throw new RuntimeException("Saldo insuficiente");	
		
	}
	conta.setSaldo(conta.getSaldo() - valor);
	return repository.save(conta);
}
@Transactional
public void transferir(Long origemId, Long destinoId,double valor) {
	if (valor <= 0) {
		throw new RuntimeException("Valor inválido ");
	}
	Conta origem = repository.findById(origemId).orElseThrow();
	Conta destino = repository.findById(destinoId).orElseThrow();
 if (origem.getSaldo() < valor) {
	 throw new RuntimeException("Saldo insuficiente");	
 }
	 origem.setSaldo(origem.getSaldo() - valor);
	 
	 if (valor > 1000) {
		 throw new RuntimeException("Erro simulado");
	 }
	 destino.setSaldo(destino.getSaldo() + valor);
	 
	 repository.save(origem);
	 repository.save(destino);
 }
}



