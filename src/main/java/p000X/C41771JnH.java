package p000X;

/* renamed from: X.JnH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41771JnH {
    public final JZN A00;
    public final C41748Jmt A01;
    public final AbstractC40100J0p A02;
    public final Integer A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final boolean A08;

    public C41771JnH(JZN jzn, C41748Jmt c41748Jmt, AbstractC40100J0p abstractC40100J0p, Integer num, String str, String str2, String str3, String str4, boolean z) {
        this.A08 = z;
        this.A00 = jzn;
        this.A04 = str;
        this.A02 = abstractC40100J0p;
        this.A01 = c41748Jmt;
        this.A06 = str2;
        this.A07 = str3;
        this.A05 = str4;
        this.A03 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41771JnH) {
                C41771JnH c41771JnH = (C41771JnH) obj;
                if (this.A08 != c41771JnH.A08 || !C24750yX.areEqual(this.A00, c41771JnH.A00) || !C24750yX.areEqual(this.A04, c41771JnH.A04) || !C24750yX.areEqual(this.A02, c41771JnH.A02) || !C24750yX.areEqual(this.A01, c41771JnH.A01) || !C24750yX.areEqual(this.A06, c41771JnH.A06) || !C24750yX.areEqual(this.A07, c41771JnH.A07) || !C24750yX.areEqual(this.A05, c41771JnH.A05) || !C24750yX.areEqual(this.A03, c41771JnH.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((AbstractC93734aB.A06(this.A08) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A02(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiLookupConsumptionCardDataResponse(isStreamFinished=");
        sbA0k.append(this.A08);
        sbA0k.append(", aiLookupConsumptionCardEntity=");
        sbA0k.append(this.A00);
        sbA0k.append(", bodyContent=");
        sbA0k.append(this.A04);
        sbA0k.append(", error=");
        sbA0k.append(this.A02);
        sbA0k.append(", sources=");
        sbA0k.append(this.A01);
        sbA0k.append(", requestId=");
        AbstractC36440HSv.A1N(sbA0k, this.A06);
        sbA0k.append(this.A07);
        sbA0k.append(", contextToken=");
        sbA0k.append(this.A05);
        sbA0k.append(", contextTokenType=");
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }

    public C41771JnH() {
        this(null, null, null, null, null, null, null, null, false);
    }
}
