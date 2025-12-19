package com.example.local_ai_demo.config;

import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.ai.document.DocumentReader;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class RAGConfig {

    private static final org.slf4j.Logger log = LoggerFactory.getLogger(RAGConfig.class);

    // @Value("classpath:/sample.txt") // 1. Load a sample document from resources
    // private Resource documentResource;

    // 2. Create In-memory Vector Store Bean that needs EmbeddingModel to convert
    // text to vectors
    @Bean
    public VectorStore vectorStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }

    // @Bean
    // public ApplicationRunner loadData(VectorStore vectorStore) {
    // return args -> {
    // log.info("Loading document: " + documentResource.getFilename());
    // // 3. Read and process the document (e.g., using TikaDocumentReader)
    // DocumentReader reader = new TikaDocumentReader(documentResource);
    // List<Document> documents = reader.get();

    // // Split documents into smaller chunks if necessary
    // TokenTextSplitter splitter = new TokenTextSplitter(); // 500 tokens per chunk
    // List<Document> chunkedDocuments = splitter.apply(documents);

    // // 4. Add documents to the vector store
    // vectorStore.add(chunkedDocuments);
    // log.info("Document loading completed.. " + chunkedDocuments.size() + " chunks
    // added to Vector Store.");
    // };
    // }

}
