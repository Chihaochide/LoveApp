package com.ax.ai.axailoveapp.rag;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.markdown.MarkdownDocumentReader;
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class LoveAppMarkDownDocumentLoader {

    private final ResourcePatternResolver resourcePatternResolver;
    public LoveAppMarkDownDocumentLoader(ResourcePatternResolver resourcePatternResolver) {
        this.resourcePatternResolver = resourcePatternResolver;
    }


    public List<Document> loadDocuments() {
        try {
            Resource[] resources = resourcePatternResolver.getResources("classpath:document/*.md");

            String regex = "-\\s(.*?)篇";
            Pattern pattern = Pattern.compile(regex);
            List<Document> allDocuments = new ArrayList<>();
            for (Resource resource : resources) {
                String statue = "未知";
                String fileName =  resource.getFilename();

                Matcher matcher = pattern.matcher(fileName);
                if (matcher.find()){
                    statue = matcher.group(1);
                }

                MarkdownDocumentReaderConfig markdownConfig = MarkdownDocumentReaderConfig.builder()
                        .withAdditionalMetadata("statue", statue)
                        .withAdditionalMetadata("fileName", fileName)
                        .build();
                MarkdownDocumentReader markdownDocumentReader = new MarkdownDocumentReader(resource, markdownConfig);
                allDocuments.addAll(markdownDocumentReader.get());
            }
            return allDocuments;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }


}
