package p000X;

import android.os.Handler;

/* loaded from: classes9.dex */
public abstract class N7R {
    public static final Handler A00 = AnonymousClass001.A09();

    public static final void A00(Runnable runnable) {
        if (AbstractC165637oT.A1V()) {
            runnable.run();
        } else {
            A00.post(runnable);
        }
    }
}
