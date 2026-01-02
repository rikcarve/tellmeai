package ch.carve.tellmeai;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import io.quarkiverse.langchain4j.RegisterAiService;
import io.smallrye.mutiny.Multi;
import jakarta.inject.Singleton;

@RegisterAiService
@Singleton
public interface AskAiService {

    @SystemMessage("Make a short summary about a topic without introduction, max 2-3 sentences" )
    @UserMessage("""
                Tell me about: '{text}'
            """)
    Multi<String> tellme(@V("text") String text);
}
