package com.object;

public class Rq {
    private final String command;
    private final String param;

    public Rq(String input) {
        String[] parts = input.trim().split(" ", 2);
        this.command = parts.length > 0 ? parts[0] : "";
        this.param = parts.length > 1 ? parts[1].trim() : null;
    }

    public String getCommand() {
        return command;
    }

    public String getParam() {
        return param;
    }

    public int getIdParam() {
        try {
            return param != null ? Integer.parseInt(param) : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
