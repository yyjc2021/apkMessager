package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.1u3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC42641u3 {
    public static final C4LS A00;

    static {
        Object c0ak;
        Object objInvoke;
        try {
            objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, Looper.getMainLooper());
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        if (objInvoke == null) {
            C24750yX.A0K(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            throw C0RU.createAndThrow();
        }
        c0ak = new C42651u4((Handler) objInvoke, null, false);
        A00 = (C4LS) (c0ak instanceof C0AK ? null : c0ak);
    }
}
