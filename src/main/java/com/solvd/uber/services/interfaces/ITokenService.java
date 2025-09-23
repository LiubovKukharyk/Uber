package com.solvd.uber.services.interfaces;

import com.solvd.uber.exceptions.TokenizationException;
import com.solvd.uber.models.CardInput;

public interface ITokenService {
    String tokenize(CardInput input) throws TokenizationException;
}