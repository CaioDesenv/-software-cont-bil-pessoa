package com.example.repositories;

import com.example.model.Obligation;
import java.util.ArrayList;
import java.util.List;
import lombok.Data;

public class ObligationRepository extends JsonRepository<ObligationRepository.ObligationData> {
    private List<Obligation> obligations;
    
    public ObligationRepository() {
        super("obligations.json", ObligationData.class);
        loadData();
    }
    
    private void loadData() {
        ObligationData data = loadFromFile();
        if (data == null) {
            obligations = new ArrayList<>();
        } else {
            obligations = data.getObligations();
        }
    }
    
    public void save() {
        ObligationData data = new ObligationData();
        data.setObligations(obligations);
        saveToFile(data);
    }
    
    public List<Obligation> findAll() {
        return new ArrayList<>(obligations);
    }
    
    public void save(Obligation obligation) {
        if (obligation.getId() == null) {
            obligation.setId(generateId());
        }
        obligations.removeIf(o -> o.getId().equals(obligation.getId()));
        obligations.add(obligation);
        save();
    }
    
    public void delete(Long id) {
        obligations.removeIf(o -> o.getId().equals(id));
        save();
    }
    
    private Long generateId() {
        return obligations.stream()
                .mapToLong(Obligation::getId)
                .max()
                .orElse(0) + 1;
    }
    
    @Data
    public static class ObligationData {
        private List<Obligation> obligations = new ArrayList<>();
    }
}