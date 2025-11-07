package org.generation.service;

import org.generation.model.Users;

import java.util.List;

public interface UsersService {

    //Esta es la firma del metodo.
    public List<Users> getAllUsers();

    //firma del metodo (modificador de acceso, el tipo de retorno y los parametros que espera recibir)
    Users getUserbyId(Long id);

    Users addUser(Users user);

    Users deleteUserById(Long id);

    Users updateUserById(Long id, Users updatedUser);

    boolean validateUser(Users user);



}
