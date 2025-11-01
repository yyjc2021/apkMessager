package p000X;

/* loaded from: classes6.dex */
public final class BWQ extends C0JW implements InterfaceC55946Rsz {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    @Override // p000X.InterfaceC55946Rsz
    public String AuP() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55946Rsz
    public String BOL() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D0G(String str) {
        this.A03 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D6k(String str) {
        this.A04 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public EnumC39845Ivq DEY() {
        return EnumC39845Ivq.A07;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BWQ) {
                BWQ bwq = (BWQ) obj;
                if (!C24750yX.areEqual(this.A01, bwq.A01) || !C24750yX.areEqual(this.A02, bwq.A02) || !C24750yX.areEqual(this.A00, bwq.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC93734aB.A03(this.A01) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A00);
    }
}
