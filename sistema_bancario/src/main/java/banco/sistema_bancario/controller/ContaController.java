package banco.sistema_bancario.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import banco.sistema_bancario.model.Conta;
import banco.sistema_bancario.service.ContaService;

import java.util.List;

@RestController
@RequestMapping("/contas")
public class ContaController {

    @Autowired
   private ContaService service;
    
    
@PostMapping
public Conta criar(@RequestBody Conta conta) {
	return service.criarConta(conta);
	
}
 @GetMapping
 public List<Conta>listar(){
	 return service.listarContas();
 }
    
@GetMapping("/teste")
public String teste (){
return "funcionado";
}

@DeleteMapping("/{id}")
public void deletar(@PathVariable Long id ) {
	service.deletar(id);
}

@PutMapping("/{id}")
public Conta atualizar(@PathVariable Long id, @RequestBody Conta conta) {
	conta.setId(id);
		return service.atualizar(conta);
}
@PutMapping("/realizar-transferencia")
public ResponseEntity<String> transferir(
        @RequestParam(name = "origem") Long origem, 
        @RequestParam(name = "destino") Long destino, 
        @RequestParam(name = "valor") double valor) {
    try {
        service.transferir(origem, destino, valor);
        return ResponseEntity.ok(" Transferencia realizada com sucesso");
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}
	}


	
	
		
	
