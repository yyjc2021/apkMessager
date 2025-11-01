package p000X;

import android.os.Handler;

/* renamed from: X.1xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class HandlerC44511xU extends Handler implements InterfaceC873444p {
    @Override // p000X.InterfaceC873444p
    public boolean Bc3() {
        return false;
    }

    @Override // p000X.InterfaceC873444p
    public void Chm(Runnable runnable, String str) {
        C24750yX.A0G(runnable, 0);
        post(runnable);
    }

    @Override // p000X.InterfaceC873444p
    public void Chq(Runnable runnable, String str) {
        C24750yX.A0G(runnable, 0);
        postAtFrontOfQueue(runnable);
    }

    @Override // p000X.InterfaceC873444p
    public void Co1(Runnable runnable) {
        C24750yX.A0G(runnable, 0);
        removeCallbacks(runnable);
    }
}
