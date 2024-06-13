package com.cymetrics.partner.domains.services;

import com.cymetrics.partner.domains.Partner;
import com.cymetrics.partner.domains.exceptions.PartnerCreationException;
import com.cymetrics.partner.domains.valueobjects.TaxId;
import com.cymetrics.partner.interfaces.persistences.PartnerRepository;
import com.cymetrics.webcomponents.exception.ResourceAlreadyExistsException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.dao.DataAccessException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class CreatePartnerServiceTest {

    private Partner partner;

    private TaxId fakeTaxId;

    @Mock
    private PartnerRepository partnerRepository;

    @InjectMocks
    private CreatePartnerService createPartnerService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        partner = mock(Partner.class);
        fakeTaxId = new TaxId("123456");
    }

    @Test
    public void test_positive_case_can_create_partner() {
        when(partner.provideTaxInfoForVerification()).thenReturn(fakeTaxId);
        when(partnerRepository.existsByTaxId(fakeTaxId)).thenReturn(false);
        createPartnerService.execute(partner);
        verify(partnerRepository, times(1)).save(partner);
    }

    @Test
    public void test_negative_case_throw_have_resource_already_exception() {
        when(partner.provideTaxInfoForVerification()).thenReturn(fakeTaxId);
        when(partnerRepository.existsByTaxId(fakeTaxId)).thenReturn(true);
        assertThrows(
            ResourceAlreadyExistsException.class,
            () -> createPartnerService.execute(partner)
        );
    }

    @Test
    public void test_negative_case_data_access_exception_should_be_thrown() {
        when(partner.provideTaxInfoForVerification()).thenReturn(fakeTaxId);
        when(partnerRepository.existsByTaxId(fakeTaxId)).thenReturn(false);
        doThrow(new DataAccessException("...") {}).when(partnerRepository).save(partner);
        assertThrows(PartnerCreationException.class, () -> createPartnerService.execute(partner));
    }

}
