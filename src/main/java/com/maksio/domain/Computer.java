package com.maksio.domain;

import com.maksio.domain.option.Cpu;
import com.maksio.domain.option.Ram;
import com.maksio.validator.Validation;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Set;

@Getter
public final class Computer extends Product {
    private final Set<Ram> allowedRams;
    private final Set<Cpu> allowedCpus;

    public Computer(String name, BigDecimal price, int availableQuantity, Set<Ram> allowedRams, Set<Cpu> allowedCpus) {
        super(name, price, availableQuantity);
        this.allowedRams = Set.copyOf(Validation.requireNotEmpty(allowedRams, "Allowed RAMs"));
        this.allowedCpus = Set.copyOf(Validation.requireNotEmpty(allowedCpus, "Allowed CPUs"));
    }
}
