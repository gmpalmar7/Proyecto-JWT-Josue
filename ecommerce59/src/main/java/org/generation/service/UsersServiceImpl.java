package org.generation.service;

import lombok.AllArgsConstructor;
import org.generation.model.Users;
import org.generation.repository.UsersRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UsersServiceImpl implements UsersService, UserDetailsService {
    public UsersRepository usersRepository;
    public PasswordEncoder passwordEncoder;

    @Override
    public List<Users> getAllUsers() {
        return usersRepository.findAll() ;
    }

    @Override
    public Users getUserbyId(Long id) {
        return usersRepository.findById(id).orElseThrow(
                ()-> new IllegalArgumentException( "no existe el usuario con el id " + id)
        );
    }

    @Override
    public Users addUser(Users user) {
        //1. Encriptar la contraseña que viene del usuario.
        String encriptedPassword = passwordEncoder.encode(user.getPassword());
        //2.fijar la contraseña encriptada al objeto del usuario.
        user.setPassword(encriptedPassword);
        return usersRepository.save(user);
    }

    @Override
    public Users deleteUserById(Long id) {
       Optional<Users> optionalUser= usersRepository.findById(id);
       if (optionalUser.isEmpty()) throw new IllegalArgumentException( "No existe el usuario con el id " + id);
       usersRepository.deleteById(id);
       return optionalUser.get();
    }

    @Override
    public Users updateUserById(Long id, Users updatedUser) {
        Optional<Users> optionalUser =usersRepository.findById(id);
        if(optionalUser.isEmpty()) throw new IllegalArgumentException("No existe el usuario con el id " + id);
        Users originalInfo= optionalUser.get();
        if (updatedUser.getName()!= null) originalInfo.setName(updatedUser.getName());
        if (updatedUser.getLastName()!= null) originalInfo.setLastName(updatedUser.getLastName());
        if (updatedUser.getEmail()!= null) originalInfo.setEmail(updatedUser.getEmail());
        if (updatedUser.getPassword()!= null) originalInfo.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        return usersRepository.save(originalInfo);
    }

    @Override
    public boolean validateUser(Users user) {
        Optional<Users> optionalUsers = usersRepository.findByEmail(user.getEmail());
        if(optionalUsers.isEmpty())throw new IllegalArgumentException("El correo o la contraseña son incorrectos");
        //Comparamos las contraseñas. Primero la contraseña que viene en la peticion y luego la que tenemos almacenada en la BD.
        //EL metodo matches retorna true si coinciden o false si no coinciden.
        return passwordEncoder.matches(user.getPassword(),optionalUsers.get().getPassword() );
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usersRepository.findByEmail(email).orElseThrow(
                ()-> new UsernameNotFoundException("No se encontró el usuario con el email " +email)
        );
    }
}
