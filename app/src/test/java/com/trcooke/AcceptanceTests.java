package com.trcooke;

import com.trcooke.dsl.Dsl;
import org.junit.jupiter.api.Test;

class AcceptanceTests extends Dsl {

    @Test void byDefaultRespondsWith404NotFound() {
        client.makeRequest("/");
        client.confirmResponseIs(404);
    }
}
