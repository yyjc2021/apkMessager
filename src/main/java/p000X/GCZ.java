package p000X;

/* loaded from: classes7.dex */
public final class GCZ {
    public final C29T A00;
    public final Integer A01;
    public final String A02;

    public GCZ(C29T c29t, Integer num, String str) {
        this.A01 = num;
        C2N6.A07(str, "text");
        this.A02 = str;
        this.A00 = c29t;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GCZ) {
                GCZ gcz = (GCZ) obj;
                if (!C24750yX.areEqual(this.A01, gcz.A01) || !C24750yX.areEqual(this.A02, gcz.A02) || this.A00 != gcz.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A02, C2N6.A03(this.A01));
        return (iA04 * 31) + AbstractC165647oU.A08(this.A00);
    }
}
