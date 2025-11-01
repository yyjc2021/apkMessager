package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.3Kc */
/* loaded from: classes2.dex */
public abstract class AbstractC70243Kc {
    public static final Handler A00 = AnonymousClass001.A09();

    public static final void A00(Runnable runnable) {
        if (C24750yX.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            A00.post(runnable);
        }
    }
}
