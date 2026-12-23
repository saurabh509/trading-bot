package dev.saurabh.tradingbot.api;

import dev.saurabh.tradingbot.broker.OrderRequest;
import dev.saurabh.tradingbot.broker.OrderResult;
import dev.saurabh.tradingbot.execution.OrderExecutionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class PaperOrderController {
    private final OrderExecutionService executionService;

    public PaperOrderController(OrderExecutionService executionService) {
        this.executionService = executionService;
    }

    @PostMapping("/paper")
    public OrderResult placePaperOrder(@Valid @RequestBody OrderRequest request) {
        return executionService.placePaperOrder(request);
    }
}
