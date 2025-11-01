package p000X;

/* renamed from: X.ItG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39688ItG extends J1I {
    public final long A00;
    public final long A01;

    public C39688ItG(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public static C39688ItG A00(long j) {
        return new C39688ItG(j, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39688ItG) {
                C39688ItG c39688ItG = (C39688ItG) obj;
                if (this.A01 != c39688ItG.A01 || this.A00 != c39688ItG.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AnonymousClass002.A00(this.A01);
        long j = this.A00;
        return iA00 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BaselineCap(capSpacing=");
        AbstractC36439HSu.A0t(this.A01, sbA0k);
        sbA0k.append(", baselineSpacing=");
        return AnonymousClass001.A0a(C2H6.A04(this.A00), sbA0k);
    }
}
