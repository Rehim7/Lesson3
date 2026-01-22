package com.example.lesson3.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks")
@Slf4j
public class GithubWebHookController {

    @PostMapping("/github")
    public ResponseEntity<String> githubWebHook(@RequestBody String payload, @RequestHeader("X-GitHub-Event") String eventType) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode jsonNode = mapper.readTree(payload);

        String pusherName =  jsonNode.path("pusher").path("name").asText();
        String branch = jsonNode.path("ref").asText();
        String commitMessage = jsonNode.path("head_commit").path("message").asText();

        String repoName = jsonNode.path("repository").path("name").asText();

        log.info("------------------ ");

        log.info("Github Webhook Pusher Name : {} ", pusherName);
        log.info("Github Webhook Branch : {}", branch);
        log.info("Github Webhook Commit Message : {} ", commitMessage);
        log.info("Github Webhook Repo : {}", repoName);
        return ResponseEntity.ok().body(pusherName + " " + branch + " " + commitMessage);

    }


}

