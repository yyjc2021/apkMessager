package p000X;

/* loaded from: classes11.dex */
public final class TZE implements UBY {
    public final UBY A00;
    public final UBY A01;

    public TZE(UBY uby, UBY uby2) {
        this.A00 = uby;
        this.A01 = uby2;
    }

    @Override // p000X.UBY
    public int AcH(InterfaceC60178UCi interfaceC60178UCi) {
        return Math.max(this.A00.AcH(interfaceC60178UCi), this.A01.AcH(interfaceC60178UCi));
    }

    @Override // p000X.UBY
    public int Avu(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return Math.max(this.A00.Avu(interfaceC60178UCi, enumC56738STv), this.A01.Avu(interfaceC60178UCi, enumC56738STv));
    }

    @Override // p000X.UBY
    public int BB4(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return Math.max(this.A00.BB4(interfaceC60178UCi, enumC56738STv), this.A01.BB4(interfaceC60178UCi, enumC56738STv));
    }

    @Override // p000X.UBY
    public int BKG(InterfaceC60178UCi interfaceC60178UCi) {
        return Math.max(this.A00.BKG(interfaceC60178UCi), this.A01.BKG(interfaceC60178UCi));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TZE) {
                TZE tze = (TZE) obj;
                if (!C24750yX.areEqual(tze.A00, this.A00) || !C24750yX.areEqual(tze.A01, this.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode() + C18N.A06(this.A01);
    }

    public String toString() {
        StringBuilder sbA10 = AbstractC56225RyY.A10();
        sbA10.append(this.A00);
        sbA10.append(" \u222a ");
        return AnonymousClass001.A0a(this.A01, sbA10);
    }
}
