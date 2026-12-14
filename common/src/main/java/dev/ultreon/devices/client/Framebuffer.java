package dev.ultreon.devices.client;

import dev.ultreon.devices.OmnixerioDevicesMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

import java.io.Closeable;
import java.io.IOException;

public class Framebuffer implements Closeable {
    private final AbstractTexture texture;
    private final int framebufferId;
    private final int renderBufferId;
    private final int colorTextureId;
    private final ResourceLocation id;
    private int priorFramebufferId;
    private boolean drawing;
    private boolean closed;

    public Framebuffer(String name, int width, int height) {
        framebufferId = GL30.glGenFramebuffers();
        renderBufferId = GL30.glGenRenderbuffers();
        colorTextureId = GL11.glGenTextures();

        GL11.glBindTexture(GL11.GL_TEXTURE_2D, colorTextureId);

        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGB8, width, height, 0, GL11.GL_RGB, GL11.GL_UNSIGNED_BYTE, (java.nio.ByteBuffer) null);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_NEAREST);
        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_NEAREST);

        GL30.glBindRenderbuffer(GL30.GL_RENDERBUFFER, renderBufferId);
        GL30.glRenderbufferStorage(GL30.GL_RENDERBUFFER, GL30.GL_DEPTH_COMPONENT24, width, height);

        int priorFramebufferId = GL30.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, framebufferId);
        try {
            GL30.glFramebufferTexture2D(GL30.GL_FRAMEBUFFER, GL30.GL_COLOR_ATTACHMENT0, GL11.GL_TEXTURE_2D, colorTextureId, 0);
            GL30.glFramebufferRenderbuffer(GL30.GL_FRAMEBUFFER, GL30.GL_DEPTH_ATTACHMENT, GL30.GL_RENDERBUFFER, renderBufferId);

            int status = GL30.glCheckFramebufferStatus(GL30.GL_FRAMEBUFFER);
            if (status != GL30.GL_FRAMEBUFFER_COMPLETE) {
                GL30.glDeleteRenderbuffers(renderBufferId);
                GL11.glDeleteTextures(colorTextureId);
                GL30.glDeleteFramebuffers(framebufferId);
                throw new IllegalStateException("Framebuffer is not complete: " + status);
            }
        } finally {
            GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, priorFramebufferId);
        }

        this.texture = new FramebufferTexture(colorTextureId);

        id = OmnixerioDevicesMod.id(name);
        Minecraft.getInstance().getTextureManager().register(id, texture);
    }

    public ResourceLocation getId() {
        return id;
    }

    public int getFramebufferId() {
        return framebufferId;
    }


    public int getRenderBufferId() {
        return renderBufferId;
    }

    public int getColorTextureId() {
        return colorTextureId;
    }

    public AbstractTexture getTexture() {
        return texture;
    }

    @Override
    public void close() {
        if (drawing) throw new IllegalStateException("Framebuffer is currently being drawn to!");
        if (closed) return;

        closed = true;

        Minecraft.getInstance().getTextureManager().release(id);
        texture.releaseId();
        texture.close();

        GL30.glDeleteRenderbuffers(renderBufferId);
        GL11.glDeleteTextures(colorTextureId);
        GL30.glDeleteFramebuffers(framebufferId);
    }

    public void begin() {
        if (closed) throw new IllegalStateException("Framebuffer is closed!");
        if (drawing) throw new IllegalStateException("Framebuffer is already being drawn to!");

        drawing = true;
        this.priorFramebufferId = GL30.glGetInteger(GL30.GL_FRAMEBUFFER_BINDING);
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, framebufferId);
    }

    public void end() {
        if (closed) throw new IllegalStateException("Framebuffer is closed!");
        if (!drawing) throw new IllegalStateException("Framebuffer is not currently being drawn to!");

        drawing = false;
        GL30.glBindFramebuffer(GL30.GL_FRAMEBUFFER, priorFramebufferId);
    }

    public static class FramebufferTexture extends AbstractTexture {
        public FramebufferTexture(int id) {
            this.id = id;
        }

        @Override
        public void load(ResourceManager resourceManager) throws IOException {

        }
    }
}
