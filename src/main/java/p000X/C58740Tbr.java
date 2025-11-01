package p000X;

/* renamed from: X.Tbr */
/* loaded from: classes11.dex */
public final class C58740Tbr implements U6F {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final C53587QQa A05;
    public final C53595QQn A06;
    public final C58446TGf A07;
    public final C58447TGg A08;

    public C58740Tbr(C53587QQa c53587QQa, C53595QQn c53595QQn, C58446TGf c58446TGf, C58447TGg c58447TGg, int i, int i2, int i3, int i4, long j) {
        this.A02 = i;
        this.A03 = i2;
        this.A04 = j;
        this.A07 = c58446TGf;
        this.A05 = c53587QQa;
        this.A06 = c53595QQn;
        this.A01 = i3;
        this.A00 = i4;
        this.A08 = c58447TGg;
        if (j != C58567TSv.A01) {
            float fA03 = AbstractC56224RyX.A03(j);
            if (fA03 < 0.0f) {
                StringBuilder sbA0n = AnonymousClass001.A0n("lineHeight can't be negative (");
                sbA0n.append(fA03);
                throw AnonymousClass001.A0P(AnonymousClass001.A0g(sbA0n, ')'));
            }
        }
    }

    public final C58740Tbr A00(C58740Tbr c58740Tbr) {
        if (c58740Tbr == null) {
            return this;
        }
        int i = c58740Tbr.A02;
        int i2 = c58740Tbr.A03;
        long j = c58740Tbr.A04;
        C58446TGf c58446TGf = c58740Tbr.A07;
        return AbstractC58554TNy.A01(this, c58740Tbr.A05, c58740Tbr.A06, c58446TGf, c58740Tbr.A08, i, i2, c58740Tbr.A01, c58740Tbr.A00, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58740Tbr) {
                C58740Tbr c58740Tbr = (C58740Tbr) obj;
                if (this.A02 == c58740Tbr.A02 && this.A03 == c58740Tbr.A03) {
                    long j = this.A04;
                    long j2 = c58740Tbr.A04;
                    C57306Skt[] c57306SktArr = C58567TSv.A02;
                    if (j != j2 || !C24750yX.areEqual(this.A07, c58740Tbr.A07) || !C24750yX.areEqual(this.A05, c58740Tbr.A05) || !C24750yX.areEqual(this.A06, c58740Tbr.A06) || this.A01 != c58740Tbr.A01 || this.A00 != c58740Tbr.A00 || !C24750yX.areEqual(this.A08, c58740Tbr.A08)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.A02 * 31) + this.A03) * 31;
        long j = this.A04;
        C57306Skt[] c57306SktArr = C58567TSv.A02;
        int iA00 = (((((((((AbstractC22364AkP.A00(j, i) + AnonymousClass001.A03(this.A07)) * 31) + AnonymousClass001.A03(this.A05)) * 31) + AnonymousClass001.A03(this.A06)) * 31) + this.A01) * 31) + this.A00) * 31;
        C58447TGg c58447TGg = this.A08;
        return iA00 + (c58447TGg != null ? c58447TGg.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParagraphStyle(textAlign=");
        sbA0k.append((Object) TGJ.A00(this.A02));
        sbA0k.append(", textDirection=");
        sbA0k.append((Object) TGK.A00(this.A03));
        sbA0k.append(", lineHeight=");
        AbstractC56225RyY.A19(this.A04, sbA0k);
        sbA0k.append(", textIndent=");
        sbA0k.append(this.A07);
        sbA0k.append(", platformStyle=");
        sbA0k.append(this.A05);
        sbA0k.append(", lineHeightStyle=");
        sbA0k.append(this.A06);
        sbA0k.append(", lineBreak=");
        sbA0k.append((Object) TGI.A00(this.A01));
        sbA0k.append(", hyphens=");
        sbA0k.append((Object) TGH.A00(this.A00));
        sbA0k.append(", textMotion=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }
}
