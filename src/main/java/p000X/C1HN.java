package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1HN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1HN implements AnonymousClass471, C4Db {
    public final AtomicInteger A07 = new AtomicInteger();
    public final AtomicInteger A01 = new AtomicInteger();
    public final AtomicInteger A06 = new AtomicInteger();
    public final AtomicInteger A02 = new AtomicInteger();
    public final AtomicInteger A04 = new AtomicInteger();
    public final AtomicInteger A03 = new AtomicInteger();
    public final AtomicInteger A08 = new AtomicInteger();
    public final AtomicInteger A05 = new AtomicInteger();
    public final AtomicInteger A00 = new AtomicInteger();

    public void A00(int i) {
        if (i != 0) {
            this.A01.getAndAdd(i);
        }
    }

    @Override // p000X.AnonymousClass471
    public void C3g() {
        this.A05.getAndIncrement();
    }

    @Override // p000X.AnonymousClass471
    public void C3j(int i) {
    }
}
