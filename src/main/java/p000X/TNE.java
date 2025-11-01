package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TNE {
    public static final TNE A03;
    public C58740Tbr A00;
    public C57300Skn A01;
    public C58741Tbs A02;

    static {
        long j = TVs.A05;
        long j2 = C58567TSv.A01;
        C58741Tbs c58741Tbs = new C58741Tbs(null, null, null, null, null, null, null, null, null, C58555TNz.A00(j), null, null, j2, j2, j);
        C58740Tbr c58740Tbr = new C58740Tbr(null, null, null, null, Integer.MIN_VALUE, Integer.MIN_VALUE, 0, Integer.MIN_VALUE, j2);
        TNE tne = new TNE();
        tne.A02 = c58741Tbs;
        tne.A00 = c58740Tbr;
        tne.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = tne;
    }

    public TNE(C58740Tbr c58740Tbr, C58741Tbs c58741Tbs) {
        C57300Skn c57300Skn;
        C53587QQa c53587QQa = c58740Tbr.A05;
        if (c53587QQa == null) {
            c57300Skn = null;
        } else {
            c57300Skn = new C57300Skn();
            c57300Skn.A00 = c53587QQa;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A02 = c58741Tbs;
        this.A00 = c58740Tbr;
        this.A01 = c57300Skn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final boolean A00(TNE tne) {
        if (this != tne) {
            return C24750yX.areEqual(this.A00, tne.A00) && this.A02.A01(tne.A02);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TNE) {
                TNE tne = (TNE) obj;
                if (!C24750yX.areEqual(this.A02, tne.A02) || !C24750yX.areEqual(this.A00, tne.A00) || !C24750yX.areEqual(this.A01, tne.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, C18N.A06(this.A02)) + AnonymousClass001.A03(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TextStyle(color=");
        AbstractC56225RyY.A18(this.A02.A0C.Af4(), sbA0k);
        AbstractC36440HSv.A1R(sbA0k, ", brush=");
        sbA0k.append(", alpha=");
        sbA0k.append(this.A02.A0C.AYi());
        sbA0k.append(", fontSize=");
        AbstractC56225RyY.A19(this.A02.A01, sbA0k);
        sbA0k.append(", fontWeight=");
        sbA0k.append(this.A02.A08);
        sbA0k.append(", fontStyle=");
        sbA0k.append(this.A02.A06);
        sbA0k.append(", fontSynthesis=");
        sbA0k.append(this.A02.A07);
        sbA0k.append(", fontFamily=");
        sbA0k.append(this.A02.A05);
        sbA0k.append(", fontFeatureSettings=");
        C58741Tbs c58741Tbs = this.A02;
        sbA0k.append(c58741Tbs.A0E);
        sbA0k.append(", letterSpacing=");
        AbstractC56225RyY.A19(c58741Tbs.A02, sbA0k);
        sbA0k.append(", baselineShift=");
        sbA0k.append(this.A02.A0A);
        sbA0k.append(", textGeometricTransform=");
        sbA0k.append(this.A02.A0D);
        sbA0k.append(", localeList=");
        sbA0k.append(this.A02.A09);
        sbA0k.append(", background=");
        AbstractC56225RyY.A18(this.A02.A00, sbA0k);
        sbA0k.append(", textDecoration=");
        sbA0k.append(this.A02.A0B);
        sbA0k.append(", shadow=");
        sbA0k.append(this.A02.A03);
        sbA0k.append(", drawStyle=");
        sbA0k.append(this.A02.A04);
        sbA0k.append(AbstractC50862Ofx.A00(138));
        sbA0k.append((Object) TGJ.A00(this.A00.A02));
        sbA0k.append(", textDirection=");
        sbA0k.append((Object) TGK.A00(this.A00.A03));
        sbA0k.append(", lineHeight=");
        AbstractC56225RyY.A19(this.A00.A04, sbA0k);
        sbA0k.append(", textIndent=");
        sbA0k.append(this.A00.A07);
        sbA0k.append(", platformStyle=");
        sbA0k.append(this.A01);
        sbA0k.append(", lineHeightStyle=");
        sbA0k.append(this.A00.A06);
        sbA0k.append(", lineBreak=");
        sbA0k.append((Object) TGI.A00(this.A00.A01));
        sbA0k.append(", hyphens=");
        sbA0k.append((Object) TGH.A00(this.A00.A00));
        sbA0k.append(", textMotion=");
        return AnonymousClass001.A0a(this.A00.A08, sbA0k);
    }
}
