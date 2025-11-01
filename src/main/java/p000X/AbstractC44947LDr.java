package p000X;

import android.os.Handler;
import android.os.Looper;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LDr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44947LDr {
    public static final C0K4 A00 = AnonymousClass016.A01(LE9.A00);

    @NeverInline
    public static final void A00(Runnable runnable) {
        if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            ((Handler) A00.getValue()).post(runnable);
        }
    }
}
