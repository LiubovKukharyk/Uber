package com.solvd.uber.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.Arrays;

public class CardInput {
    @JsonIgnore private char[] pan;
    @JsonIgnore private char[] cvv;
    private String expiry;
    private String cardHolder;

    public CardInput(char[] pan, char[] cvv, String expiry, String cardHolder) {
        this.pan = pan;
        this.cvv = cvv;
        this.expiry = expiry;
        this.cardHolder = cardHolder;
    }

    public char[] getPan() { return pan; }
    public char[] getCvv() { return cvv; }
    public String getExpiry() { return expiry; }
    public String getCardHolder() { return cardHolder; }

    public void wipe() {
        if (pan != null) Arrays.fill(pan, '\0');
        if (cvv != null) Arrays.fill(cvv, '\0');
        pan = null; cvv = null; expiry = null; cardHolder = null;
    }
}
