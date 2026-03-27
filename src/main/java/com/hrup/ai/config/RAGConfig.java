package com.hrup.ai.config;


import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 加载RAG
 */
@Configuration
public class RAGConfig {

    @Resource
    private EmbeddingModel qwenembeddingModel;

    @Resource
    private EmbeddingStore embeddingStore;

    @Bean
    public ContentRetriever contentRetriever() {
        // ----------- RAG -----------
        //1.获取文档
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("src/main/resources/docs");
        //2.切割文档，每个文档按照段落分割，最大1000字符，每次最多重叠200个字符
        DocumentByParagraphSplitter documentByParagraphSplitter = new DocumentByParagraphSplitter(1000, 200);
        //3.自定义文件加载器，把切割后的文档转化为向量保存到向量存储库中
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(documentByParagraphSplitter)
                //为了提高文档质量，为每个切割后的碎片TextSegment添加文档名作为元信息
                .textSegmentTransformer(textSegment -> textSegment.from(textSegment.metadata().getString("fileName")
                        + "\n" + textSegment.text(), textSegment.metadata()))
                .embeddingModel(qwenembeddingModel)
                //使用的向量模型
                .embeddingStore(embeddingStore)
                .build();

        //加载文档
        ingestor.ingest(documents);

        //自定义内容加载器
        EmbeddingStoreContentRetriever contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(qwenembeddingModel)
                .maxResults(5) // 最多返回5个结果
                .minScore(0.75)// 过滤掉分数小于0.75的向量
                .build();
        return contentRetriever;
    }

}
