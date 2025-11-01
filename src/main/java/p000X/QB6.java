package p000X;

import android.opengl.GLES20;
import android.opengl.GLException;

/* loaded from: classes10.dex */
public abstract class QB6 {
    public static void A00(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            if (iGlGetError != 1285) {
                throw new GLException(iGlGetError, AbstractC10760Rg.A0h(str, ": GLES20 error: ", iGlGetError));
            }
            throw new C79543mn(1285, str);
        }
    }
}
