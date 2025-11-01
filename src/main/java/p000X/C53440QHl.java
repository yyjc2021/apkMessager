package p000X;

import java.util.concurrent.atomic.AtomicLongArray;

/* renamed from: X.QHl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53440QHl {
    public long A00 = AbstractC53345QDb.A00.get();
    public long[] A01;

    public C53440QHl() {
        AtomicLongArray atomicLongArray = AbstractC53345QDb.A01;
        this.A01 = new long[atomicLongArray.length()];
        for (int i = 0; i < atomicLongArray.length(); i++) {
            this.A01[i] = atomicLongArray.get(i);
        }
    }
}
