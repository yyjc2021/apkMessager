package p000X;

import android.opengl.GLES20;
import com.google.common.base.Function;

/* loaded from: classes10.dex */
public abstract class QU6 {
    public static float A00 = -1.0f;

    public static final float A00() {
        if (A00 < 0.0f) {
            String strGlGetString = GLES20.glGetString(7938);
            C24750yX.A0F(strGlGetString);
            String[] strArrA1b = C18N.A1b(AbstractC22352AkD.A0y(" ").A04(strGlGetString, 0), 0);
            if (strArrA1b.length > 2) {
                try {
                    A00 = Float.parseFloat(strArrA1b[2]);
                } catch (Exception unused) {
                }
            }
        }
        return A00;
    }

    public static final void A01(Function function, String str, int i, int i2, int i3) {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        if (A00() >= 3.0d) {
            GLES20.glGetIntegerv(36006, iArrA1Z, 0);
            GLES20.glGetIntegerv(36010, iArrA1Z, 1);
        }
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0Z(str, " saved bound buffer"));
        GLES20.glBindFramebuffer(36160, i);
        GLES20.glViewport(0, 0, i2, i3);
        boolean zGlIsEnabled = GLES20.glIsEnabled(3042);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16640);
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0Z(str, " pre shader"));
        function.apply(null);
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0Z(str, " run shader"));
        if (zGlIsEnabled) {
            GLES20.glEnable(3042);
        } else {
            GLES20.glDisable(3042);
        }
        if (A00() >= 3.0d) {
            GLES20.glBindFramebuffer(36009, iArrA1Z[0]);
            GLES20.glBindFramebuffer(36008, iArrA1Z[1]);
        } else {
            GLES20.glBindFramebuffer(36160, 0);
        }
        AbstractC50863Ofy.A1Q(AbstractC10760Rg.A0Z(str, " unbind"));
    }
}
