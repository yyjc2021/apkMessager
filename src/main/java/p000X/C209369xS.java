package p000X;

/* renamed from: X.9xS */
/* loaded from: classes5.dex */
public final class C209369xS {
    public final EnumC34141dR A00;
    public final UBW A01;
    public final String A02;
    public final boolean A03;

    public C209369xS(C209069wg c209069wg) {
        UBW ubw = c209069wg.A01;
        C2N6.A07(ubw, "clickListener");
        this.A01 = ubw;
        this.A00 = c209069wg.A00;
        this.A03 = c209069wg.A03;
        String str = c209069wg.A02;
        C2N6.A07(str, "title");
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209369xS) {
                C209369xS c209369xS = (C209369xS) obj;
                if (!C24750yX.areEqual(this.A01, c209369xS.A01) || this.A00 != c209369xS.A00 || this.A03 != c209369xS.A03 || !C24750yX.areEqual(this.A02, c209369xS.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A02((C2N6.A03(this.A01) * 31) + AbstractC165647oU.A08(this.A00), this.A03));
    }
}
