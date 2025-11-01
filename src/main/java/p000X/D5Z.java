package p000X;

/* loaded from: classes6.dex */
public final class D5Z {
    public final C27629Cyv A00;
    public final C27629Cyv A01;
    public final CKO A02;
    public final CKO A03;
    public final Integer A04;
    public final Integer A05;
    public final Integer A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;

    public D5Z(C27629Cyv c27629Cyv, C27629Cyv c27629Cyv2, CKO cko, CKO cko2, Integer num, Integer num2, Integer num3, String str, boolean z, boolean z2) {
        this.A00 = c27629Cyv;
        this.A01 = c27629Cyv2;
        this.A02 = cko;
        this.A03 = cko2;
        this.A09 = z;
        this.A08 = z2;
        this.A04 = num;
        this.A06 = num2;
        this.A05 = num3;
        this.A07 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof D5Z) {
                D5Z d5z = (D5Z) obj;
                if (!C24750yX.areEqual(this.A00, d5z.A00) || !C24750yX.areEqual(this.A01, d5z.A01) || this.A02 != d5z.A02 || this.A03 != d5z.A03 || this.A09 != d5z.A09 || this.A08 != d5z.A08 || !C24750yX.areEqual(this.A04, d5z.A04) || !C24750yX.areEqual(this.A06, d5z.A06) || !C24750yX.areEqual(this.A05, d5z.A05) || !C24750yX.areEqual(this.A07, d5z.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, ((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31)), this.A09), this.A08) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A04(this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadEmbodimentViewData(backgroundMedia=");
        sbA0k.append(this.A00);
        sbA0k.append(", foregroundMedia=");
        sbA0k.append(this.A01);
        sbA0k.append(", backgroundAnimationType=");
        sbA0k.append(this.A02);
        sbA0k.append(", botAnimationType=");
        sbA0k.append(this.A03);
        sbA0k.append(", shouldShowVideo=");
        sbA0k.append(this.A09);
        sbA0k.append(", shouldAnimateAfterMediaChange=");
        sbA0k.append(this.A08);
        sbA0k.append(", currentChapterIndex=");
        sbA0k.append(this.A04);
        sbA0k.append(", totalChapterCount=");
        sbA0k.append(this.A06);
        sbA0k.append(", score=");
        sbA0k.append(this.A05);
        sbA0k.append(", botSpeakerId=");
        return AbstractC22360AkL.A0t(this.A07, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public D5Z() {
        CKO cko = CKO.A04;
        this(null, null, cko, cko, null, null, null, null, false, false);
    }
}
