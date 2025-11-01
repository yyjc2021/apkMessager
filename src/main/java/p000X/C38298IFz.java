package p000X;

/* renamed from: X.IFz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38298IFz extends C0JW implements InterfaceC55946Rsz {
    public long A00;
    public CO2 A01;
    public String A02;
    public String A03;

    @Override // p000X.InterfaceC55946Rsz
    public String AuP() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55946Rsz
    public String BOL() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D0G(String str) {
        this.A02 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public void D6k(String str) {
        this.A03 = str;
    }

    @Override // p000X.InterfaceC55946Rsz
    public EnumC39845Ivq DEY() {
        return EnumC39845Ivq.A06;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38298IFz) {
                C38298IFz c38298IFz = (C38298IFz) obj;
                if (this.A00 != c38298IFz.A00 || this.A01 != c38298IFz.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC22358AkJ.A03(this.A00));
    }
}
