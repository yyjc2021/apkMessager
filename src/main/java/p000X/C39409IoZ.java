package p000X;

/* renamed from: X.IoZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39409IoZ extends AbstractC40098J0m {
    public final long A00;
    public final long A01;

    public C39409IoZ(long j, long j2) {
        this.A01 = j;
        this.A00 = j2;
    }

    public static C39409IoZ A00(Number number, Number number2) {
        return new C39409IoZ(Double.doubleToRawLongBits(number.intValue()), Double.doubleToRawLongBits(number2.intValue()));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39409IoZ) {
                C39409IoZ c39409IoZ = (C39409IoZ) obj;
                if (this.A01 != c39409IoZ.A01 || this.A00 != c39409IoZ.A00) {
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
