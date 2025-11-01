package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.JcP */
/* loaded from: classes8.dex */
public final class C41116JcP {
    public static final Activity A00(Context context, C41116JcP c41116JcP) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R, c41116JcP);
    }
}
