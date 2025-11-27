package org.sebi;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.MediaType;

@Path("/brain")
public class SebiMixer {

    @Inject
    BrainHarmonizer brainHarmonizer;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Brain hello(Brain body) {
      return brainHarmonizer.harmonize(body);
    }
}
