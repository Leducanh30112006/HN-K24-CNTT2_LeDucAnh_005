package com.ra.hn_k24_cntt2_leducanh_005.service;


import com.ra.hn_k24_cntt2_leducanh_005.model.Attraction;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class AttractionService {
    private final Map<Long, Attraction> attractionMap = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Attraction> findAll() {
        return new ArrayList<>(attractionMap.values());
    }

    public void save(Attraction attraction) {
        if (attraction.getId() == null) {
            attraction.setId(idGenerator.getAndIncrement());
        }
        attractionMap.put(attraction.getId(), attraction);
    }

    public Attraction findById(Long id) {
        return attractionMap.get(id);
    }

    public void delete(Long id) {
        attractionMap.remove(id);
    }

    public List<Attraction> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        String kw = keyword.toLowerCase();
        return attractionMap.values().stream()
                .filter(a -> a.getName().toLowerCase().contains(kw) || a.getLocation().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }
}
