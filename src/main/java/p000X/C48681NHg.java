package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.NHg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48681NHg {
    public static final C48681NHg A00 = new C48681NHg();

    @NeverInline
    public static final Activity A00(Context context, C48681NHg c48681NHg) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R, c48681NHg);
    }
}
