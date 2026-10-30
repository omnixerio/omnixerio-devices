package dev.ultreon.mods.devices;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.architectury.platform.Platform;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class DeviceConfig {
    public static final Gson JSON5 = new GsonBuilder().setPrettyPrinting().create();
    public static final Path PATH = Platform.getConfigFolder().resolve("omnixerio_devices.json5");

    // Laptop
    public int pingRate = 20;

    // Router
    public int signalRange = 20;
    public int beaconInterval = 20;
    public int maxDevices = 16;

    // Printing
    public boolean overridePrintSpeed = false;
    public int customPrintSpeed = 20;
    public int maxPaperCount = 64;

    // Pixel Painter
    public boolean pixelPainterEnable = true;
    public boolean renderPrinted3D = false;

    // Debug
    public boolean debugButton = Platform.isDevelopmentEnvironment();


    public void readSyncTag(CompoundTag tag) {
        if (tag.contains("pingRate", Tag.TAG_INT)) pingRate = tag.getInt("pingRate");
        if (tag.contains("signalRange", Tag.TAG_INT)) signalRange = tag.getInt("signalRange");
    }

    public CompoundTag writeSyncTag() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("pingRate", pingRate);
        tag.putInt("signalRange", signalRange);
        return tag;
    }

    public void init() {
        load();
        save();
    }

    public void restore() {
        // NO-OP
    }

    public void save() {
        JsonObject root = new JsonObject();
        JsonObject laptop = addObject(root, "laptop", "Configuration for laptops");
        addInt(laptop, "pingRate", "The amount of ticks the laptop waits until sending another ping to it's connected router.", pingRate, 1, 200);

        JsonObject router = addObject(root, "router", "Configuration for routers");
        addInt(router, "signalRange", "The range that routers can produce a signal to devices. This is the radius in blocks. Be careful when increasing this value, the performance is O(n^3) and larger numbers will have a bigger impact on the server", signalRange, 10, 100);
        addInt(router, "beaconInterval", "The amount of ticks the router waits before sending out a beacon signal. Higher number will increase performance but devices won't know as quick if they lost connection.", beaconInterval, 1, 200);
        addInt(router, "maxDevices", "The maximum amount of devices that can be connected to the router.", maxDevices, 1, 64);

        JsonObject printer = addObject(root, "printer", "Configuration for printers");
        addBoolean(printer, "overridePrintSpeed", "If enable, overrides all printing times with customPrintSpeed property", overridePrintSpeed);
        addInt(printer, "customPrintSpeed", "The amount of seconds it takes to print a page. This is overridden if overridePrintSpeed is enabled.", customPrintSpeed, 1, 600);
        addInt(printer, "maxPaperCount", "The maximum amount of paper that can be used in the printer.", maxPaperCount, 1, 99);

        JsonObject pixelPainter = addObject(root, "pixelPainter", "Configuration for printers");
        addBoolean(pixelPainter, "enabled", "Enable or disable the Pixel Painter app.", pixelPainterEnable);
        addBoolean(pixelPainter, "renderPrinted3D", "Should the pixels on printed pictures be render in 3D? Warning, this will decrease the performance of the game. You shouldn't enable it if you have a slow computer.", renderPrinted3D);

        JsonObject debug = addObject(root, "debug", "Debugging options");
        addBoolean(debug, "debugButton", "Display a button to access a worldless laptop", debugButton);

        // --- Save File ---

        try (BufferedWriter writer = Files.newBufferedWriter(PATH, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            JSON5.toJson(root, writer);
        } catch (IOException e) {
            OmnixerioDevicesMod.LOGGER.error("Failed to save config:", e);
        }
    }

    public void load() {
        if (Files.notExists(PATH)) return;

        try (BufferedReader reader = Files.newBufferedReader(PATH)) {
            JsonObject object = JSON5.fromJson(reader, JsonElement.class).getAsJsonObject();
            JsonObject laptop = getObject(object, "laptop");
            pingRate = getInt(laptop, "pingRate", pingRate, 1, 200);

            JsonObject router = getObject(object, "router");
            signalRange = getInt(router, "signalRange", signalRange, 10, 100);
            beaconInterval = getInt(router, "beaconInterval", beaconInterval, 0, 200);
            maxDevices = getInt(router, "maxDevices", maxDevices, 1, 64);

            JsonObject printer = getObject(object, "printer");
            overridePrintSpeed = getBoolean(printer, "overridePrintSpeed", overridePrintSpeed);
            customPrintSpeed = getInt(printer, "customPrintSpeed", customPrintSpeed, 1, 600);
            maxPaperCount = getInt(printer, "maxPaperCount", maxPaperCount, 1, 99);

            JsonObject pixelPainter = getObject(object, "pixelPainter");
            pixelPainterEnable = getBoolean(pixelPainter, "enabled", pixelPainterEnable);
            renderPrinted3D = getBoolean(pixelPainter, "renderPrinted3D", renderPrinted3D);

            JsonObject debug = getObject(object, "debug");
            debugButton = getBoolean(pixelPainter, "debugButton", debugButton);
        } catch (IOException e) {

        }
    }

    private JsonObject getObject(JsonObject category, String name) {
        if (!category.has(name)) return new JsonObject();
        JsonElement value = category.get(name);
        if (!value.isJsonObject()) return new JsonObject();
        return value.getAsJsonObject();
    }

    private boolean getBoolean(JsonObject category, String name, boolean fallback) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isBoolean()) return fallback;
        return primitive.getAsBoolean();
    }

    private float getFloat(JsonObject category, String name, float fallback, float minValue, float maxValue) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isBoolean()) return fallback;
        return Math.clamp(primitive.getAsFloat(), minValue, maxValue);
    }

    private double getDouble(JsonObject category, String name, double fallback, double minValue, double maxValue) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isNumber()) return fallback;
        return Math.clamp(primitive.getAsDouble(), minValue, maxValue);
    }

    private byte getByte(JsonObject category, String name, byte fallback, byte minValue, byte maxValue) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isNumber()) return fallback;
        return (byte) Math.clamp(primitive.getAsByte(), minValue, maxValue);
    }

    private short getShort(JsonObject category, String name, short fallback, short minValue, short maxValue) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isNumber()) return fallback;
        return (short) Math.clamp(primitive.getAsShort(), minValue, maxValue);
    }

    private int getInt(JsonObject category, String name, int fallback, int minValue, int maxValue) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isNumber()) return fallback;
        return Math.clamp(primitive.getAsInt(), minValue, maxValue);
    }

    private long getLong(JsonObject category, String name, long fallback, long minValue, long maxValue) {
        if (!category.has(name)) return fallback;
        JsonElement value = category.get(name);
        if (!value.isJsonPrimitive()) return fallback;
        JsonPrimitive primitive = value.getAsJsonPrimitive();
        if (!primitive.isNumber()) return fallback;
        return Math.clamp(primitive.getAsLong(), minValue, maxValue);
    }

    private JsonObject addObject(JsonObject category, String name, String comment) {
        JsonObject json = new JsonObject();
        category.add(name, json);
        return json;
    }

    private void addBoolean(JsonObject category, String name, String comment, boolean value) {
        JsonPrimitive json = new JsonPrimitive(value);
        category.add(name, json);
    }

    private void addFloat(JsonObject category, String name, String comment, float value, float minValue, float maxValue) {
        JsonPrimitive json = new JsonPrimitive(Math.clamp(value, minValue, maxValue));
        category.add(name, json);
    }

    private void addDouble(JsonObject category, String name, String comment, double value, double minValue, double maxValue) {
        JsonPrimitive json = new JsonPrimitive(Math.clamp(value, minValue, maxValue));
        category.add(name, json);
    }

    private void addByte(JsonObject category, String name, String comment, byte value, byte minValue, byte maxValue) {
        JsonPrimitive json = new JsonPrimitive(Math.clamp(value, minValue, maxValue));
        category.add(name, json);
    }

    private void addShort(JsonObject category, String name, String comment, short value, short minValue, short maxValue) {
        JsonPrimitive json = new JsonPrimitive(Math.clamp(value, minValue, maxValue));
        category.add(name, json);
    }

    private void addInt(JsonObject category, String name, String comment, int value, int minValue, int maxValue) {
        JsonPrimitive json = new JsonPrimitive(Math.clamp(value, minValue, maxValue));
        category.add(name, json);
    }

    private void addString(JsonObject category, String name, String comment, String value) {
        JsonPrimitive json = new JsonPrimitive(value);
        category.add(name, json);
    }

    private void addResourceLocation(JsonObject category, String name, String comment, ResourceLocation value) {
        JsonPrimitive json = new JsonPrimitive(value.toString());
        category.add(name, json);
    }

//    @SubscribeEvent
//    public void.json onConfigChanged(ModConfigEvent.Reloading event) {
//        // TODO // Implement config reloading if needed.
//    }
}
