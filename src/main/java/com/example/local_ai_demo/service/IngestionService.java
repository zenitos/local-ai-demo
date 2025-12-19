package com.example.local_ai_demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngestionService {

    private static final Logger log = LoggerFactory.getLogger(IngestionService.class);
    private final VectorStore vectorStore;

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void ingest(Resource resource) {
        try {
            log.info("Ingesting document: " + resource.getFilename());

            // 1. Read (Tika handles PDF, Docx, Txt)
            TikaDocumentReader reader = new TikaDocumentReader(resource);
            List<Document> documents = reader.get();

            // 2. Split (Critical for RAG to work well)
            TokenTextSplitter splitter = new TokenTextSplitter();
            List<Document> splitDocuments = splitter.apply(documents);

            // 3. Store (Embeds and saves to Vector DB)
            vectorStore.add(splitDocuments);

            log.info("Successfully ingested " + splitDocuments.size() + " chunks.");
        } catch (Exception e) {
            log.error("Failed to ingest document", e);
            throw new RuntimeException("Ingestion failed", e);
        }
    }
}