package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.0lO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17970lO implements C0Js {
    public long A00;
    public final InterfaceC17960lN A01;

    @Override // p000X.C0Js
    public long now() {
        long jMax = Math.max(this.A00, this.A01.now());
        this.A00 = jMax;
        return jMax;
    }

    @Override // p000X.C0Js
    public long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(now());
    }

    public C17970lO(InterfaceC17960lN interfaceC17960lN) {
        this.A01 = interfaceC17960lN;
        this.A00 = interfaceC17960lN.now();
    }
}
