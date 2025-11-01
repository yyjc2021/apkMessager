package p000X;

/* renamed from: X.JAr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40348JAr {
    public long A00;
    public InterfaceC44188KsW A01;
    public EnumC40033Iyx A02;
    public EnumC40033Iyx A03;
    public EnumC40028Iys A04;
    public Float A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40348JAr) {
                C40348JAr c40348JAr = (C40348JAr) obj;
                if (this.A03 != c40348JAr.A03 || !C24750yX.areEqual(this.A01, c40348JAr.A01) || this.A06 != c40348JAr.A06 || this.A08 != c40348JAr.A08 || !C24750yX.areEqual(this.A05, c40348JAr.A05) || this.A04 != c40348JAr.A04 || this.A07 != c40348JAr.A07 || this.A02 != c40348JAr.A02 || this.A00 != c40348JAr.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A02, AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, ((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, C18N.A06(this.A03)), this.A06), this.A08) * 31) + AbstractC93734aB.A02(this.A05)) * 31), this.A07)) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC36440HSv.A1S(sbA0k, "RichResponseTruncationConfig(seeMoreTextOverride=");
        sbA0k.append(", seeMoreTextColor=");
        sbA0k.append(this.A03);
        sbA0k.append(", truncationStyle=");
        sbA0k.append(this.A01);
        sbA0k.append(", isContainerExpanded=");
        sbA0k.append(this.A06);
        sbA0k.append(", updateUIThroughParentCallback=");
        sbA0k.append(this.A08);
        AbstractC36440HSv.A1R(sbA0k, ", seeMoreHorizontalPaddingOverrideInDp=");
        sbA0k.append(", seeMoreVerticalPaddingOverrideInDp=");
        sbA0k.append(this.A05);
        sbA0k.append(", seeMoreTextType=");
        sbA0k.append(this.A04);
        sbA0k.append(", showFadeGradient=");
        sbA0k.append(this.A07);
        sbA0k.append(", fadeGradientColor=");
        sbA0k.append(this.A02);
        sbA0k.append(", fadeGradientHeight=");
        return AnonymousClass001.A0a(C2H6.A04(this.A00), sbA0k);
    }
}
