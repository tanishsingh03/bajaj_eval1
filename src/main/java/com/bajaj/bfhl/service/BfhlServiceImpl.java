package com.bajaj.bfhl.service;

import com.bajaj.bfhl.config.UserProperties;
import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private final UserProperties userProperties;

    public BfhlServiceImpl(UserProperties userProperties) {
        this.userProperties = userProperties;
    }

    @Override
    public BfhlResponse process(BfhlRequest request) {
        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        StringBuilder alphabeticalCharacters = new StringBuilder();
        BigInteger sum = BigInteger.ZERO;

        for (String item : request.data()) {
            String value = item == null ? "" : item;

            if (isInteger(value)) {
                BigInteger number = new BigInteger(value);
                sum = sum.add(number);
                if (number.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evenNumbers.add(value);
                } else {
                    oddNumbers.add(value);
                }
            } else if (isAlphabetic(value)) {
                alphabets.add(value.toUpperCase());
                alphabeticalCharacters.append(value);
            } else {
                specialCharacters.add(value);
            }
        }

        return new BfhlResponse(
                true,
                userProperties.userId(),
                userProperties.email(),
                userProperties.rollNumber(),
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                sum.toString(),
                buildAlternatingReverseString(alphabeticalCharacters)
        );
    }

    private boolean isInteger(String value) {
        return value.matches("-?\\d+");
    }

    private boolean isAlphabetic(String value) {
        return value.matches("[A-Za-z]+");
    }

    private String buildAlternatingReverseString(StringBuilder characters) {
        StringBuilder result = new StringBuilder();
        int outputIndex = 0;

        for (int i = characters.length() - 1; i >= 0; i--) {
            char ch = characters.charAt(i);
            result.append(outputIndex % 2 == 0
                    ? Character.toUpperCase(ch)
                    : Character.toLowerCase(ch));
            outputIndex++;
        }

        return result.toString();
    }
}
