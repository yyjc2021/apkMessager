package com.facebook.wearable.common.comms.rtc.hera.video.core;

import android.opengl.GLES20;
import android.opengl.GLException;
import java.nio.FloatBuffer;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50865Og0;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class GlUtil {
    public static final GlUtil INSTANCE = new GlUtil();

    public final class GlOutOfMemoryException extends GLException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GlOutOfMemoryException(int i, String str) {
            super(i, str);
            C24750yX.A0G(str, 2);
        }
    }

    public static final void checkNoGLES2Error(String str) {
        C24750yX.A0G(str, 0);
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            if (iGlGetError != 1285) {
                throw new GLException(iGlGetError, AbstractC10760Rg.A0h(str, ": GLES20 error: ", iGlGetError));
            }
            throw new GlOutOfMemoryException(1285, str);
        }
    }

    public static final FloatBuffer createFloatBuffer(float[] fArr) {
        C24750yX.A0G(fArr, 0);
        FloatBuffer floatBufferA11 = AbstractC50865Og0.A11(fArr, fArr.length * 4);
        floatBufferA11.position(0);
        return floatBufferA11;
    }

    public static final int generateTexture(int i) {
        int iA02 = AbstractC50865Og0.A02(i);
        checkNoGLES2Error("generateTexture");
        return iA02;
    }
}
