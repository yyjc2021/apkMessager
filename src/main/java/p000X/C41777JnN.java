package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JnN */
/* loaded from: classes8.dex */
public final class C41777JnN {
    public final C40302J8x A00;
    public final C40303J8y A01;
    public final EnumC56818SXa A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final InterfaceC60216UDy A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C41777JnN(C40302J8x c40302J8x, C40303J8y c40303J8y, EnumC56818SXa enumC56818SXa, Integer num, String str, String str2, String str3, InterfaceC60216UDy interfaceC60216UDy, boolean z, boolean z2, boolean z3) {
        this.A09 = z;
        this.A08 = z2;
        this.A00 = c40302J8x;
        this.A04 = str;
        this.A03 = num;
        this.A01 = c40303J8y;
        this.A07 = interfaceC60216UDy;
        this.A0A = z3;
        this.A05 = str2;
        this.A06 = str3;
        this.A02 = enumC56818SXa;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41777JnN) {
                C41777JnN c41777JnN = (C41777JnN) obj;
                if (this.A09 != c41777JnN.A09 || this.A08 != c41777JnN.A08 || !C24750yX.areEqual(this.A00, c41777JnN.A00) || !C24750yX.areEqual(this.A04, c41777JnN.A04) || !C24750yX.areEqual(this.A03, c41777JnN.A03) || !C24750yX.areEqual(this.A01, c41777JnN.A01) || !C24750yX.areEqual(this.A07, c41777JnN.A07) || this.A0A != c41777JnN.A0A || !C24750yX.areEqual(this.A05, c41777JnN.A05) || !C24750yX.areEqual(this.A06, c41777JnN.A06) || this.A02 != c41777JnN.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A07, (((AnonymousClass001.A04(this.A04, AnonymousClass002.A03(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A09), this.A08))) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31), this.A0A) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UiState(isPersonaListVisible=");
        sbA0k.append(this.A09);
        sbA0k.append(", isLoadingErrorComponentVisible=");
        sbA0k.append(this.A08);
        sbA0k.append(", loadingIndicatorState=");
        sbA0k.append(this.A00);
        sbA0k.append(", searchQuery=");
        sbA0k.append(this.A04);
        sbA0k.append(", headerStringRes=");
        sbA0k.append(this.A03);
        sbA0k.append(", noResultsTextState=");
        sbA0k.append(this.A01);
        sbA0k.append(", personas=");
        sbA0k.append(this.A07);
        sbA0k.append(", listHasAutoLoadMore=");
        sbA0k.append(this.A0A);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", sectionName=");
        sbA0k.append(this.A06);
        sbA0k.append(", entrySection=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    public C41777JnN() {
        C40302J8x c40302J8x = new C40302J8x();
        c40302J8x.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this(c40302J8x, null, null, null, "", null, null, U5H.A01, false, false, false);
    }
}
