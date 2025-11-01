package p000X;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* renamed from: X.0Dj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08040Dj extends C0NQ {
    @Override // p000X.AbstractC08010Dg
    public long A07() {
        return ThreadLocalRandom.current().nextLong(1000L);
    }

    @Override // p000X.AbstractC08010Dg
    public int A06(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // p000X.AbstractC08010Dg
    public long A09(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }

    @Override // p000X.C0NQ
    public Random A0C() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        C24750yX.A0C(threadLocalRandomCurrent);
        return threadLocalRandomCurrent;
    }
}
