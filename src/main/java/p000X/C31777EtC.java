package p000X;

/* renamed from: X.EtC, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31777EtC extends C0JW implements InterfaceC60148UAs {
    public double A00;
    public int A01;
    public int A02;
    public long A03;
    public String A04;
    public String A05;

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
        return this.A03;
    }

    @Override // p000X.InterfaceC60148UAs
    public int BCV() {
        return this.A01;
    }

    @Override // p000X.InterfaceC60148UAs
    public int BJB() {
        return this.A02;
    }

    @Override // p000X.InterfaceC60148UAs
    public String BJz() {
        return this.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31777EtC) {
                C31777EtC c31777EtC = (C31777EtC) obj;
                if (this.A01 != c31777EtC.A01 || Double.compare(this.A00, c31777EtC.A00) != 0 || this.A02 != c31777EtC.A02 || this.A03 != c31777EtC.A03 || !C24750yX.areEqual(this.A05, c31777EtC.A05) || !C24750yX.areEqual(this.A04, c31777EtC.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A05, AbstractC22364AkP.A00(this.A03, ((((this.A01 * 31) + AbstractC123145qx.A00(this.A00)) * 31) + this.A02) * 31)) + C18P.A05(this.A04);
    }
}
