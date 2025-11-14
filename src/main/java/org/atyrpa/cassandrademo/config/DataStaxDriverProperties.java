package org.atyrpa.cassandrademo.config;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.convert.DurationUnit;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.time.temporal.ChronoUnit;


@Component
@ConfigurationProperties(prefix = "datastax-java-driver")
@Validated
public class DataStaxDriverProperties {

    @NotNull
    private Basic basic = new Basic();

    @NotNull
    private Advanced advanced = new Advanced();

    public Basic getBasic() {
        return basic;
    }

    public void setBasic(Basic basic) {
        this.basic = basic;
    }

    public Advanced getAdvanced() {
        return advanced;
    }

    public void setAdvanced(Advanced advanced) {
        this.advanced = advanced;
    }

    public static class Basic {
        private String sessionName = "my-session";

        @NotNull
        private Request request = new Request();

        public String getSessionName() {
            return sessionName;
        }

        public void setSessionName(String sessionName) {
            this.sessionName = sessionName;
        }

        public Request getRequest() {
            return request;
        }

        public void setRequest(Request request) {
            this.request = request;
        }

        public static class Request {
            @DurationUnit(ChronoUnit.SECONDS)
            private Duration timeout = Duration.ofSeconds(10);

            public Duration getTimeout() {
                return timeout;
            }

            public void setTimeout(Duration timeout) {
                this.timeout = timeout;
            }
        }
    }

    public static class Advanced {
        @NotNull
        private Connection connection = new Connection();

        public Connection getConnection() {
            return connection;
        }

        public void setConnection(Connection connection) {
            this.connection = connection;
        }

        public static class Connection {
            @DurationUnit(ChronoUnit.SECONDS)
            private Duration initQueryTimeout = Duration.ofSeconds(10);

            public Duration getInitQueryTimeout() {
                return initQueryTimeout;
            }

            public void setInitQueryTimeout(Duration initQueryTimeout) {
                this.initQueryTimeout = initQueryTimeout;
            }
        }
    }
}
