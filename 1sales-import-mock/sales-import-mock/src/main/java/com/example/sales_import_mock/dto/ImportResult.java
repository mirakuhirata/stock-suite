package com.example.sales_import_mock.dto;

import java.util.List;

public record ImportResult(int added, List<String> warnings, List<RowError> errors) {
    public record RowError(int row, String field, String message) {}
}
