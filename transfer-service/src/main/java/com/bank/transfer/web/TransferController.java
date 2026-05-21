package com.bank.transfer.web;

import com.bank.common.InternalHeaders;
import com.bank.common.dto.CreateTransferRequest;
import com.bank.common.dto.TransferResponse;
import com.bank.transfer.service.TransferOrchestrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferOrchestrationService transferService;

    public TransferController(TransferOrchestrationService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransferResponse create(@RequestHeader(InternalHeaders.USER_ID) Long userId,
                                   @Valid @RequestBody CreateTransferRequest request) {
        return transferService.createTransfer(userId, request);
    }

    @GetMapping("/{id}")
    public TransferResponse get(@RequestHeader(InternalHeaders.USER_ID) Long userId, @PathVariable UUID id) {
        return transferService.getTransfer(userId, id);
    }

    @GetMapping
    public List<TransferResponse> list(@RequestHeader(InternalHeaders.USER_ID) Long userId) {
        return transferService.listTransfers(userId);
    }
}
