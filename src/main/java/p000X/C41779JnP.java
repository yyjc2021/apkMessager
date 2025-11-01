package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JnP */
/* loaded from: classes8.dex */
public final class C41779JnP {
    public float A00;
    public EnumC40032Iyw A01;
    public J1C A02;
    public JZR A03;
    public Integer A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public /* synthetic */ C41779JnP(float f, int i, boolean z, boolean z2) {
        f = (i & 1) != 0 ? 100.0f : f;
        C39672It0 c39672It0 = C39672It0.A00;
        Integer num = C0RG.A00;
        EnumC40032Iyw enumC40032Iyw = EnumC40032Iyw.A0r;
        z = (i & 64) != 0 ? false : z;
        boolean zA1N = AnonymousClass001.A1N(i & 128);
        boolean z3 = (i & 256) != 0;
        boolean z4 = (i & 512) == 0 ? z2 : false;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A3I;
        JZR jzr = new JZR();
        jzr.A04 = true;
        jzr.A01 = enumC40033Iyx;
        jzr.A02 = enumC40033Iyx;
        jzr.A00 = enumC40033Iyx;
        jzr.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C18O.A1M(c39672It0, 2, num);
        this.A00 = f;
        this.A02 = c39672It0;
        this.A0A = true;
        this.A04 = num;
        this.A01 = enumC40032Iyw;
        this.A05 = null;
        this.A07 = z;
        this.A06 = zA1N;
        this.A09 = z3;
        this.A08 = z4;
        this.A03 = jzr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41779JnP) {
                C41779JnP c41779JnP = (C41779JnP) obj;
                if (Float.compare(this.A00, c41779JnP.A00) != 0 || !C24750yX.areEqual(this.A02, c41779JnP.A02) || this.A0A != c41779JnP.A0A || this.A04 != c41779JnP.A04 || this.A01 != c41779JnP.A01 || !C24750yX.areEqual(this.A05, c41779JnP.A05) || this.A07 != c41779JnP.A07 || this.A06 != c41779JnP.A06 || this.A09 != c41779JnP.A09 || this.A08 != c41779JnP.A08 || !C24750yX.areEqual(this.A03, c41779JnP.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A03, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AnonymousClass002.A03(this.A01, (AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, AbstractC36435HSq.A09(this.A00)), this.A0A) + AbstractC41148Jcx.A00(this.A04)) * 31) + C18P.A05(this.A05)) * 31, this.A07), this.A06), this.A09), this.A08));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAIUIConfig(bottomSheetInitialHeightPercent=");
        sbA0k.append(this.A00);
        sbA0k.append(", headerAlignment=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldShowMetaAiDonut=");
        sbA0k.append(this.A0A);
        sbA0k.append(", buttonType=");
        sbA0k.append(AbstractC41148Jcx.A01(this.A04));
        sbA0k.append(", buttonIconName=");
        sbA0k.append(this.A01);
        sbA0k.append(", headerTitle=");
        sbA0k.append(this.A05);
        sbA0k.append(", isEdit=");
        sbA0k.append(this.A07);
        sbA0k.append(", isActionButtonVisible=");
        sbA0k.append(this.A06);
        sbA0k.append(", isNavigationButtonVisible=");
        sbA0k.append(this.A09);
        sbA0k.append(", isFullBottomSheet=");
        sbA0k.append(this.A08);
        sbA0k.append(", contentUIConfig=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    public C41779JnP() {
        this(0.0f, 2047, false, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
