package com.solvd.uber.services.payment;

import com.solvd.uber.exceptions.TokenizationException;
import com.solvd.uber.models.CardInput;
import com.solvd.uber.services.interfaces.ITokenService;

import java.util.UUID;

public final class BankTokenizationService implements ITokenService {
    private BankTokenizationService() {}
    private static final class Holder { private static final BankTokenizationService I = new BankTokenizationService(); }
    public static BankTokenizationService getInstance() { return Holder.I; }

    @Override
    public String tokenize(CardInput input) throws TokenizationException {
        if (input == null) throw new TokenizationException("Card input is required for tokenization");
        try {
            return "tok_" + UUID.randomUUID();
        } finally {
            input.wipe();
        }
    }
}
