package SENAI.Ipiranga.com.eMotorsport.Security;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioLogin;
import SENAI.Ipiranga.com.eMotorsport.Model.UsuarioPiloto;
import SENAI.Ipiranga.com.eMotorsport.Repository.UsuarioUserRepository;


@Service
public class UserDetailsServiceimpl implements UserDetailsService {
	@Autowired
	private UsuarioUserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String nome) throws UsernameNotFoundException {
		Optional<UsuarioLogin> user = userRepository.findByNome(nome);
		user.orElseThrow(()-> new UsernameNotFoundException(nome + "Not Found, get out of her!! "));
		return user.map(UserDetailsimpl::new).get();
		
	}
}
