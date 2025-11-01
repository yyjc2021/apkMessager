package p000X;

/* renamed from: X.IpL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39457IpL extends JSK {
    public int A00;
    public EnumC56818SXa A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39457IpL) {
                C39457IpL c39457IpL = (C39457IpL) obj;
                if (!C24750yX.areEqual(this.A05, c39457IpL.A05) || !C24750yX.areEqual(this.A06, c39457IpL.A06) || !C24750yX.areEqual(this.A04, c39457IpL.A04) || this.A00 != c39457IpL.A00 || this.A0E != c39457IpL.A0E || !C24750yX.areEqual(this.A07, c39457IpL.A07) || !C24750yX.areEqual(this.A0B, c39457IpL.A0B) || this.A0D != c39457IpL.A0D || !C24750yX.areEqual(this.A08, c39457IpL.A08) || this.A01 != c39457IpL.A01 || !C24750yX.areEqual(this.A02, c39457IpL.A02) || !C24750yX.areEqual(this.A03, c39457IpL.A03) || this.A0C != c39457IpL.A0C || !C24750yX.areEqual(this.A09, c39457IpL.A09) || this.A0G != c39457IpL.A0G || this.A0F != c39457IpL.A0F || !C24750yX.areEqual(this.A0A, c39457IpL.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass001.A04(this.A03, (((AnonymousClass001.A04(this.A08, AbstractC56782gY.A01((((AbstractC56782gY.A01((AnonymousClass001.A04(this.A04, (AbstractC93734aB.A03(this.A05) + C18P.A05(this.A06)) * 31) + this.A00) * 31, this.A0E) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A0B)) * 31, this.A0D)) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31), this.A0C) + C18P.A05(this.A09)) * 31, this.A0G), this.A0F) + AbstractC93734aB.A04(this.A0A);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomePersonaItem(personaId=");
        sbA0k.append(this.A05);
        sbA0k.append(", personaVersionId=");
        AbstractC36440HSv.A1G(sbA0k, this.A06);
        sbA0k.append(this.A04);
        sbA0k.append(", socialMessagesCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", isParody=");
        sbA0k.append(this.A0E);
        sbA0k.append(", profileImageUrl=");
        sbA0k.append(this.A07);
        sbA0k.append(", yourAiStatus=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isInFirstColumn=");
        sbA0k.append(this.A0D);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A08);
        sbA0k.append(", sectionTitle=");
        sbA0k.append(this.A01);
        sbA0k.append(", indexInSection=");
        sbA0k.append(this.A02);
        sbA0k.append(", creatorName=");
        sbA0k.append(this.A03);
        sbA0k.append(", isEmbodimentEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", tagline=");
        sbA0k.append(this.A09);
        sbA0k.append(", isVerified=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isPosingAsProfessional=");
        sbA0k.append(this.A0F);
        sbA0k.append(", videoIntroSourceImageUri=");
        return AbstractC22360AkL.A0t(this.A0A, sbA0k);
    }
}
