package p000X;

/* loaded from: classes5.dex */
public final class AD1 implements InterfaceC21876Abv {
    public final int A00;
    public final String A01;
    public final String A02;

    public AD1(int i, String str, String str2) {
        this.A00 = i;
        this.A01 = str;
        C2N6.A07(str2, "titleString");
        this.A02 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AD1) {
                AD1 ad1 = (AD1) obj;
                if (this.A00 != ad1.A00 || !C24750yX.areEqual(this.A01, ad1.A01) || !C24750yX.areEqual(this.A02, ad1.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A02, C2N6.A04(this.A01, this.A00 + 31) * 31);
    }
}
