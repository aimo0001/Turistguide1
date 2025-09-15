package com.example.touristguideapi.service;

import com.example.touristguideapi.model.TouristAttraction;
import org.springframework.stereotype.Service;
import com.example.touristguideapi.repository.TouristRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TouristService {
    private final TouristRepository repo;
    public TouristService(TouristRepository repo) {this.repo = repo;}

    public List<TouristAttraction> all(){return repo.findAll();}
    public Optional<TouristAttraction> one(String name){return repo.findByName(name);}
    public TouristAttraction save(String name, String description){return repo.upsert(new TouristAttraction(name, description, "Ukendt by", new ArrayList<>()));}
    public boolean remove(String name){return repo.deleteByName(name);}
    }

