package p000X;

/* renamed from: X.7pV, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C7pV extends C0JW implements InterfaceC21909AcT {
    public long A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7pV) {
                C7pV c7pV = (C7pV) obj;
                if (!C24750yX.areEqual(this.A02, c7pV.A02) || !C24750yX.areEqual(this.A04, c7pV.A04) || !C24750yX.areEqual(this.A03, c7pV.A03) || this.A00 != c7pV.A00 || this.A05 != c7pV.A05 || !C24750yX.areEqual(this.A01, c7pV.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A01(this.A00, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A02)))), this.A05) + C18P.A05(this.A01);
    }
}
