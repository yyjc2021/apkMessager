package p000X;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* loaded from: classes10.dex */
public final class Qlt {
    public static final float[] A01;
    public static final FloatBuffer A02;
    public static final FloatBuffer A03;
    public static final float[] A04;
    public static final float[] A05;
    public QKV A00 = new QKV();

    static {
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        A04 = fArr;
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        A05 = fArr2;
        float[] fArrA1Y = AbstractC50863Ofy.A1Y();
        A01 = fArrA1Y;
        Matrix.setIdentityM(fArrA1Y, 0);
        FloatBuffer floatBufferA11 = AbstractC50865Og0.A11(fArr, 32);
        floatBufferA11.position(0);
        A02 = floatBufferA11;
        FloatBuffer floatBufferA112 = AbstractC50865Og0.A11(fArr2, 32);
        floatBufferA112.position(0);
        A03 = floatBufferA112;
    }

    public static int A00(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        A02(AbstractC10760Rg.A0V("glCreateShader type=", i));
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        Log.e("CopyRenderer", AbstractC10760Rg.A0i("Could not compile shader ", ":", i));
        AbstractC50863Ofy.A1R(" ", GLES20.glGetShaderInfoLog(iGlCreateShader), "CopyRenderer");
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    public static void A01(int i, String str) {
        if (i < 0) {
            throw AbstractC50864Ofz.A12("Unable to locate '", str, "' in program");
        }
    }

    public static void A02(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        String strA0k = AbstractC10760Rg.A0k(str, ": glError 0x", Integer.toHexString(iGlGetError));
        Log.e("CopyRenderer", strA0k);
        throw AnonymousClass001.A0T(strA0k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        r9 = r9 / r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ba, code lost:
    
        if (r1 > r9) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bc, code lost:
    
        r4 = r1 / r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r1 > r9) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(float[] fArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        float f;
        if (this.A00 == null) {
            return;
        }
        GLES20.glViewport(0, 0, i4, i5);
        float f2 = i2 / i3;
        float f3 = i4;
        float f4 = i5;
        float f5 = f3 / f4;
        float f6 = 1.0f;
        if (i6 != 0) {
            if (i6 == 1) {
            }
            f = 1.0f;
        }
        if (z) {
            f6 = -f6;
        }
        float[] fArr2 = A04;
        float f7 = -f6;
        fArr2[0] = f7;
        float f8 = -f;
        fArr2[1] = f8;
        fArr2[2] = f6;
        fArr2[3] = f8;
        AbstractC50866Og1.A1W(fArr2, f7, f, f6);
        fArr2[7] = f;
        FloatBuffer floatBuffer = A02;
        floatBuffer.put(fArr2);
        floatBuffer.position(0);
        QKV qkv = this.A00;
        float[] fArr3 = A01;
        FloatBuffer floatBuffer2 = A03;
        A02("draw start");
        GLES20.glUseProgram(qkv.A00);
        A02("glUseProgram");
        char cA00 = AbstractC50864Ofz.A00(i);
        GLES20.glUniformMatrix4fv(qkv.A04, 1, false, fArr3, 0);
        A02("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(qkv.A05, 1, false, fArr, 0);
        A02("glUniformMatrix4fv");
        GLES20.glUniform2f(qkv.A06, f3, f4);
        A02("glUniform2f");
        GLES20.glUniform1f(qkv.A03, 0.0f);
        A02("glUniform1f");
        int i7 = qkv.A01;
        GLES20.glEnableVertexAttribArray(i7);
        A02("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(i7, 2, 5126, false, 8, (Buffer) floatBuffer);
        A02("glVertexAttribPointer");
        int i8 = qkv.A02;
        GLES20.glEnableVertexAttribArray(i8);
        A02("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(i8, 2, 5126, false, 8, (Buffer) floatBuffer2);
        A02("glVertexAttribPointer");
        try {
            GLES20.glDrawArrays(5, 0, 4);
            A02("glDrawArrays");
        } catch (RuntimeException unused) {
        }
        GLES20.glDisableVertexAttribArray(i7);
        GLES20.glDisableVertexAttribArray(i8);
        GLES20.glBindTexture(cA00, 0);
        GLES20.glUseProgram(0);
    }
}
