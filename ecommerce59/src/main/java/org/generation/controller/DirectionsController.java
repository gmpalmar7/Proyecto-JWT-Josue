package org.generation.controller;

import lombok.AllArgsConstructor;
import org.generation.dto.DirectionRequest;
import org.generation.model.Directions;
import org.generation.model.Users;
import org.generation.service.DirectionsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path="/api/directions")
@AllArgsConstructor
public class DirectionsController {
    private final DirectionsService directionsService;

    @PostMapping
    public Users addDirectionUser(@RequestParam(name="userId",required = true)Long id, @RequestBody DirectionRequest direction){
        return directionsService.addDirectionUser(id, direction);
    }

    @GetMapping
    public List<Directions> getDirectionsByUserId(@RequestParam(required = true) Long userId){
        return this.directionsService.getDirectionsByUserId(userId);
    }

    @GetMapping(path = "/single")
    public Directions getDirectionById(@RequestParam(required = true) Long userId, @RequestParam(required = true) Long directionId){
        return this.directionsService.getDirectionById(userId, directionId);
    }

    @PutMapping
    public Directions updateDirection(@RequestParam(required = true) Long userId, @RequestParam(required = true) Long directionId,@RequestBody DirectionRequest direction){
        return  directionsService.updateDirection(userId,directionId, direction);
    }

    @DeleteMapping
    public Directions deleteDirectionById(@RequestParam(required = true) Long userId, @RequestParam(required = true) Long directionId){
        return directionsService.deleteDirectionById(userId,directionId);
    }

}