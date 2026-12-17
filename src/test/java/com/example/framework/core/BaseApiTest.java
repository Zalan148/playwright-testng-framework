package com.example.framework.core;

import com.example.framework.config.ApiSecrets;
import com.example.framework.config.ApiSecretsLoader;
import com.example.framework.config.ConfigManager;
import com.example.framework.config.Environment;
import org.slf4j.Logger;
import org.testng.annotations.BeforeClass;

public class BaseApiTest {
    private static final Logger log =
            Log.getLogger(BaseApiTest.class);

    protected Environment env;
    protected ApiSecrets apiSecrets;

    @BeforeClass(alwaysRun = true)
    public void beforeClassSetup() {

        env = ConfigManager.getEnvironment();

        log.info("Running API tests against environment: {}",
                env.getName());

        apiSecrets = ApiSecretsLoader.load(env.getName());
    }
}
