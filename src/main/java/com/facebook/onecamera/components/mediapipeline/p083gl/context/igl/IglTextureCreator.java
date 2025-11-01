package com.facebook.onecamera.components.mediapipeline.p083gl.context.igl;

import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.InterfaceC55974Rta;
import p000X.Q6D;
import p000X.QPw;

/* loaded from: classes10.dex */
public final class IglTextureCreator {
    public static final Q6D Companion = new Q6D();
    public final IglContext iglContext;

    static {
        C20050pB.loadLibrary("mediapipeline-igl-context");
    }

    public IglTextureCreator(IglContext iglContext) {
        C24750yX.A0G(iglContext, 1);
        this.iglContext = iglContext;
    }

    private final native IglFrameBuffer createFrameBufferNative(IglContext iglContext, boolean z, int i, int i2, int i3, int i4);

    public static /* synthetic */ IglTexture createOesTexture$default(IglTextureCreator iglTextureCreator, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return iglTextureCreator.createOesTexture(i, i2);
    }

    private final native IglTexture createOesTextureNative(IglContext iglContext, int i, int i2);

    public final InterfaceC55974Rta createFrameBuffer(int i, int i2, QPw qPw, boolean z) {
        int i3;
        int i4;
        if (qPw != null) {
            i3 = qPw.A00;
            i4 = qPw.A01;
            qPw.A00(i, i2);
        } else {
            i3 = -1;
            i4 = -1;
        }
        IglFrameBuffer iglFrameBufferCreateFrameBufferNative = createFrameBufferNative(this.iglContext, z, i, i2, i3, i4);
        if (iglFrameBufferCreateFrameBufferNative != null) {
            return iglFrameBufferCreateFrameBufferNative;
        }
        throw AnonymousClass001.A0T("failed to create framebuffer natively");
    }

    public final IglTexture createOesTexture(int i, int i2) {
        IglTexture iglTextureCreateOesTextureNative = createOesTextureNative(this.iglContext, i, i2);
        if (iglTextureCreateOesTextureNative != null) {
            return iglTextureCreateOesTextureNative;
        }
        throw AnonymousClass001.A0T("failed to create oes texture natively");
    }
}
