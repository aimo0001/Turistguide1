package com.example.touristguideapi.repository;

import com.example.touristguideapi.model.TouristAttraction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Repository
public class TouristRepository {
    private final List<TouristAttraction> storeAttractions = new ArrayList<>();

    public TouristRepository() {
        storeAttractions.add(new TouristAttraction("Tivoli", "Forlystelsespark i København centrum", "København", Arrays.asList("Forlystelser", "Familie")));
        storeAttractions.add(new TouristAttraction("Den Lille Havfrue", "Kendt statue ved Langelinie", "København", Arrays.asList("Gratis", "Historie")));
        storeAttractions.add(new TouristAttraction("Dyrehaven", "Naturpark med skovområde", "Kongens Lyngby", Arrays.asList("Natur", "Gratis")));
    }
    public List<TouristAttraction> findAll() {return new ArrayList<>(storeAttractions);}

    public Optional<TouristAttraction> findByName(String name) {
        return storeAttractions.stream().filter(a -> a.getName().equalsIgnoreCase(name)).findFirst();
    }

    public TouristAttraction upsert(TouristAttraction a){
        deleteByName(a.getName());
        storeAttractions.add(a);
        return a;
    }

    public boolean deleteByName(String name) {
        return storeAttractions.removeIf(a -> a.getName().equalsIgnoreCase(name));
    }
}
