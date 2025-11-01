package p000X;

/* renamed from: X.0Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10460Pt {
    public final long A00;
    public final long A01;
    public final C0G0 A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C10460Pt c10460Pt = (C10460Pt) obj;
                if (this.A01 != c10460Pt.A01 || this.A00 != c10460Pt.A00 || !this.A02.equals(c10460Pt.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public static C10460Pt A00(C10460Pt c10460Pt, C10460Pt c10460Pt2) {
        C0G0 c0g0 = c10460Pt.A02;
        C0G0 c0g02 = c10460Pt2.A02;
        if (!c0g0.equals(c0g02)) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Cannot compare datapoints from different metrics: ", c0g0.A00(), " vs. ", c0g02.A00()));
        }
        Integer num = c0g0.A00;
        Integer num2 = C0RG.A00;
        long j = c10460Pt.A00;
        long j2 = c10460Pt2.A00;
        if (num == num2) {
            if (j >= j2) {
                return c10460Pt;
            }
        } else if (j <= j2) {
            return c10460Pt;
        }
        return c10460Pt2;
    }

    public int hashCode() {
        return (int) (this.A02.hashCode() + (this.A01 * 31) + this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A02.A01(":"), " ", String.valueOf(this.A00));
    }

    public C10460Pt(C0G0 c0g0, long j, long j2) {
        this.A02 = c0g0;
        this.A01 = j;
        this.A00 = j2;
    }

    public C10460Pt(C0G0 c0g0, long j) {
        this(c0g0, -1L, j);
    }
}
