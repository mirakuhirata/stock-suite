//ダミーの-api
package com.example.sales_import_mock.controller;

import com.example.sales_import_mock.dto.AsyncAccepted;
import com.example.sales_import_mock.dto.ImportResult;
import com.example.sales_import_mock.dto.ImportResult.RowError;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
public class ImportSalesController {

    // 同期/非同期アップロード
    @PostMapping("/import-sales")
    public ResponseEntity<?> importSales(
            @RequestParam("file") MultipartFile file,
            @RequestParam(name = "mode", defaultValue = "sync") String mode) {

        if ("async".equalsIgnoreCase(mode)) {
          // 非同期受付
            return ResponseEntity.accepted()
                    .body(new AsyncAccepted("SF-" + Instant.now().toEpochMilli(), "QUEUED"));
        }

        String name = file.getOriginalFilename() == null ? "" : file.getOriginalFilename();
        if (!name.endsWith(".csv")) {
            return ResponseEntity.badRequest().body(Map.of(
                    "error", "VALIDATION_ERROR",
                    "errors", List.of(Map.of("row", null, "field", "file", "message", "csvのみ対応"))
            ));
        }

        var warnings = List.of("4行目: sale_at が将来日付です");
        var errors   = List.of(new RowError(3,"quantity","数値ではありません"));
        // 同期処理結果返却
        return ResponseEntity.ok(new ImportResult(2, warnings, errors));
    }

    // 履歴リスト
    @GetMapping("/import-sales/files")
    public List<Map<String,Object>> listFiles() {
        return List.of(
                Map.of("salesFileId","SF-1001","fileName","sales_2025-10-01.csv","status","DONE","updatedAt",Instant.now().toString(),"message","追加2件"),
                Map.of("salesFileId","SF-1002","fileName","sales_2025-10-02.csv","status","ERROR","updatedAt",Instant.now().toString(),"message","quantityエラー1件")
        );
    }
}
