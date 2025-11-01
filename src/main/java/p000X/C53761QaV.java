package p000X;

import android.opengl.GLES20;
import org.webrtc.Logging;

/* renamed from: X.QaV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53761QaV {
    public int A00;

    public C53761QaV(String str, String str2) {
        int iA00 = A00(35633, str);
        int iA002 = A00(35632, str2);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.A00 = iGlCreateProgram;
        if (iGlCreateProgram == 0) {
            throw AbstractC50864Ofz.A11("glCreateProgram() failed. GLES20 error: ", GLES20.glGetError());
        }
        GLES20.glAttachShader(iGlCreateProgram, iA00);
        GLES20.glAttachShader(this.A00, iA002);
        GLES20.glLinkProgram(this.A00);
        int[] iArr = {0};
        GLES20.glGetProgramiv(this.A00, 35714, iArr, 0);
        if (iArr[0] != 1) {
            Logging.m494e("GlShader", AbstractC10760Rg.A0Z("Could not link program: ", GLES20.glGetProgramInfoLog(this.A00)));
            throw AnonymousClass001.A0T(GLES20.glGetProgramInfoLog(this.A00));
        }
        GLES20.glDeleteShader(iA00);
        GLES20.glDeleteShader(iA002);
        QB6.A00("Creating GlShader");
    }

    public static int A00(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        if (iGlCreateShader == 0) {
            throw AbstractC50864Ofz.A11("glCreateShader() failed. GLES20 error: ", GLES20.glGetError());
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 1) {
            QB6.A00("compileShader");
            return iGlCreateShader;
        }
        Logging.m494e("GlShader", AbstractC10760Rg.A0x("Compile error ", GLES20.glGetShaderInfoLog(iGlCreateShader), " in shader:\n", str));
        throw AnonymousClass001.A0T(GLES20.glGetShaderInfoLog(iGlCreateShader));
    }

    public int A01(String str) {
        int i = this.A00;
        if (i == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(i, str);
        if (iGlGetAttribLocation >= 0) {
            return iGlGetAttribLocation;
        }
        throw AbstractC50864Ofz.A12("Could not locate '", str, "' in program");
    }

    public int A02(String str) {
        int i = this.A00;
        if (i == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(i, str);
        if (iGlGetUniformLocation >= 0) {
            return iGlGetUniformLocation;
        }
        throw AbstractC50864Ofz.A12("Could not locate uniform '", str, "' in program");
    }

    public void A03() {
        Logging.m493d("GlShader", "Deleting shader.");
        int i = this.A00;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.A00 = -1;
        }
    }

    public void A04() {
        if (this.A00 == -1) {
            throw AnonymousClass001.A0T("The program has been released");
        }
        synchronized (InterfaceC56097Rvm.A00) {
            GLES20.glUseProgram(this.A00);
        }
        QB6.A00("glUseProgram");
    }
}
