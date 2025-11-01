package p000X;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X.5lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC120415lx extends Handler implements C4CM {
    public HandlerC120415lx() {
        super(Looper.getMainLooper());
    }

    @Override // p000X.C4CM
    public boolean BZf() {
        return Thread.currentThread() == super.getLooper().getThread();
    }

    @Override // p000X.C4CM
    public boolean Chr(Runnable runnable, String str) {
        if (!BZf()) {
            return super.post(new RRL(this, runnable));
        }
        Looper.myQueue().addIdleHandler(new C54142Qq5(this, runnable));
        return true;
    }

    @Override // p000X.C4CM
    public void Co1(Runnable runnable) {
    }
}
