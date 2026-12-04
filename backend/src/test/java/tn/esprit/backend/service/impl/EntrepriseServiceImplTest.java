package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EntrepriseServiceImplTest {

    private EntrepriseRepository repository;
    private EntrepriseServiceImpl service;

    @BeforeEach
    void setUp() {
        repository = mock(EntrepriseRepository.class);
        service = new EntrepriseServiceImpl(repository);
    }

    @Test
    void retourneEntrepriseQuandIdentifiantExiste() {
        Entreprise entreprise = mock(Entreprise.class);
        when(repository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise resultat = service.getEntrepriseById(1L);

        assertSame(entreprise, resultat);
        verify(repository).findById(1L);
    }

    @Test
    void retourneNullQuandIdentifiantEstInconnu() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        Entreprise resultat = service.getEntrepriseById(99L);

        assertNull(resultat);
        verify(repository).findById(99L);
    }
}
