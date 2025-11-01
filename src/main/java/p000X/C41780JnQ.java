package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JnQ */
/* loaded from: classes8.dex */
public final class C41780JnQ {
    public final C40348JAr A00;
    public final C40938JYs A01;
    public final EnumC40028Iys A02;
    public final Integer A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C41780JnQ(C40348JAr c40348JAr, C40938JYs c40938JYs, EnumC40028Iys enumC40028Iys, Integer num, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A0B = z;
        this.A02 = enumC40028Iys;
        this.A09 = z2;
        this.A08 = z3;
        this.A06 = z4;
        this.A05 = z5;
        this.A07 = z6;
        this.A01 = c40938JYs;
        this.A00 = c40348JAr;
        this.A0A = z7;
        this.A04 = str;
        this.A03 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41780JnQ) {
                C41780JnQ c41780JnQ = (C41780JnQ) obj;
                if (this.A0B != c41780JnQ.A0B || this.A02 != c41780JnQ.A02 || this.A09 != c41780JnQ.A09 || this.A08 != c41780JnQ.A08 || this.A06 != c41780JnQ.A06 || this.A05 != c41780JnQ.A05 || this.A07 != c41780JnQ.A07 || !C24750yX.areEqual(this.A01, c41780JnQ.A01) || !C24750yX.areEqual(this.A00, c41780JnQ.A00) || this.A0A != c41780JnQ.A0A || !C24750yX.areEqual(this.A04, c41780JnQ.A04) || this.A03 != c41780JnQ.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A02, AbstractC93734aB.A06(this.A0B)) + 1231) * 31, this.A09), this.A08), this.A06);
        int iA00 = AbstractC56782gY.A00();
        int iA012 = (((AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01((iA01 + iA00) * 31, this.A05), this.A07)) + AnonymousClass001.A00(this.A00)) * 31, this.A0A) + C18P.A05(this.A04)) * 31) + iA00) * 31;
        int iIntValue = this.A03.intValue();
        return AbstractC93754aD.A05(1 != iIntValue ? "ATTACHMENT_FOOTER" : "INLINE_CHIP", iIntValue, iA012) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseContainerConfig(isStreaming=");
        sbA0k.append(this.A0B);
        sbA0k.append(", textType=");
        sbA0k.append(this.A02);
        AbstractC36437HSs.A1Y(sbA0k, ", applyContainerPadding=");
        sbA0k.append(", enableUnifiedRichText=");
        sbA0k.append(this.A09);
        sbA0k.append(", enableUnifiedMediaGrid=");
        sbA0k.append(this.A08);
        sbA0k.append(", enableFooterCta=");
        sbA0k.append(this.A06);
        AbstractC165647oU.A1K(sbA0k, ", enableSideBySide=");
        sbA0k.append(", enableDoubleTapGesture=");
        sbA0k.append(this.A05);
        sbA0k.append(", enableInlineCitations=");
        sbA0k.append(this.A07);
        sbA0k.append(", streamingTextConfig=");
        sbA0k.append(this.A01);
        sbA0k.append(", richResponseTruncationConfig=");
        sbA0k.append(this.A00);
        sbA0k.append(", isOutgoingMessage=");
        sbA0k.append(this.A0A);
        sbA0k.append(", threadThemeId=");
        sbA0k.append(this.A04);
        AbstractC165647oU.A1K(sbA0k, ", enableDateWrapperWithLitho=");
        sbA0k.append(", sourcesStyle=");
        sbA0k.append(1 - this.A03.intValue() != 0 ? "ATTACHMENT_FOOTER" : "INLINE_CHIP");
        AbstractC36440HSv.A1S(sbA0k, ECE.A00(1));
        sbA0k.append(", threadId=");
        return AbstractC22360AkL.A0t(null, sbA0k);
    }

    public C41780JnQ() {
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0a;
        C40938JYs c40938JYs = new C40938JYs();
        c40938JYs.A01 = 50;
        c40938JYs.A00 = 100;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this(null, c40938JYs, enumC40028Iys, C0RG.A00, null, false, false, true, false, false, false, false);
    }
}
