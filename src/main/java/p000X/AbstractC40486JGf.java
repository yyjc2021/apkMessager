package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.JGf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40486JGf {
    public static final Activity A00(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return A00(AbstractC36435HSq.A0R(context));
        }
        return null;
    }
}
