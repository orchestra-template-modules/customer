package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class CustomerResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(CustomerResources)

    @Path("/customer")
    static void customer() {
        logger.info("Customer service called")
    }
}
