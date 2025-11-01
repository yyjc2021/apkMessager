package p000X;

/* loaded from: classes8.dex */
public final class JZP {
    public final EnumC39956Ixd A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final String A04;

    public JZP(EnumC39956Ixd enumC39956Ixd, String str, String str2, String str3, boolean z) {
        C24750yX.A0G(str2, 3);
        this.A00 = enumC39956Ixd;
        this.A02 = str;
        this.A04 = str2;
        this.A03 = z;
        this.A01 = str3;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZP) {
                JZP jzp = (JZP) obj;
                if (this.A00 != jzp.A00 || !C24750yX.areEqual(this.A02, jzp.A02) || !C24750yX.areEqual(this.A04, jzp.A04) || this.A03 != jzp.A03 || !C24750yX.areEqual(this.A01, jzp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, C18N.A06(this.A00))), this.A03) + C18P.A05(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SectionMetadata(loadingState=");
        sbA0k.append(this.A00);
        sbA0k.append(", sectionId=");
        AbstractC36440HSv.A1G(sbA0k, this.A02);
        sbA0k.append(this.A04);
        sbA0k.append(", hasNextPage=");
        sbA0k.append(this.A03);
        sbA0k.append(", afterCursor=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
