package p000X;

import android.os.Handler;
import android.os.SystemClock;

/* renamed from: X.1xV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44521xV extends C45q implements C4CM, InterfaceC873444p {
    public final Handler A00;

    public C44521xV(Handler handler, int i) {
        super(i);
        this.A00 = handler;
    }

    @Override // p000X.C4CM
    public boolean BZf() {
        return this.A00.getLooper().getThread() == Thread.currentThread();
    }

    @Override // p000X.InterfaceC873444p
    public boolean Bc3() {
        return C0w1.A00() == C0w0.FINE;
    }

    @Override // p000X.InterfaceC873444p
    public void Chm(Runnable runnable, String str) {
        this.A00.postAtTime(C0w1.A01(runnable, str, super.A00), runnable, SystemClock.uptimeMillis());
    }

    @Override // p000X.InterfaceC873444p
    public void Chq(Runnable runnable, String str) {
        this.A00.postAtTime(C0w1.A01(runnable, str, super.A00), runnable, 0L);
    }

    @Override // p000X.C4CM
    public boolean Chr(Runnable runnable, String str) {
        Chm(runnable, str);
        return true;
    }

    @Override // p000X.C4CM
    public void Co1(Runnable runnable) {
        this.A00.removeCallbacksAndMessages(runnable);
    }
}
