package org.webrtc.legacy.opengl;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import org.webrtc.Logging;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class GlShader {
    public static final String TAG = "GlShader";
    public int program;

    public GlShader(String str, String str2) {
        int iCompileShader = compileShader(35633, str);
        int iCompileShader2 = compileShader(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.program = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw AbstractC50864Ofz.A11("glCreateProgram() failed. GLES20 error: ", GLES20.glGetError());
        }
        GLES20.glAttachShader(iGlCreateProgram, iCompileShader);
        GLES20.glAttachShader(this.program, iCompileShader2);
        GLES20.glLinkProgram(this.program);
        int[] iArr = {0};
        GLES20.glGetProgramiv(this.program, 35714, iArr, 0);
        if (iArr[0] != 1) {
            Logging.m494e("GlShader", AbstractC10760Rg.A0Z("Could not link program: ", GLES20.glGetProgramInfoLog(this.program)));
            throw AnonymousClass001.A0T(GLES20.glGetProgramInfoLog(this.program));
        }
        GLES20.glDeleteShader(iCompileShader);
        GLES20.glDeleteShader(iCompileShader2);
        GlUtil.checkNoGLES2Error("Creating GlShader");
    }

    public static int compileShader(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader == 0) {
            throw AbstractC50864Ofz.A11("glCreateShader() failed. GLES20 error: ", GLES20.glGetError());
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 1) {
            GlUtil.checkNoGLES2Error("compileShader");
            return iGlCreateShader;
        }
        Logging.m494e("GlShader", AbstractC10760Rg.A0F(i, "Could not compile shader ", ":", GLES20.glGetShaderInfoLog(iGlCreateShader)));
        throw AnonymousClass001.A0T(GLES20.glGetShaderInfoLog(iGlCreateShader));
    }

    public int getAttribLocation(String str) {
        int i = this.program;
        if (i == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, str);
        if (iGlGetAttribLocation >= 0) {
            return iGlGetAttribLocation;
        }
        throw AbstractC50864Ofz.A12("Could not locate '", str, "' in program");
    }

    public int getUniformLocation(String str) {
        int i = this.program;
        if (i == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        if (iGlGetUniformLocation >= 0) {
            return iGlGetUniformLocation;
        }
        throw AbstractC50864Ofz.A12("Could not locate uniform '", str, "' in program");
    }

    public void release() {
        Logging.m493d("GlShader", "Deleting shader.");
        int i = this.program;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.program = -1;
        }
    }

    public void setVertexAttribArray(String str, int i, FloatBuffer floatBuffer) {
        if (this.program == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        int attribLocation = getAttribLocation(str);
        GLES20.glEnableVertexAttribArray(attribLocation);
        GLES20.glVertexAttribPointer(attribLocation, i, 5126, false, 0, (Buffer) floatBuffer);
        GlUtil.checkNoGLES2Error("setVertexAttribArray");
    }

    public void useProgram() {
        int i = this.program;
        if (i == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        GLES20.glUseProgram(i);
        GlUtil.checkNoGLES2Error("glUseProgram");
    }
}
