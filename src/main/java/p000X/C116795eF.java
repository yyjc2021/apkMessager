package p000X;

/* renamed from: X.5eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C116795eF {
    public static final C116795eF A02;
    public static final C116795eF A03;
    public static final C116795eF A04;
    public static final C116795eF A05;
    public static final C116795eF A06;
    public final long A00;
    public final long A01;

    static {
        C116795eF c116795eF = new C116795eF(0L, 0L);
        A04 = c116795eF;
        A02 = new C116795eF(Long.MAX_VALUE, Long.MAX_VALUE);
        A06 = new C116795eF(Long.MAX_VALUE, 0L);
        A05 = new C116795eF(0L, Long.MAX_VALUE);
        A03 = c116795eF;
    }

    public C116795eF(long j, long j2) {
        if (j < 0 || j2 < 0) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A01 = j;
        this.A00 = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A00(long j, long j2, long j3) {
        boolean z;
        long j4 = this.A01;
        if (j4 == 0 && this.A00 == 0) {
            return j;
        }
        long j5 = j - j4;
        if (((j ^ j5) & (j4 ^ j)) < 0) {
            j5 = Long.MIN_VALUE;
        }
        long j6 = this.A00;
        long j7 = j + j6;
        if (((j ^ j7) & (j6 ^ j7)) < 0) {
            j7 = Long.MAX_VALUE;
        }
        if (j5 <= j2) {
            z = j2 <= j7;
        }
        boolean z2 = j5 <= j3 && j3 <= j7;
        if (z) {
            if (!z2 || Math.abs(j2 - j) <= Math.abs(j3 - j)) {
                return j2;
            }
        } else if (!z2) {
            return j5;
        }
        return j3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C116795eF c116795eF = (C116795eF) obj;
                if (this.A01 != c116795eF.A01 || this.A00 != c116795eF.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
