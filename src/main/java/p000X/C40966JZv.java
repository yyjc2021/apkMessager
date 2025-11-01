package p000X;

/* renamed from: X.JZv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40966JZv {
    public final C40966JZv A00;
    public final EnumC39826IvX A01;
    public final EnumC40013Iyc A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final C03R A0D;
    public final boolean A0E;

    public C40966JZv(C40966JZv c40966JZv, EnumC39826IvX enumC39826IvX, EnumC40013Iyc enumC40013Iyc, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, C03R c03r, boolean z) {
        C18Q.A0W(str, str2, str3);
        AbstractC22360AkL.A1P(enumC39826IvX, enumC40013Iyc);
        this.A03 = str;
        this.A0B = str2;
        this.A05 = str3;
        this.A09 = str4;
        this.A08 = str5;
        this.A01 = enumC39826IvX;
        this.A02 = enumC40013Iyc;
        this.A0D = c03r;
        this.A00 = c40966JZv;
        this.A0E = z;
        this.A07 = str6;
        this.A06 = str7;
        this.A04 = str8;
        this.A0A = str9;
        this.A0C = str10;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40966JZv) {
                C40966JZv c40966JZv = (C40966JZv) obj;
                if (!C24750yX.areEqual(this.A03, c40966JZv.A03) || !C24750yX.areEqual(this.A0B, c40966JZv.A0B) || !C24750yX.areEqual(this.A05, c40966JZv.A05) || !C24750yX.areEqual(this.A09, c40966JZv.A09) || !C24750yX.areEqual(this.A08, c40966JZv.A08) || this.A01 != c40966JZv.A01 || this.A02 != c40966JZv.A02 || !C24750yX.areEqual(this.A0D, c40966JZv.A0D) || !C24750yX.areEqual(this.A00, c40966JZv.A00) || this.A0E != c40966JZv.A0E || !C24750yX.areEqual(this.A07, c40966JZv.A07) || !C24750yX.areEqual(this.A06, c40966JZv.A06) || !C24750yX.areEqual(this.A04, c40966JZv.A04) || !C24750yX.areEqual(this.A0A, c40966JZv.A0A) || !C24750yX.areEqual(this.A0C, c40966JZv.A0C)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((AbstractC56782gY.A01((AnonymousClass002.A03(this.A0D, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A0B, AbstractC93734aB.A03(this.A03))) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A08)) * 31))) + AnonymousClass001.A00(this.A00)) * 31, this.A0E) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A0A)) * 31) + AbstractC93734aB.A04(this.A0C);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImagineCanvasGeneratedMedia(id=");
        sbA0k.append(this.A03);
        sbA0k.append(", uri=");
        AbstractC36440HSv.A1H(sbA0k, this.A0B);
        AbstractC36440HSv.A1N(sbA0k, this.A05);
        AbstractC36440HSv.A1M(sbA0k, this.A09);
        AbstractC36440HSv.A1L(sbA0k, this.A08);
        sbA0k.append(this.A01);
        sbA0k.append(", imagineType=");
        sbA0k.append(this.A02);
        sbA0k.append(", mediaResolution=");
        sbA0k.append(this.A0D);
        sbA0k.append(", unanimatedResult=");
        sbA0k.append(this.A00);
        sbA0k.append(", isExistingMedia=");
        sbA0k.append(this.A0E);
        sbA0k.append(", promptSubmissionEventId=");
        AbstractC36440HSv.A1K(sbA0k, this.A07);
        sbA0k.append(this.A06);
        sbA0k.append(", imageRemoteUrl=");
        sbA0k.append(this.A04);
        sbA0k.append(", trackingToken=");
        sbA0k.append(this.A0A);
        sbA0k.append(", userInteractionInfoId=");
        return AbstractC22360AkL.A0t(this.A0C, sbA0k);
    }
}
