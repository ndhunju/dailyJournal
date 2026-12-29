package com.ndhunju.dailyjournal.test;

import android.content.Context;
import android.util.JsonWriter;

import androidx.test.platform.app.InstrumentationRegistry;

import com.ndhunju.dailyjournal.model.Party;
import com.ndhunju.dailyjournal.service.json.JsonConverterStream;
import com.ndhunju.dailyjournal.service.json.JsonConverterString;
import com.ndhunju.dailyjournal.service.json.JsonKeys;

import org.json.JSONObject;
import org.junit.Test;

import java.io.StringWriter;

import static org.junit.Assert.assertEquals;

public class PartyAddressBackupTest {

    @Test
    public void bothBackupWritersPreserveMultilineAddresses() throws Exception {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        Party party = new Party("Test", -1);
        party.setAddress("Apartment 2\nKathmandu, नेपाल");

        JSONObject json = JsonConverterString.getInstance(context).toJSON(party);
        assertEquals(party.getAddress(), JsonConverterString.getParty(json).getAddress());

        StringWriter buffer = new StringWriter();
        try (JsonWriter writer = new JsonWriter(buffer)) {
            JsonConverterStream.getInstance(context).writeParty(writer, party);
        }
        assertEquals(party.getAddress(), new JSONObject(buffer.toString()).getString(JsonKeys.KEY_ADDRESS));

        json.remove(JsonKeys.KEY_ADDRESS);
        assertEquals("", JsonConverterString.getParty(json).getAddress());
    }
}
