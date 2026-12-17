package com.alibaba.otter.canal.client.adapter.phoenix.test;

import com.alibaba.otter.canal.client.adapter.phoenix.PhoenixAdapter;
import com.alibaba.otter.canal.client.adapter.support.OuterAdapterConfig;
import org.junit.Assert;
import org.junit.Test;

import java.util.Collections;

public class PhoenixAdapterInitTest {

    @Test
    public void failsWhenDriverCannotBeLoaded() {
        String driver = "com.example.missing.PhoenixDriver";
        OuterAdapterConfig config = new OuterAdapterConfig();
        config.setKey("test");
        config.setProperties(Collections.singletonMap("jdbc.driverClassName", driver));

        try {
            new PhoenixAdapter().init(config, null);
            Assert.fail("Expected initialization to fail for a missing JDBC driver");
        } catch (IllegalStateException e) {
            Assert.assertTrue(e.getMessage().contains(driver));
            Assert.assertTrue(e.getCause() instanceof ClassNotFoundException);
        }
    }

    @Test
    public void rejectsMissingOrBlankDriverClassName() {
        assertMissingDriver(new OuterAdapterConfig());

        OuterAdapterConfig config = new OuterAdapterConfig();
        config.setProperties(Collections.singletonMap("jdbc.driverClassName", " "));
        assertMissingDriver(config);
    }

    private void assertMissingDriver(OuterAdapterConfig config) {
        try {
            new PhoenixAdapter().init(config, null);
            Assert.fail("Expected a missing or blank JDBC driver name to be rejected");
        } catch (IllegalArgumentException e) {
            Assert.assertTrue(e.getMessage().contains("jdbc.driverClassName"));
        }
    }
}
