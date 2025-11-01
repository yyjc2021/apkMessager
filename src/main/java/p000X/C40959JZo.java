package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JZo */
/* loaded from: classes8.dex */
public final class C40959JZo {
    public C41745Jmq A00;
    public AbstractC40255J6s A01;
    public C41757Jn2 A02;
    public C41746Jmr A03;
    public InterfaceC44627Kzl A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;

    public static final C40959JZo A00(C41745Jmq c41745Jmq, AbstractC40255J6s abstractC40255J6s, C41757Jn2 c41757Jn2, C41746Jmr c41746Jmr, InterfaceC44627Kzl interfaceC44627Kzl, String str, String str2, String str3, boolean z, boolean z2) {
        AbstractC22363AkO.A0u(0, interfaceC44627Kzl, abstractC40255J6s, c41757Jn2, c41745Jmq);
        C24750yX.A0G(c41746Jmr, 8);
        C40959JZo c40959JZo = new C40959JZo();
        c40959JZo.A04 = interfaceC44627Kzl;
        c40959JZo.A06 = str;
        c40959JZo.A07 = str2;
        c40959JZo.A05 = str3;
        c40959JZo.A01 = abstractC40255J6s;
        c40959JZo.A02 = c41757Jn2;
        c40959JZo.A00 = c41745Jmq;
        c40959JZo.A08 = z;
        c40959JZo.A03 = c41746Jmr;
        c40959JZo.A09 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40959JZo;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40959JZo) {
                C40959JZo c40959JZo = (C40959JZo) obj;
                if (!C24750yX.areEqual(this.A04, c40959JZo.A04) || !C24750yX.areEqual(this.A06, c40959JZo.A06) || !C24750yX.areEqual(this.A07, c40959JZo.A07) || !C24750yX.areEqual(this.A05, c40959JZo.A05) || !C24750yX.areEqual(this.A01, c40959JZo.A01) || !C24750yX.areEqual(this.A02, c40959JZo.A02) || !C24750yX.areEqual(this.A00, c40959JZo.A00) || this.A08 != c40959JZo.A08 || !C24750yX.areEqual(this.A03, c40959JZo.A03) || this.A09 != c40959JZo.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A03, AbstractC56782gY.A01(AnonymousClass002.A03(this.A00, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (((((C18N.A06(this.A04) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + AbstractC93734aB.A04(this.A05)) * 31))), this.A08)), this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UIState(prompt=");
        sbA0k.append(this.A04);
        sbA0k.append(", initialContent=");
        sbA0k.append(this.A06);
        sbA0k.append(", prefetchedSuggestion=");
        sbA0k.append(this.A07);
        sbA0k.append(", everstoreId=");
        sbA0k.append(this.A05);
        sbA0k.append(", suggestionState=");
        sbA0k.append(this.A01);
        sbA0k.append(", writeTonesState=");
        sbA0k.append(this.A02);
        sbA0k.append(", inputComposerState=");
        sbA0k.append(this.A00);
        sbA0k.append(", isNuxVisible=");
        sbA0k.append(this.A08);
        sbA0k.append(", errorInfo=");
        sbA0k.append(this.A03);
        sbA0k.append(", streamComplete=");
        return AbstractC36440HSv.A0i(sbA0k, this.A09);
    }
}
