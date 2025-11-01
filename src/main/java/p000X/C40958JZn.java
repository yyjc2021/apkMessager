package p000X;

/* renamed from: X.JZn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40958JZn {
    public final String A00;
    public final int A01;
    public final Long A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;

    public C40958JZn(Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this.A01 = i;
        this.A05 = str;
        this.A00 = str2;
        this.A04 = str3;
        this.A02 = l;
        this.A08 = str4;
        this.A03 = str5;
        this.A06 = str6;
        this.A07 = str7;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40958JZn) {
                C40958JZn c40958JZn = (C40958JZn) obj;
                if (this.A01 != c40958JZn.A01 || !C24750yX.areEqual(this.A05, c40958JZn.A05) || !C24750yX.areEqual(this.A00, c40958JZn.A00) || !C24750yX.areEqual(this.A04, c40958JZn.A04) || !C24750yX.areEqual(this.A02, c40958JZn.A02) || !C24750yX.areEqual(this.A08, c40958JZn.A08) || !C24750yX.areEqual(this.A03, c40958JZn.A03) || !C24750yX.areEqual(this.A06, c40958JZn.A06) || !C24750yX.areEqual(this.A07, c40958JZn.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A07, (((((((((AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A05, this.A01 * 31)) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A06)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SideBySideSurveyMetadata(surveyId=");
        sbA0k.append(this.A01);
        sbA0k.append(", simonSessionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", primaryResponseId=");
        sbA0k.append(this.A00);
        sbA0k.append(", responseOtId=");
        sbA0k.append(this.A04);
        sbA0k.append(", responseTimestampMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", threadId=");
        sbA0k.append(this.A08);
        sbA0k.append(", botId=");
        sbA0k.append(this.A03);
        sbA0k.append(", tessaSessionFbid=");
        sbA0k.append(this.A06);
        sbA0k.append(", testArmName=");
        return AbstractC22360AkL.A0t(this.A07, sbA0k);
    }
}
