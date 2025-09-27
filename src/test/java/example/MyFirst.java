package example;

import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static io.gatling.javaapi.core.CoreDsl.exec;
import static io.gatling.javaapi.core.CoreDsl.scenario;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

/**
 *
 * @author Carl
 */
public class MyFirst extends Simulation {

    // HTTP Protocol with HTTP/2 enabled
    HttpProtocolBuilder httpProtocol = http
            .baseUrl("https://localhost:8443")
            .enableHttp2()
            .disableWarmUp();

    // Scenario: two sequential requests per user
    ScenarioBuilder scn = scenario("HTTP2 Connection Tracking")
            .repeat(1000).on(  // total requests per user
                    exec(
                            http("Request1")
                                    .get("/greet")
                                    .check(status().is(200))
                    ).pause(0));

    {
        setUp(
                scn.injectOpen(atOnceUsers(500)) // x users instantly
        ).protocols(httpProtocol);
    }
}