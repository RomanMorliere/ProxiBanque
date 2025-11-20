package com.example.proxibanque_romanmorliere.controller;


import com.example.proxibanque_romanmorliere.service.VirementService.VirementService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementService virementService;

    @PostMapping
    public void faireVirement(@RequestBody VirementRequest request) {
        virementService.virement(
                request.getIdSource(),
                request.getIdDestination(),
                request.getMontant()
        );
    }

    @Data
    public static class VirementRequest {
        private Long idSource;
        private Long idDestination;
        private double montant;
    }
}
