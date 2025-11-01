package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JnI */
/* loaded from: classes8.dex */
public final class C41772JnI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public EnumC39956Ixd A04;
    public String A05;
    public InterfaceC60216UDy A06;
    public InterfaceC60216UDy A07;
    public boolean A08;

    public C41772JnI() {
        EnumC39956Ixd enumC39956Ixd = EnumC39956Ixd.A03;
        U5H u5h = U5H.A01;
        boolean zA1Y = AbstractC22357AkI.A1Y(u5h);
        this.A04 = enumC39956Ixd;
        this.A07 = u5h;
        this.A06 = u5h;
        this.A03 = zA1Y ? 1 : 0;
        this.A02 = zA1Y ? 1 : 0;
        this.A08 = zA1Y;
        this.A00 = zA1Y ? 1 : 0;
        this.A05 = null;
        this.A01 = zA1Y ? 1 : 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C41772JnI A00(EnumC39956Ixd enumC39956Ixd, InterfaceC60216UDy interfaceC60216UDy, InterfaceC60216UDy interfaceC60216UDy2, int i, int i2) {
        C41772JnI c41772JnI = new C41772JnI();
        c41772JnI.A04 = enumC39956Ixd;
        c41772JnI.A07 = interfaceC60216UDy;
        c41772JnI.A06 = interfaceC60216UDy2;
        c41772JnI.A03 = i;
        c41772JnI.A02 = i2;
        return c41772JnI;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41772JnI) {
                C41772JnI c41772JnI = (C41772JnI) obj;
                if (this.A04 != c41772JnI.A04 || !C24750yX.areEqual(this.A07, c41772JnI.A07) || !C24750yX.areEqual(this.A06, c41772JnI.A06) || this.A03 != c41772JnI.A03 || this.A02 != c41772JnI.A02 || this.A08 != c41772JnI.A08 || this.A00 != c41772JnI.A00 || !C24750yX.areEqual(this.A05, c41772JnI.A05) || this.A01 != c41772JnI.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A07, C18N.A06(this.A04))) + this.A03) * 31) + this.A02) * 31, this.A08) + this.A00) * 31) + C18P.A05(this.A05)) * 31) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UiState(loadingState=");
        sbA0k.append(this.A04);
        sbA0k.append(", sectionHeaders=");
        sbA0k.append(this.A07);
        sbA0k.append(", listItems=");
        sbA0k.append(this.A06);
        sbA0k.append(", selectedSectionIndex=");
        sbA0k.append(this.A03);
        sbA0k.append(", selectedHeroSectionIndex=");
        sbA0k.append(this.A02);
        sbA0k.append(", hybridModeEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", listScrollIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", listScrollItemId=");
        sbA0k.append(this.A05);
        sbA0k.append(", listScrollOffset=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }
}
