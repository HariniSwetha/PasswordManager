package com.example.vault;

import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;

public class VaultTest {

    @Test
    public void testInitLoadSave() throws Exception {
        File tmp = new File("storage/test_vault.json");
        if (tmp.exists()) tmp.delete();
        Vault vault = new Vault(tmp);
        char[] pw = "testpass".toCharArray();

        vault.init(pw);
        ObjectNode data = vault.load(pw);
        Assertions.assertTrue(data.has("entries"));

        data.putArray("entries").addObject().put("site","example");
        vault.save(data,pw);

        ObjectNode loaded = vault.load(pw);
        Assertions.assertEquals(1, loaded.get("entries").size());
    }
}
