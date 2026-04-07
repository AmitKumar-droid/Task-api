package com.jspiders.taskapi.service;

import com.jspiders.taskapi.data.tags.CreateTagRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public interface TagService {
    ResponseEntity<String> addTag(CreateTagRequest createTagRequest);
}
