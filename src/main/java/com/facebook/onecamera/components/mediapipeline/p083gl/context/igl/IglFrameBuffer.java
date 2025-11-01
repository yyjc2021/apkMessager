package com.facebook.onecamera.components.mediapipeline.p083gl.context.igl;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C51739Ozh;
import p000X.InterfaceC55974Rta;
import p000X.Q6B;
import p000X.QPw;

/* loaded from: classes10.dex */
public final class IglFrameBuffer implements InterfaceC55974Rta {
    public static final Q6B Companion = new Q6B();
    public static final String TEXTURE_DESCRIPTION = "IglFrameBufferTexture";
    public final boolean is10Bit;
    public final HybridData mHybridData;
    public final int frameBufferId = getFrameBufferIdNative();
    public final int width = getWidthNative();
    public final int height = getHeightNative();
    public final QPw texture = new C51739Ozh(getIglTexture());

    static {
        C20050pB.loadLibrary("mediapipeline-igl-context");
    }

    public IglFrameBuffer(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    private final native void bindNative();

    private final native int getFrameBufferIdNative();

    private final native int getHeightNative();

    private final native IglTexture getIglTexture();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native int getWidthNative();

    private final native void releaseNative();

    private final native void unbindNative();

    @Override // p000X.InterfaceC55974Rta
    public void bind() {
        bindNative();
    }

    @Override // p000X.InterfaceC55974Rta
    public int getFrameBufferId() {
        return this.frameBufferId;
    }

    @Override // p000X.InterfaceC55974Rta
    public int getHeight() {
        return this.height;
    }

    @Override // p000X.InterfaceC55974Rta
    public QPw getTexture() {
        return this.texture;
    }

    @Override // p000X.InterfaceC55974Rta
    public int getWidth() {
        return this.width;
    }

    @Override // p000X.InterfaceC55974Rta
    public boolean is10Bit() {
        return this.is10Bit;
    }

    public void lock() {
    }

    @Override // p000X.InterfaceC55974Rta
    public void release() {
        this.texture.A01();
        releaseNative();
    }

    @Override // p000X.InterfaceC55974Rta
    public void unbind() {
        unbindNative();
    }

    public void unlock() {
    }
}
