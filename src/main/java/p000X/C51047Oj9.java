package p000X;

import android.opengl.GLES20;
import java.util.Map;

/* renamed from: X.Oj9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51047Oj9 {
    public int A00;
    public C51046Oj8 A01;
    public String A02;
    public String A03;
    public Map A04;
    public Map A05;
    public Map A06;

    public static void A00(int i, String str) {
        GLES20.glShaderSource(i, str);
        GLES20.glCompileShader(i);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(i, 35713, iArr, 0);
        if (iArr[0] == 0) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0x("Failed to compile shader:\n", GLES20.glGetShaderInfoLog(i), "\n\n", str));
        }
    }

    public C51046Oj8 A01() {
        int i = this.A00;
        if (i == 0) {
            throw AnonymousClass001.A0P("Program not initialized");
        }
        GLES20.glUseProgram(i);
        AbstractC56314S0i.A02("gl.Program::use, programHandle=%d, vertexShaderSource=%s , fragmentShaderSource=%s", Integer.valueOf(this.A00), this.A03, this.A02);
        return this.A01;
    }

    public void A02() {
        if (this.A00 != 0) {
            int[] iArr = new int[1];
            GLES20.glGetIntegerv(35725, iArr, 0);
            if (this.A00 == iArr[0]) {
                GLES20.glUseProgram(0);
            }
            GLES20.glDeleteProgram(this.A00);
            this.A00 = 0;
        }
    }
}
