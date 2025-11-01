package org.webrtc.legacy.opengl;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.FloatBuffer;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class GlUtil {
    public static final float[] IDENTITY_MATRIX;
    public static final int SIZEOF_FLOAT = 4;
    public static final String TAG = "GlUtil";

    static {
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        IDENTITY_MATRIX = fArrA1Y;
        Matrix.setIdentityM(fArrA1Y, 0);
    }

    public static void checkLocation(int i, String str) {
        if (i < 0) {
            throw AbstractC50864Ofz.A12("Unable to locate '", str, "' in program");
        }
    }

    public static void checkNoGLES2Error(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        String strA0k = AbstractC10760Rg.A0k(str, ": glError 0x", Integer.toHexString(iGlGetError));
        Logging.m494e(TAG, strA0k);
        throw AnonymousClass001.A0T(strA0k);
    }

    public static FloatBuffer createFloatBuffer(float[] fArr) {
        FloatBuffer floatBufferA11 = AbstractC50865Og0.A11(fArr, fArr.length * 4);
        floatBufferA11.position(0);
        return floatBufferA11;
    }

    public static int createProgram(String str, String str2) {
        int iLoadShader;
        int iLoadShader2 = loadShader(35633, str);
        if (iLoadShader2 != 0 && (iLoadShader = loadShader(35632, str2)) != 0) {
            int iGlCreateProgram = GLES20.glCreateProgram();
            checkNoGLES2Error("glCreateProgram");
            if (iGlCreateProgram == 0) {
                Logging.m494e(TAG, "Could not create program");
            }
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader2);
            checkNoGLES2Error("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iLoadShader);
            checkNoGLES2Error("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] == 1) {
                return iGlCreateProgram;
            }
            Logging.m494e(TAG, "Could not link program: ");
            Logging.m494e(TAG, GLES20.glGetProgramInfoLog(iGlCreateProgram));
            GLES20.glDeleteProgram(iGlCreateProgram);
        }
        return 0;
    }

    public static int generateTexture(int i) {
        int iA02 = AbstractC50865Og0.A02(i);
        checkNoGLES2Error("generateTexture");
        return iA02;
    }

    public static int loadShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        checkNoGLES2Error(AbstractC10760Rg.A0V("glCreateShader type=", i));
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Logging.m494e(TAG, AbstractC10760Rg.A0F(i, "Could not compile shader ", ": ", GLES20.glGetShaderInfoLog(iGlCreateShader)));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
