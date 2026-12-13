package com.akrishtYadav.vercelUploadService.dto;

public class DeployRequest {
    private String repoUrl;
    public  String getRepoUrl() {
        return repoUrl;
    }
    public void setRepoUrl(String repoUrl) {
        this.repoUrl = repoUrl;
    }
}
