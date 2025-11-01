package p000X;

import java.util.concurrent.Executor;

/* renamed from: X.50y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1070350y implements C4Z4 {
    public OVT A00;
    public final Object A01 = new Object();
    public final Executor A02;

    public C1070350y(OVT ovt, Executor executor) {
        this.A02 = executor;
        this.A00 = ovt;
    }

    @Override // p000X.C4Z4
    public final void DO4(AnonymousClass416 anonymousClass416) {
        synchronized (this.A01) {
        }
        this.A02.execute(new LGB(this, anonymousClass416));
    }
}
