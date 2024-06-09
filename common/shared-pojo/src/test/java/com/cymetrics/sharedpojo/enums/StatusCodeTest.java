package com.cymetrics.sharedpojo.enums;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class StatusCodeTest {

    @Test
    void testStatusCodeValues() {
        assertThat(StatusCode.OK.getValue()).isEqualTo(200);
        assertThat(StatusCode.CREATED.getValue()).isEqualTo(201);
        assertThat(StatusCode.ACCEPTED.getValue()).isEqualTo(202);
        assertThat(StatusCode.NO_CONTENT.getValue()).isEqualTo(204);
        assertThat(StatusCode.MOVED_PERMANENTLY.getValue()).isEqualTo(301);
        assertThat(StatusCode.FOUND.getValue()).isEqualTo(302);
        assertThat(StatusCode.SEE_OTHER.getValue()).isEqualTo(303);
        assertThat(StatusCode.NOT_MODIFIED.getValue()).isEqualTo(304);
        assertThat(StatusCode.TEMPORARY_REDIRECT.getValue()).isEqualTo(307);
        assertThat(StatusCode.PERMANENT_REDIRECT.getValue()).isEqualTo(308);
        assertThat(StatusCode.BAD_REQUEST.getValue()).isEqualTo(400);
        assertThat(StatusCode.UNAUTHORIZED.getValue()).isEqualTo(401);
        assertThat(StatusCode.FORBIDDEN.getValue()).isEqualTo(403);
        assertThat(StatusCode.NOT_FOUND.getValue()).isEqualTo(404);
        assertThat(StatusCode.METHOD_NOT_ALLOWED.getValue()).isEqualTo(405);
        assertThat(StatusCode.NOT_ACCEPTABLE.getValue()).isEqualTo(406);
        assertThat(StatusCode.PROXY_AUTHENTICATION_REQUIRED.getValue()).isEqualTo(407);
        assertThat(StatusCode.REQUEST_TIMEOUT.getValue()).isEqualTo(408);
        assertThat(StatusCode.CONFLICT.getValue()).isEqualTo(409);
        assertThat(StatusCode.GONE.getValue()).isEqualTo(410);
        assertThat(StatusCode.LENGTH_REQUIRED.getValue()).isEqualTo(411);
        assertThat(StatusCode.PRECONDITION_FAILED.getValue()).isEqualTo(412);
        assertThat(StatusCode.PAYLOAD_TOO_LARGE.getValue()).isEqualTo(413);
        assertThat(StatusCode.URI_TOO_LONG.getValue()).isEqualTo(414);
        assertThat(StatusCode.UNSUPPORTED_MEDIA_TYPE.getValue()).isEqualTo(415);
        assertThat(StatusCode.RANGE_NOT_SATISFIABLE.getValue()).isEqualTo(416);
        assertThat(StatusCode.EXPECTATION_FAILED.getValue()).isEqualTo(417);
        assertThat(StatusCode.TOO_MANY_REQUESTS.getValue()).isEqualTo(429);
        assertThat(StatusCode.INTERNAL_SERVER_ERROR.getValue()).isEqualTo(500);
        assertThat(StatusCode.NOT_IMPLEMENTED.getValue()).isEqualTo(501);
        assertThat(StatusCode.BAD_GATEWAY.getValue()).isEqualTo(502);
        assertThat(StatusCode.SERVICE_UNAVAILABLE.getValue()).isEqualTo(503);
        assertThat(StatusCode.GATEWAY_TIMEOUT.getValue()).isEqualTo(504);
    }

    @Test
    void testEnumValuesExistence() {
        for (StatusCode statusCode : StatusCode.values()) {
            assertThat(statusCode).isNotNull();
            assertThat(statusCode.getValue()).isNotNull();
        }
    }

    @Test
    void testEnumValueOf() {
        assertThat(StatusCode.valueOf("OK")).isEqualTo(StatusCode.OK);
        assertThat(StatusCode.valueOf("CREATED")).isEqualTo(StatusCode.CREATED);
        assertThat(StatusCode.valueOf("ACCEPTED")).isEqualTo(StatusCode.ACCEPTED);
        assertThat(StatusCode.valueOf("NO_CONTENT")).isEqualTo(StatusCode.NO_CONTENT);
        assertThat(StatusCode.valueOf("MOVED_PERMANENTLY")).isEqualTo(StatusCode.MOVED_PERMANENTLY);
        assertThat(StatusCode.valueOf("FOUND")).isEqualTo(StatusCode.FOUND);
        assertThat(StatusCode.valueOf("SEE_OTHER")).isEqualTo(StatusCode.SEE_OTHER);
        assertThat(StatusCode.valueOf("NOT_MODIFIED")).isEqualTo(StatusCode.NOT_MODIFIED);
        assertThat(StatusCode.valueOf("TEMPORARY_REDIRECT")).isEqualTo(StatusCode.TEMPORARY_REDIRECT);
        assertThat(StatusCode.valueOf("PERMANENT_REDIRECT")).isEqualTo(StatusCode.PERMANENT_REDIRECT);
        assertThat(StatusCode.valueOf("BAD_REQUEST")).isEqualTo(StatusCode.BAD_REQUEST);
        assertThat(StatusCode.valueOf("UNAUTHORIZED")).isEqualTo(StatusCode.UNAUTHORIZED);
        assertThat(StatusCode.valueOf("FORBIDDEN")).isEqualTo(StatusCode.FORBIDDEN);
        assertThat(StatusCode.valueOf("NOT_FOUND")).isEqualTo(StatusCode.NOT_FOUND);
        assertThat(StatusCode.valueOf("METHOD_NOT_ALLOWED")).isEqualTo(StatusCode.METHOD_NOT_ALLOWED);
        assertThat(StatusCode.valueOf("NOT_ACCEPTABLE")).isEqualTo(StatusCode.NOT_ACCEPTABLE);
        assertThat(StatusCode.valueOf("PROXY_AUTHENTICATION_REQUIRED")).isEqualTo(StatusCode.PROXY_AUTHENTICATION_REQUIRED);
        assertThat(StatusCode.valueOf("REQUEST_TIMEOUT")).isEqualTo(StatusCode.REQUEST_TIMEOUT);
        assertThat(StatusCode.valueOf("CONFLICT")).isEqualTo(StatusCode.CONFLICT);
        assertThat(StatusCode.valueOf("GONE")).isEqualTo(StatusCode.GONE);
        assertThat(StatusCode.valueOf("LENGTH_REQUIRED")).isEqualTo(StatusCode.LENGTH_REQUIRED);
        assertThat(StatusCode.valueOf("PRECONDITION_FAILED")).isEqualTo(StatusCode.PRECONDITION_FAILED);
        assertThat(StatusCode.valueOf("PAYLOAD_TOO_LARGE")).isEqualTo(StatusCode.PAYLOAD_TOO_LARGE);
        assertThat(StatusCode.valueOf("URI_TOO_LONG")).isEqualTo(StatusCode.URI_TOO_LONG);
        assertThat(StatusCode.valueOf("UNSUPPORTED_MEDIA_TYPE")).isEqualTo(StatusCode.UNSUPPORTED_MEDIA_TYPE);
        assertThat(StatusCode.valueOf("RANGE_NOT_SATISFIABLE")).isEqualTo(StatusCode.RANGE_NOT_SATISFIABLE);
        assertThat(StatusCode.valueOf("EXPECTATION_FAILED")).isEqualTo(StatusCode.EXPECTATION_FAILED);
        assertThat(StatusCode.valueOf("TOO_MANY_REQUESTS")).isEqualTo(StatusCode.TOO_MANY_REQUESTS);
        assertThat(StatusCode.valueOf("INTERNAL_SERVER_ERROR")).isEqualTo(StatusCode.INTERNAL_SERVER_ERROR);
        assertThat(StatusCode.valueOf("NOT_IMPLEMENTED")).isEqualTo(StatusCode.NOT_IMPLEMENTED);
        assertThat(StatusCode.valueOf("BAD_GATEWAY")).isEqualTo(StatusCode.BAD_GATEWAY);
        assertThat(StatusCode.valueOf("SERVICE_UNAVAILABLE")).isEqualTo(StatusCode.SERVICE_UNAVAILABLE);
        assertThat(StatusCode.valueOf("GATEWAY_TIMEOUT")).isEqualTo(StatusCode.GATEWAY_TIMEOUT);
    }
}
