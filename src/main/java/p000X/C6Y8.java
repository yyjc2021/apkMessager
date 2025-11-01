package p000X;

/* renamed from: X.6Y8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Y8 implements InterfaceC165447ny, InterfaceC161587hM {
    public final E8G A00;
    public final LC1 A01;
    public final C27294Cs9 A02;
    public final C27294Cs9 A03;
    public final Boolean A04;
    public final Boolean A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public C6Y8(E8G e8g, LC1 lc1, C27294Cs9 c27294Cs9, C27294Cs9 c27294Cs92, Boolean bool, Boolean bool2, String str, String str2, String str3) {
        this.A04 = bool;
        this.A02 = c27294Cs9;
        this.A03 = c27294Cs92;
        this.A06 = str;
        this.A00 = e8g;
        this.A07 = str2;
        this.A05 = bool2;
        this.A08 = str3;
        C2N6.A07(lc1, "updateHandler");
        this.A01 = lc1;
    }

    @Override // p000X.InterfaceC165447ny
    public Class Avz() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6Y8) {
                C6Y8 c6y8 = (C6Y8) obj;
                if (!C24750yX.areEqual(this.A04, c6y8.A04) || !C24750yX.areEqual(this.A02, c6y8.A02) || !C24750yX.areEqual(this.A03, c6y8.A03) || !C24750yX.areEqual(this.A06, c6y8.A06) || !C24750yX.areEqual(this.A00, c6y8.A00) || !C24750yX.areEqual(this.A07, c6y8.A07) || !C24750yX.areEqual(this.A05, c6y8.A05) || !C24750yX.areEqual(this.A08, c6y8.A08) || !C24750yX.areEqual(this.A01, c6y8.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A04(this.A08, C2N6.A04(this.A05, C2N6.A04(this.A07, C2N6.A04(this.A00, C2N6.A04(this.A06, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A04))) * 31))) * 31)));
    }
}
