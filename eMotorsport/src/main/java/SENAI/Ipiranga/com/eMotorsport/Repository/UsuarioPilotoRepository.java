package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioPilotoRepository extends JpaRepository<SENAI.Ipiranga.com.eMotorsport.Model.UsuarioPiloto, Long>{
	public List<UsuarioPilotoRepository>findAllByNomeContainingIgnoreCase(String nome);
	public Optional<UsuarioPilotoRepository> findByNickAndSenha(String Nick, String senha);
	public Optional<UsuarioPilotoRepository> findByNick(String Nick);
}
