package com.maksio.domain;

import com.maksio.domain.option.Cpu;
import com.maksio.domain.option.Ram;
import com.maksio.exception.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ComputerTest {

    private static final String NAME = "Office PC";
    private static final BigDecimal PRICE = new BigDecimal("2500.00");
    private static final int QUANTITY = 3;
    private static final Set<Ram> RAMS = Set.of(Ram.GB_8, Ram.GB_16);
    private static final Set<Cpu> CPUS = Set.of(Cpu.I3, Cpu.I5);

    @Test
    void shouldCreateComputerWhenDataIsValid() {
        // when
        Computer computer = new Computer(NAME, PRICE, QUANTITY, RAMS, CPUS);

        // then
        assertThat(computer.getName()).isEqualTo(NAME);
        assertThat(computer.getAllowedRams()).containsExactlyInAnyOrder(Ram.GB_8, Ram.GB_16);
        assertThat(computer.getAllowedCpus()).containsExactlyInAnyOrder(Cpu.I3, Cpu.I5);
    }

    @Test
    void shouldThrowWhenAllowedRamsAreEmpty() {
        // when & then
        assertThatThrownBy(() -> new Computer(NAME, PRICE, QUANTITY, Set.of(), CPUS))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed RAMs cannot be empty.");
    }

    @Test
    void shouldThrowWhenAllowedRamsAreNull() {
        // when & then
        assertThatThrownBy(() -> new Computer(NAME, PRICE, QUANTITY, null, CPUS))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed RAMs cannot be null.");
    }

    @Test
    void shouldThrowWhenAllowedCpusAreEmpty() {
        // when & then
        assertThatThrownBy(() -> new Computer(NAME, PRICE, QUANTITY, RAMS, Set.of()))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed CPUs cannot be empty.");
    }

    @Test
    void shouldThrowWhenAllowedCpusAreNull() {
        // when & then
        assertThatThrownBy(() -> new Computer(NAME, PRICE, QUANTITY, RAMS, null))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed CPUs cannot be null.");
    }

    @Test
    void shouldNotChangeAllowedRamsWhenOriginalSetChanges() {
        // given
        Set<Ram> rams = new HashSet<>(Set.of(Ram.GB_8));
        Computer computer = new Computer(NAME, PRICE, QUANTITY, rams, CPUS);

        // when
        rams.add(Ram.GB_32);

        // then
        assertThat(computer.getAllowedRams()).containsExactly(Ram.GB_8);
    }

    @Test
    void shouldNotAllowModifyingAllowedRams() {
        // given
        Computer computer = new Computer(NAME, PRICE, QUANTITY, RAMS, CPUS);

        // when & then
        assertThatThrownBy(() -> computer.getAllowedRams().add(Ram.GB_32))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}
