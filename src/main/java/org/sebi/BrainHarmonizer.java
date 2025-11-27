package org.sebi;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.quarkiverse.langchain4j.RegisterAiService;

@RegisterAiService
public interface BrainHarmonizer {

    @SystemMessage("You are a AI that turns brain Frequencies into tunes")
    @UserMessage("""
           Given this list of frequencies : {brain.brainChunks}, harmonize them into a tune but try to stay as close as possible to the original frequencies and return the harmonized tunes in a list of harmonized chunks. 
           If the frequencies are too far from each other, you can harmonize them by adding or subtracting a constant value to each frequency.
           No frequency should be lower than 100 but don't repeat too much the 100 frequency.
            """)
    Brain harmonize(Brain brain);
    
}
