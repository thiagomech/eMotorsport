
package SENAI.Ipiranga.com.eMotorsport.Service;

import java.nio.charset.Charset;
import java.util.Optional;

import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioLogin;
import SENAI.Ipiranga.com.eMotorsport.Repository.UsuarioUserRepository;

@Service
public class UsuarioUserService {
	@Autowired
	private UsuarioUserRepository repository;
	
	public UsuarioLogin cadastrarUsuarioPiloto (UsuarioLogin usuarioLogin) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String senhaEncoder = encoder .encode(usuarioLogin.getSenha());
		usuarioLogin.setSenha(senhaEncoder);
		return repository.save(usuarioLogin);
	}
	
	public Optional<UsuarioLogin> Logar (Optional<UsuarioLogin>user){
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		Optional<UsuarioLogin> usuarioLogin = repository.findByName(user.get().getUsuario());
		if(usuarioLogin.isPresent()) {
				if(encoder.matches(user.get().getSenha(), user.get().getSenha())) {
					String autentic = user.get().getNome()+":"+user.get().getSenha();
					byte[] encodeAutentic = Base64.encodeBase64(autentic.getBytes(Charset.forName("US-ASCII")));
							String autenticHeader= "Basic" + new String (encodeAutentic);
							user.get().setToken(autenticHeader);
							user.get().setId(usuarioLogin.get().getId());
							user.get().setNome(usuarioLogin.get().getNome());
							user.get().setFoto(usuarioLogin.get().getFoto());
							user.get().setTipo(usuarioLogin.get().getTipo());
							return user;
				}
		}
	return null;
		
		
		
	}
}