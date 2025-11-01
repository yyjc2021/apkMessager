package p000X;

/* loaded from: classes6.dex */
public final class BVu extends C0JW implements InterfaceC30048E6l {
    public EnumC25922CJu A00;
    public String A01;
    public String A02;
    public String A03;
    public InterfaceC60216UDy A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BVu) {
                BVu bVu = (BVu) obj;
                if (!C24750yX.areEqual(this.A01, bVu.A01) || !C24750yX.areEqual(this.A03, bVu.A03) || !C24750yX.areEqual(this.A02, bVu.A02) || this.A00 != bVu.A00 || !C24750yX.areEqual(this.A04, bVu.A04) || this.A05 != bVu.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A00, (AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A01)) + C18P.A05(this.A02)) * 31)), this.A05);
    }
}
