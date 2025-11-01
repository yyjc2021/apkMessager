package p000X;

/* loaded from: classes8.dex */
public final class K2E implements UBY {
    public int A00;
    public UBY A01;

    @Override // p000X.UBY
    public int AcH(InterfaceC60178UCi interfaceC60178UCi) {
        if ((this.A00 & 32) != 0) {
            return this.A01.AcH(interfaceC60178UCi);
        }
        return 0;
    }

    @Override // p000X.UBY
    public int Avu(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return 0;
    }

    @Override // p000X.UBY
    public int BB4(InterfaceC60178UCi interfaceC60178UCi, EnumC56738STv enumC56738STv) {
        return 0;
    }

    @Override // p000X.UBY
    public int BKG(InterfaceC60178UCi interfaceC60178UCi) {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof K2E) {
                K2E k2e = (K2E) obj;
                if (!C24750yX.areEqual(this.A01, k2e.A01) || this.A00 != k2e.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        sbA0k.append(this.A01);
        sbA0k.append(" only ");
        int i = this.A00;
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        if ((i & 32) == 32) {
            if (sbA0k2.length() > 0) {
                sbA0k2.append('+');
            }
            sbA0k2.append("Bottom");
        }
        sbA0k.append((Object) AbstractC10760Rg.A0a("WindowInsetsSides(", C24750yX.A03(sbA0k2), ')'));
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
