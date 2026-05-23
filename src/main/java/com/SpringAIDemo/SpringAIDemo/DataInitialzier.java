package com.SpringAIDemo.SpringAIDemo;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.reader.TextReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitialzier {
    @Autowired
    private VectorStore vectorStore;

    @PostConstruct
    private void loadData(){
        TextReader textReader = new TextReader(new ClassPathResource("product_details.txt"));
        TokenTextSplitter spliter = TokenTextSplitter.builder()
//                .withChunkSize(500)
//                .withMinChunkSizeChars(30)
//                .withMinChunkLengthToEmbed(20)
//                .withMaxNumChunks(500)
//                .withKeepSeparator(true)
                .build(); // It spilts the document into multiple chunks,each chunk will be document
        List<Document>documents = spliter.split(textReader.get());
        // The above line
        // textReader.get() -> return the file
        // spliter.split(product_details) -> splits the document
        vectorStore.add(documents);

    }
}
