package com.bajaj.bfhl.service;

import com.bajaj.bfhl.config.UserProperties;
import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BfhlServiceImplTest {

    private final BfhlService service = new BfhlServiceImpl(
            new UserProperties("john doe", "17091999", "john@xyz.com", "ABCD123")
    );

    @Test
    void processesExampleA() {
        BfhlResponse response = service.process(new BfhlRequest(List.of("a", "1", "334", "4", "R", "$")));

        assertThat(response.success()).isTrue();
        assertThat(response.userId()).isEqualTo("john_doe_17091999");
        assertThat(response.oddNumbers()).containsExactly("1");
        assertThat(response.evenNumbers()).containsExactly("334", "4");
        assertThat(response.alphabets()).containsExactly("A", "R");
        assertThat(response.specialCharacters()).containsExactly("$");
        assertThat(response.sum()).isEqualTo("339");
        assertThat(response.concatString()).isEqualTo("Ra");
    }

    @Test
    void processesExampleB() {
        BfhlResponse response = service.process(new BfhlRequest(List.of("2", "a", "y", "4", "&", "-", "*", "5", "92", "b")));

        assertThat(response.oddNumbers()).containsExactly("5");
        assertThat(response.evenNumbers()).containsExactly("2", "4", "92");
        assertThat(response.alphabets()).containsExactly("A", "Y", "B");
        assertThat(response.specialCharacters()).containsExactly("&", "-", "*");
        assertThat(response.sum()).isEqualTo("103");
        assertThat(response.concatString()).isEqualTo("ByA");
    }

    @Test
    void processesExampleC() {
        BfhlResponse response = service.process(new BfhlRequest(List.of("A", "ABCD", "DOE")));

        assertThat(response.oddNumbers()).isEmpty();
        assertThat(response.evenNumbers()).isEmpty();
        assertThat(response.alphabets()).containsExactly("A", "ABCD", "DOE");
        assertThat(response.specialCharacters()).isEmpty();
        assertThat(response.sum()).isEqualTo("0");
        assertThat(response.concatString()).isEqualTo("EoDdCbAa");
    }
}
