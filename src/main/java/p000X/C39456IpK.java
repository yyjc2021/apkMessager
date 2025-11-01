package p000X;

/* renamed from: X.IpK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39456IpK extends JSK {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public InterfaceC60216UDy A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39456IpK) {
                C39456IpK c39456IpK = (C39456IpK) obj;
                if (!C24750yX.areEqual(this.A05, c39456IpK.A05) || !C24750yX.areEqual(this.A07, c39456IpK.A07) || !C24750yX.areEqual(this.A01, c39456IpK.A01) || !C24750yX.areEqual(this.A04, c39456IpK.A04) || this.A00 != c39456IpK.A00 || this.A0D != c39456IpK.A0D || !C24750yX.areEqual(this.A06, c39456IpK.A06) || !C24750yX.areEqual(this.A0A, c39456IpK.A0A) || !C24750yX.areEqual(this.A08, c39456IpK.A08) || !C24750yX.areEqual(this.A02, c39456IpK.A02) || !C24750yX.areEqual(this.A03, c39456IpK.A03) || this.A0C != c39456IpK.A0C || !C24750yX.areEqual(this.A09, c39456IpK.A09) || this.A0F != c39456IpK.A0F || !C24750yX.areEqual(this.A0B, c39456IpK.A0B) || this.A0E != c39456IpK.A0E) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AbstractC56782gY.A01((AbstractC56782gY.A01((AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A08, (((AbstractC56782gY.A01((AnonymousClass001.A04(this.A04, (AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A05)) + C18P.A05(this.A01)) * 31) + this.A00) * 31, this.A0D) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A0A)) * 31)) + C18P.A05(this.A03)) * 31, this.A0C) + C18P.A05(this.A09)) * 31, this.A0F) + AbstractC93734aB.A02(this.A0B)) * 31, this.A0E);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AiHomePersonaHeroItem(personaId=");
        sbA0k.append(this.A05);
        sbA0k.append(", publishedVersionId=");
        sbA0k.append(this.A07);
        sbA0k.append(", botId=");
        AbstractC36440HSv.A1G(sbA0k, this.A01);
        sbA0k.append(this.A04);
        sbA0k.append(", socialMessagesCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", isParody=");
        sbA0k.append(this.A0D);
        sbA0k.append(", profileImageUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", yourAiStatus=");
        sbA0k.append(this.A0A);
        sbA0k.append(", sectionId=");
        sbA0k.append(this.A08);
        sbA0k.append(", creatorName=");
        sbA0k.append(this.A02);
        sbA0k.append(", creatorProfileUrl=");
        sbA0k.append(this.A03);
        sbA0k.append(", isEmbodimentEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", tagline=");
        sbA0k.append(this.A09);
        sbA0k.append(", isVerified=");
        sbA0k.append(this.A0F);
        sbA0k.append(", textGradientList=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isPosingAsProfessional=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0E);
    }
}
