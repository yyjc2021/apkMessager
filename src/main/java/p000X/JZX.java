package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZX {
    public int A00;
    public C29X A01;
    public EnumC39956Ixd A02;
    public InterfaceC60216UDy A03;
    public InterfaceC60216UDy A04;
    public boolean A05;

    public JZX() {
        EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A03;
        U5H u5h = U5H.A01;
        C29Y c29y = C29X.A02;
        C18O.A1O(u5h, 2, c29y);
        this.A02 = enumC39956Ixd;
        this.A04 = u5h;
        this.A03 = u5h;
        this.A00 = 0;
        this.A05 = false;
        this.A01 = c29y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZX) {
                JZX jzx = (JZX) obj;
                if (this.A02 != jzx.A02 || !C24750yX.areEqual(this.A04, jzx.A04) || !C24750yX.areEqual(this.A03, jzx.A03) || this.A00 != jzx.A00 || this.A05 != jzx.A05 || !C24750yX.areEqual(this.A01, jzx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AbstractC56782gY.A01((AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, C18N.A06(this.A02))) + this.A00) * 31, this.A05));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UiState(loadingState=");
        sbA0k.append(this.A02);
        sbA0k.append(", sectionHeaders=");
        sbA0k.append(this.A04);
        sbA0k.append(", listItems=");
        sbA0k.append(this.A03);
        sbA0k.append(", selectedSectionIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", hidePersonaCreators=");
        sbA0k.append(this.A05);
        sbA0k.append(", aiSectionListComponentStyle=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
