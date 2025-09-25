package com.example.vault;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.File;
import java.nio.file.Files;

public class Vault {
    private final File vaultFile;
    private final ObjectMapper mapper = new ObjectMapper();

    public Vault(File vaultFile) {
        this.vaultFile = vaultFile;
    }

    public void init(char[] password) throws Exception {
        if (!vaultFile.exists()) {
            ObjectNode root = mapper.createObjectNode();
            root.putArray("entries");
            mapper.writeValue(vaultFile, root);
        }
    }

    public ObjectNode load(char[] password) throws Exception {
        byte[] bytes = Files.readAllBytes(vaultFile.toPath());
        return (ObjectNode) mapper.readTree(bytes);
    }

    public void save(ObjectNode data, char[] password) throws Exception {
        mapper.writeValue(vaultFile, data);
    }
}
