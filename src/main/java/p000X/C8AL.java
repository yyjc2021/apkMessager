package p000X;

/* renamed from: X.8AL */
/* loaded from: classes5.dex */
public final class C8AL extends C0JW implements InterfaceC118405he {
    public final Long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;

    public C8AL(Long l, String str, String str2, String str3, String str4, String str5) {
        this.A00 = l;
        this.A02 = str;
        this.A05 = str2;
        this.A01 = str3;
        this.A04 = str4;
        this.A03 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8AL) {
                C8AL c8al = (C8AL) obj;
                if (!C24750yX.areEqual(this.A00, c8al.A00) || !C24750yX.areEqual(this.A02, c8al.A02) || !C24750yX.areEqual(this.A05, c8al.A05) || !C24750yX.areEqual(this.A01, c8al.A01) || !C24750yX.areEqual(this.A04, c8al.A04) || !C24750yX.areEqual(this.A03, c8al.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((AnonymousClass001.A00(this.A00) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03);
    }
}
