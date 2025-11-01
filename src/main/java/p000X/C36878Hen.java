package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.Hen, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36878Hen {
    public static final C36878Hen A01 = new C36878Hen(Long.MAX_VALUE);
    public final long A00;

    public C36878Hen(long j) {
        this.A00 = j;
    }

    public final boolean A00(long j, long j2) {
        long j3 = this.A00;
        if (j3 != Long.MAX_VALUE) {
            long millis = TimeUnit.SECONDS.toMillis(j3);
            if (j < 0 || millis <= 0 || j + millis <= j2) {
                return false;
            }
        }
        return true;
    }

    public final boolean A01(LEF lef, long j, long j2) {
        C24750yX.A0G(lef, 2);
        if (A00(j, j2)) {
            return true;
        }
        return lef == LEF.A03 && this.A00 == 0 && j2 - j < TimeUnit.SECONDS.toMillis(5L);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C36878Hen) && this.A00 == ((C36878Hen) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("CacheTtl(ttlSeconds=", ')', this.A00);
    }
}
