package p000X;

import android.app.Application;

/* renamed from: X.0xT */
/* loaded from: classes.dex */
public final class C24260xT {
    public final synchronized C24310xY A00() {
        return C24310xY.A03;
    }

    public final synchronized C24310xY A01(Application application) {
        C24310xY c24310xYA00;
        C24750yX.A0G(application, 0);
        if (A00() == null) {
            C24310xY.A03 = new C24310xY(application);
        }
        c24310xYA00 = A00();
        if (c24310xYA00 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        return c24310xYA00;
    }
}
