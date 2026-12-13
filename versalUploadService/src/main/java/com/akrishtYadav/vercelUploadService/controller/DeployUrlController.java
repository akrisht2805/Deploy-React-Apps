package com.akrishtYadav.vercelUploadService.controller;

import com.akrishtYadav.vercelUploadService.dto.DeployRequest;
import com.akrishtYadav.vercelUploadService.dto.DeployResponse;
import com.akrishtYadav.vercelUploadService.service.DeployUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class DeployUrlController {

    @Autowired
    private final DeployUrlService deployUrlService;

    public DeployUrlController(DeployUrlService deployUrlService) {
        this.deployUrlService = deployUrlService;
    }

    @PostMapping("/deploy")
    public ResponseEntity<DeployResponse> deployURL(@RequestBody DeployRequest deployRequest) {
        String repoUrl = deployRequest.getRepoUrl();
        String id = deployUrlService.deployURL(repoUrl);
        DeployResponse deployResponse = new DeployResponse(id, "Repository cloned successfully");
        return ResponseEntity.ok(deployResponse);
    }

}
