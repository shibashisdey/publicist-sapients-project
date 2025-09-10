package com.example.dummy.validation;

import com.example.dummy.exception.InvalidSearchQueryException;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class SearchQueryValidator {

    public void validate(String query) {
        if (!StringUtils.hasText(query)) {
            throw new InvalidSearchQueryException("Search query cannot be empty");
        }
    }
}
