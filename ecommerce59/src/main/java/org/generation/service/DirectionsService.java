package org.generation.service;


import lombok.AllArgsConstructor;
import org.generation.dto.DirectionRequest;
import org.generation.model.Directions;
import org.generation.model.Users;
import org.generation.repository.DirectionsRepository;
import org.generation.repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class DirectionsService {
    private final DirectionsRepository directionsRepository;
    private final UsersRepository usersRepository;

    public Users addDirectionUser(Long userId, DirectionRequest directionRequest){
        Users user = usersRepository.findById(userId).orElseThrow(
                () -> new IllegalArgumentException("No existe el usuario con el id " + userId)
        );
        Directions direction = new Directions();
        if(directionRequest.getStreet() != null) direction.setStreet(directionRequest.getStreet());
        if(directionRequest.getCountry() != null) direction.setCountry(directionRequest.getCountry());
        if(directionRequest.getSuburb() != null) direction.setSuburb(directionRequest.getSuburb());
        if(directionRequest.getZipCode() != null) direction.setZipCode(directionRequest.getZipCode());
        //Asociando el usuario a la direccion
        direction.setUser(user);
        //guardando en la bd la direccion
        directionsRepository.save(direction);
        //guardando la direccion en el list del usuario
        user.getDirections().add(direction);
        //actualizando el usuario en la bd
        return usersRepository.save(user);
    }

    public List<Directions> getDirectionsByUserId(Long userId){
        Optional<Users> optionalUser = usersRepository.findById(userId);
        if(optionalUser.isEmpty()) throw new IllegalArgumentException("");
        Users user =  optionalUser.get();
        return user.getDirections();
    }

    public Directions updateDirection(Long userId,Long directionId, DirectionRequest directionRequest){
        if(!usersRepository.existsById(userId)) throw new IllegalArgumentException("No existe el usuario con el id " + userId);
        Directions direction = directionsRepository.findById(directionId).orElseThrow(
                () ->  new IllegalArgumentException("No existe una direccion con el id " + directionId)
        );
        if(!direction.getUser().getId().equals(userId))throw new IllegalArgumentException("El id del usuario no coincide con el de la direccion") ;
        if(directionRequest.getStreet() != null) direction.setStreet(directionRequest.getStreet());
        if(directionRequest.getCountry() != null) direction.setCountry(directionRequest.getCountry());
        if(directionRequest.getSuburb() != null) direction.setSuburb(directionRequest.getSuburb());
        if(directionRequest.getZipCode() != null) direction.setZipCode(directionRequest.getZipCode());
        return directionsRepository.save(direction);
    }

    public Directions getDirectionById(Long userId, Long directionId){
        if(!usersRepository.existsById(userId)) throw new IllegalArgumentException("No existe el usuario con el id " + userId);
        Directions direction = directionsRepository.findById(directionId).orElseThrow(
                () ->  new IllegalArgumentException("No existe una direccion con el id " + directionId)
        );
        if(!direction.getUser().getId().equals(userId))throw new IllegalArgumentException("El id del usuario no coincide con el de la direccion") ;
        return direction;
    }

    public Directions deleteDirectionById(Long userId, Long directionId){
        if(!usersRepository.existsById(userId)) throw new IllegalArgumentException("No existe el usuario con el id " + userId);
        Directions direction = directionsRepository.findById(directionId).orElseThrow(
                () ->  new IllegalArgumentException("No existe una direccion con el id " + directionId)
        );
        if(!direction.getUser().getId().equals(userId))throw new IllegalArgumentException("El id del usuario no coincide con el de la direccion") ;
        directionsRepository.deleteById(directionId);
        return direction;
    }

}