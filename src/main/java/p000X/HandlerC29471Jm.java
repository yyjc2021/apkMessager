package p000X;

import android.os.Handler;

/* renamed from: X.1Jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class HandlerC29471Jm extends Handler implements C4CM {
    @Override // p000X.C4CM
    public boolean BZf() {
        return Thread.currentThread() == super.getLooper().getThread();
    }

    @Override // p000X.C4CM
    public boolean Chr(Runnable runnable, String str) {
        return super.post(runnable);
    }

    @Override // p000X.C4CM
    public void Co1(Runnable runnable) {
        super.removeCallbacks(runnable);
    }
}
