package p000X;

/* loaded from: classes11.dex */
public final class TZD implements UBY {
    public UBY A00;
    public UBY A01;

    @Override // p000X.UBY
    public int AcH(InterfaceC60178UCi interfaceC60178UCi) {
        int iAcH = this.A01.AcH(interfaceC60178UCi) - this.A00.AcH(interfaceC60178UCi);
        if (iAcH < 0) {
            return 0;
        }
        return iAcH;
    }

    @Override // p000X.UBY
    public int Avu(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        int iAvu = this.A01.Avu(interfaceC60178UCi, enumC56738STv) - this.A00.Avu(interfaceC60178UCi, enumC56738STv);
        if (iAvu < 0) {
            return 0;
        }
        return iAvu;
    }

    @Override // p000X.UBY
    public int BB4(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        int iBB4 = this.A01.BB4(interfaceC60178UCi, enumC56738STv) - this.A00.BB4(interfaceC60178UCi, enumC56738STv);
        if (iBB4 < 0) {
            return 0;
        }
        return iBB4;
    }

    @Override // p000X.UBY
    public int BKG(InterfaceC60178UCi interfaceC60178UCi) {
        int iBKG = this.A01.BKG(interfaceC60178UCi) - this.A00.BKG(interfaceC60178UCi);
        if (iBKG < 0) {
            return 0;
        }
        return iBKG;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TZD) {
                TZD tzd = (TZD) obj;
                if (!C24750yX.areEqual(tzd.A01, this.A01) || !C24750yX.areEqual(tzd.A00, this.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA10 = AbstractC56225RyY.A10();
        sbA10.append(this.A01);
        sbA10.append(" - ");
        return AnonymousClass001.A0a(this.A00, sbA10);
    }
}
