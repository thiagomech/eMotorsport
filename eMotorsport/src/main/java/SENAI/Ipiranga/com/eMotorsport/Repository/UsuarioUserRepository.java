package SENAI.Ipiranga.com.eMotorsport.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioLogin;
import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioPiloto;

@Repository
public interface UsuarioUserRepository extends JpaRepository<SENAI.Ipiranga.com.eMotorsport.Model.UsuarioLogin, Long>{
	public List<UsuarioLogin>findAllByNomeContainingIgnoreCase(String nome);
	public Optional<UsuarioLogin> findByNameAndSenha(String Name, String senha);
	public Optional<UsuarioLogin> findByName(String Name);
}
