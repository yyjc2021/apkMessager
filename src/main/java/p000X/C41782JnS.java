package p000X;

/* renamed from: X.JnS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41782JnS {
    public final String A00;
    public final String A01;
    public final String A02;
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
    public final String A0D;
    public final String A0E;

    public C41782JnS(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15) {
        this.A01 = str;
        this.A04 = str2;
        this.A09 = str3;
        this.A0D = str4;
        this.A0A = str5;
        this.A0E = str6;
        this.A0B = str7;
        this.A00 = str8;
        this.A07 = str9;
        this.A06 = str10;
        this.A0C = str11;
        this.A05 = str12;
        this.A08 = str13;
        this.A03 = str14;
        this.A02 = str15;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41782JnS) {
                C41782JnS c41782JnS = (C41782JnS) obj;
                if (!C24750yX.areEqual(this.A01, c41782JnS.A01) || !C24750yX.areEqual(this.A04, c41782JnS.A04) || !C24750yX.areEqual(this.A09, c41782JnS.A09) || !C24750yX.areEqual(this.A0D, c41782JnS.A0D) || !C24750yX.areEqual(this.A0A, c41782JnS.A0A) || !C24750yX.areEqual(this.A0E, c41782JnS.A0E) || !C24750yX.areEqual(this.A0B, c41782JnS.A0B) || !C24750yX.areEqual(this.A00, c41782JnS.A00) || !C24750yX.areEqual(this.A07, c41782JnS.A07) || !C24750yX.areEqual(this.A06, c41782JnS.A06) || !C24750yX.areEqual(this.A0C, c41782JnS.A0C) || !C24750yX.areEqual(this.A05, c41782JnS.A05) || !C24750yX.areEqual(this.A08, c41782JnS.A08) || !C24750yX.areEqual(this.A03, c41782JnS.A03) || !C24750yX.areEqual(this.A02, c41782JnS.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A0C, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AnonymousClass001.A04(this.A00, AnonymousClass001.A04(this.A0B, AnonymousClass001.A04(this.A0E, AnonymousClass001.A04(this.A0A, AnonymousClass001.A04(this.A0D, AnonymousClass001.A04(this.A09, AnonymousClass001.A04(this.A04, AbstractC93734aB.A03(this.A01)))))))))))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiLinks(aiDisclosuresLink=");
        sbA0k.append(this.A01);
        sbA0k.append(", aiTermsLink=");
        sbA0k.append(this.A04);
        sbA0k.append(", privacyCenterLink=");
        sbA0k.append(this.A09);
        sbA0k.append(", appLevelPrivacyCenterLink=");
        sbA0k.append(this.A0D);
        sbA0k.append(", privacyPolicyLink=");
        sbA0k.append(this.A0A);
        sbA0k.append(", learnMoreLink=");
        sbA0k.append(this.A0E);
        sbA0k.append(", voiceLearnMoreLink=");
        sbA0k.append(this.A0B);
        sbA0k.append(", aiAtMetaLink=");
        sbA0k.append(this.A00);
        sbA0k.append(", aiTermsShareUKBRLink=");
        sbA0k.append(this.A07);
        sbA0k.append(", aiTermsRightsEUBRLink=");
        sbA0k.append(this.A06);
        sbA0k.append(", aiTermsUsesUKBRLink=");
        sbA0k.append(this.A0C);
        sbA0k.append(", aiTermsObjectUKBRLink=");
        sbA0k.append(this.A05);
        sbA0k.append(", aiTermsUKLink=");
        sbA0k.append(this.A08);
        sbA0k.append(", aiTermsEULink=");
        sbA0k.append(this.A03);
        sbA0k.append(", aiTermsBRLink=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }

    public C41782JnS() {
        this("", "", "", "", "", "", "", "", "", "", "", "", "", "", "");
    }
}
