package com.ultreon.devices.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ultreon.devices.DeviceConfig;
import com.ultreon.devices.Devices;
import com.ultreon.devices.ProtectedArrayList;
import com.ultreon.devices.api.utils.OnlineRequest;
import com.ultreon.devices.core.client.debug.ClientAppDebug;
import com.ultreon.devices.debug.DebugLog;
import com.ultreon.devices.util.SiteRegistration;
import dev.architectury.event.events.client.ClientPlayerEvent;

import java.util.List;
import java.util.Stack;
import java.util.concurrent.CompletableFuture;

public class DevicesClient {
    public static final List<SiteRegistration> SITE_REGISTRATIONS = new ProtectedArrayList<>();
    private static final String GITWEB_REGISTER_URL = "https://ultreon.gitlab.io/gitweb/site_register.json";
    @SuppressWarnings("MismatchedQueryAndUpdateOfCollection")
    private static final SiteRegisterStack SITE_REGISTER_STACK = new SiteRegisterStack();


    public static void preInit() {
        ClientAppDebug.register();
        setupSiteRegistrations();
    }

    private static void setupSiteRegistrations() {
        setupSiteRegistration(GITWEB_REGISTER_URL);
    }

    private static void setupSiteRegistration(String url) {
        SITE_REGISTER_STACK.push();

        OnlineRequest.getInstance().make(url, (success, response) -> CompletableFuture.runAsync(() -> {
            if (success) {
                JsonElement root = JsonParser.parseString(response);
                DebugLog.log("root = " + root);
                JsonArray rootArray = root.getAsJsonArray();
                for (JsonElement rootRegister : rootArray) {
                    DebugLog.log("rootRegister = " + rootRegister);
                    JsonObject elem = rootRegister.getAsJsonObject();
                    parseRegister(elem);
                }
            } else {
                Devices.LOGGER.error("Error occurred when loading site registrations at: {}", url);
                return;
            }
            SITE_REGISTER_STACK.pop();
        }));

    }

    private static void parseRegister(JsonObject elem) {
        var registrant = elem.get("registrant") != null ? elem.get("registrant").getAsString() : null;
        RegisterType type;
        JsonElement typeElem;
        if ((typeElem = elem.get("type")) != null && typeElem.isJsonPrimitive() && typeElem.getAsJsonPrimitive().isString()) {
            String asString = typeElem.getAsString();
            if (asString.equals("registration")) {
                type = RegisterType.REGISTRATION;
            } else if (asString.equals("site-register")) {
                type = RegisterType.SITE_REGISTER;
            } else {
                Devices.LOGGER.error("Invalid element type: {}", typeElem.getAsString());
                return;
            }
        } else {
            type = RegisterType.REGISTRATION;
        }

        if (type == RegisterType.REGISTRATION) {
            addRegistration(elem, registrant);
        } else {
            addSiteRegister(elem);
        }
    }

    private enum RegisterType {
        SITE_REGISTER, REGISTRATION
    }

    private static void addSiteRegister(JsonObject elem) {
        if (!elem.has("register") || !elem.get("register").isJsonPrimitive() || !elem.get("register").getAsJsonPrimitive().isString()) {
            return;
        }
        var registerUrl = elem.get("register").getAsString();
        try {
            setupSiteRegistration(registerUrl);
        } catch (Exception e) {
            Devices.LOGGER.error("Error when loading site register: {}", registerUrl);
        }
    }

    private static void addRegistration(JsonObject elem, String registrant) {
        @SuppressWarnings("all") //no
        var dev = elem.get("dev") != null ? elem.get("dev").getAsBoolean() : false;
        var site = elem.get("site").getAsString();
        if (dev && !Devices.isDevelopmentPreview()) {
            return;
        }
        for (JsonElement registration : elem.get("registrations").getAsJsonArray()) {
            var a = registration.getAsJsonObject().keySet();
            var d = registration.getAsJsonObject();
            for (String string : a) {
                var registrationType = d.get(string).getAsString();
                SITE_REGISTRATIONS.add(new SiteRegistration(registrant, string, registrationType, site));
            }
        }
    }

    public static void init() {
        ClientPlayerEvent.CLIENT_PLAYER_QUIT.register((player -> {
            DebugLog.log("Client disconnected from server");

            Devices.setAllowedApps(null);
            DeviceConfig.restore();
        }));
    }


    @SuppressWarnings("UnusedReturnValue")
    private static class SiteRegisterStack extends Stack<Object> {
        public Object push() {
            return super.push(new Object());
        }

        @Override
        public synchronized Object pop() {
            Object pop = super.pop();
            if (isEmpty()) {
                ((ProtectedArrayList<SiteRegistration>) SITE_REGISTRATIONS).freeze();
            }
            return pop;
        }
    }
}
