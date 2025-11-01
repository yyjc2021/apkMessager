package p000X;

/* renamed from: X.EtD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31778EtD extends C0JW implements InterfaceC60148UAs {
    public final double A00;
    public final int A01;
    public final long A02;
    public final int A03;
    public final String A04;
    public final String A05;

    public C31778EtD(String str, String str2, double d, int i, int i2, long j) {
        C24750yX.A0G(str, 5);
        this.A03 = i;
        this.A00 = d;
        this.A01 = i2;
        this.A02 = j;
        this.A05 = str;
        this.A04 = str2;
    }

    @Override // p000X.InterfaceC60148UAs
    public String BAL() {
        return this.A04;
    }

    @Override // p000X.InterfaceC60148UAs
    public double BC2() {
        return this.A00;
    }

    @Override // p000X.InterfaceC60148UAs
    public long BCR() {
        return this.A02;
    }

    @Override // p000X.InterfaceC60148UAs
    public int BCV() {
        return this.A03;
    }

    @Override // p000X.InterfaceC60148UAs
    public int BJB() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60148UAs
    public String BJz() {
        return this.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31778EtD) {
                C31778EtD c31778EtD = (C31778EtD) obj;
                if (this.A03 != c31778EtD.A03 || Double.compare(this.A00, c31778EtD.A00) != 0 || this.A01 != c31778EtD.A01 || this.A02 != c31778EtD.A02 || !C24750yX.areEqual(this.A05, c31778EtD.A05) || !C24750yX.areEqual(this.A04, c31778EtD.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A05, AbstractC22364AkP.A00(this.A02, ((((this.A03 * 31) + AbstractC123145qx.A00(this.A00)) * 31) + this.A01) * 31)) + C18P.A05(this.A04);
    }
}
