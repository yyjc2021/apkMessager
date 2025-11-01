package p000X;

import android.content.Context;

/* renamed from: X.1Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC28831Gk {
    public static final C28841Gl A00(Context context) {
        C24750yX.A0G(context, 0);
        C28841Gl c28841Gl = C28841Gl.A01;
        if (c28841Gl != null) {
            return c28841Gl;
        }
        Context applicationContext = context.getApplicationContext();
        C24750yX.A0C(applicationContext);
        C28841Gl c28841Gl2 = new C28841Gl(applicationContext);
        C28841Gl.A01 = c28841Gl2;
        return c28841Gl2;
    }
}
