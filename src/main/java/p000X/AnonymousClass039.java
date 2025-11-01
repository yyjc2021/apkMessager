package p000X;

import android.content.Context;
import android.content.ContextWrapper;

/* renamed from: X.039, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass039 {
    public static Context A00(Context context, Class cls) {
        Context baseContext;
        while (!cls.isInstance(context)) {
            if (!(context instanceof ContextWrapper) || context == (baseContext = ((ContextWrapper) context).getBaseContext())) {
                return null;
            }
            context = baseContext;
        }
        return context;
    }
}
