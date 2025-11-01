package p000X;

import android.opengl.GLES20;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Map;

/* renamed from: X.Oj8 */
/* loaded from: classes10.dex */
public final class C51046Oj8 {
    public final /* synthetic */ C51047Oj9 A00;

    public C51046Oj8(C51047Oj9 c51047Oj9) {
        this.A00 = c51047Oj9;
    }

    public static int A00(C51046Oj8 c51046Oj8, String str) {
        C51047Oj9 c51047Oj9 = c51046Oj8.A00;
        Map map = c51047Oj9.A05;
        if (map.containsKey(str)) {
            return ((Number) map.get(str)).intValue();
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(c51047Oj9.A00, str);
        if (iGlGetUniformLocation == -1) {
            throw AnonymousClass001.A0P(String.format(null, "Uniform location not found: %s", str));
        }
        C18N.A1N(str, map, iGlGetUniformLocation);
        return iGlGetUniformLocation;
    }

    public void A01(C8DC c8dc) {
        int iGlGetAttribLocation;
        C51047Oj9 c51047Oj9 = this.A00;
        Map map = c8dc.A04;
        List list = c8dc.A03;
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            Map map2 = c51047Oj9.A06;
            if (map2.containsKey(str)) {
                iGlGetAttribLocation = ((Number) map2.get(str)).intValue();
            } else {
                iGlGetAttribLocation = GLES20.glGetAttribLocation(c51047Oj9.A00, str);
                if (iGlGetAttribLocation == -1) {
                    throw AnonymousClass001.A0P(String.format(null, "Vertex attribute location not found: %s", str));
                }
                C18N.A1N(str, map2, iGlGetAttribLocation);
            }
            if (iGlGetAttribLocation != -1) {
                C8DA c8da = (C8DA) map.get(str);
                FloatBuffer floatBuffer = c8da.A01;
                int iPosition = floatBuffer.position();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glVertexAttribPointer(iGlGetAttribLocation, c8da.A00, 5126, false, 0, floatBuffer.position(iPosition));
                GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
                floatBuffer.position(iPosition);
            }
        }
        AbstractC52530Pox abstractC52530Pox = c8dc.A02;
        if (abstractC52530Pox == null) {
            GLES20.glDrawArrays(c8dc.A01, 0, c8dc.A00);
            return;
        }
        int i2 = abstractC52530Pox.A00;
        if (abstractC52530Pox instanceof C51738Ozg) {
            i2 = ((C51738Ozg) abstractC52530Pox).A00;
        }
        GLES20.glDrawElements(c8dc.A01, i2, abstractC52530Pox.A01, abstractC52530Pox.A02);
    }

    public void A02(String str, float f) {
        GLES20.glUniform1f(A00(this, str), f);
    }

    public void A03(String str, QPw qPw) {
        int size;
        Map map = this.A00.A04;
        if (map.containsKey(str)) {
            size = ((Number) map.get(str)).intValue();
        } else {
            size = map.size();
            map.put(str, Integer.valueOf(size));
        }
        int i = qPw.A01;
        int i2 = qPw.A00;
        AbstractC56314S0i.A02(AbstractC10760Rg.A0s("gl.Program::setTexture::before: textureUnit: ", " textureTarget: ", " textureHandle: ", size, i, i2), new Object[0]);
        int iA00 = A00(this, str);
        GLES20.glActiveTexture(33984 + size);
        GLES20.glBindTexture(i, i2);
        GLES20.glUniform1i(iA00, size);
        AbstractC56314S0i.A02(AbstractC10760Rg.A0s("gl.Program::setTexture::after: textureUnit: ", " textureTarget: ", " textureHandle: ", size, i, i2), new Object[0]);
    }

    public void A04(String str, float[] fArr) {
        GLES20.glUniformMatrix4fv(A00(this, str), 1, false, fArr, 0);
    }
}
