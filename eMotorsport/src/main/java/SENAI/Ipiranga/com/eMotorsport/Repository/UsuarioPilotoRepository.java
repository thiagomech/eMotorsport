/*package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioLogin;
import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioPiloto;

@Repository
public interface UsuarioPilotoRepository extends JpaRepository<SENAI.Ipiranga.com.eMotorsport.Model.UsuarioPiloto, Long>{
	public List<UsuarioPiloto>findAllByNomeContainingIgnoreCase(String nome);
	public Optional<UsuarioPiloto> findByNickAndSenha(String Nick, String senha);
	public Optional<UsuarioPiloto> findByNick(String Nick);
}*/
