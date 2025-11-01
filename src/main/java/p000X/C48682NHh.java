package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.NHh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48682NHh {
    public static final C48682NHh A00 = new C48682NHh();

    @NeverInline
    public static final Activity A00(Context context, C48682NHh c48682NHh) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R, c48682NHh);
    }
}
