package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class KML implements InterfaceC44170KsE {
    public final int A00;
    public final int A01;
    public final EnumC39826IvX A02;
    public final EnumC40013Iyc A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    @NeverInline
    public KML(EnumC39826IvX enumC39826IvX, EnumC40013Iyc enumC40013Iyc, String str, String str2, String str3, String str4, String str5, int i, int i2, boolean z) {
        this.A04 = str;
        this.A05 = str2;
        this.A02 = enumC39826IvX;
        this.A03 = enumC40013Iyc;
        this.A00 = i;
        this.A01 = i2;
        this.A09 = z;
        this.A06 = str3;
        this.A07 = str4;
        this.A08 = str5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KML) {
                KML kml = (KML) obj;
                if (!C24750yX.areEqual(this.A04, kml.A04) || !C24750yX.areEqual(this.A05, kml.A05) || this.A02 != kml.A02 || this.A03 != kml.A03 || this.A00 != kml.A00 || this.A01 != kml.A01 || this.A09 != kml.A09 || !C24750yX.areEqual(this.A06, kml.A06) || !C24750yX.areEqual(this.A07, kml.A07) || !C24750yX.areEqual(this.A08, kml.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A04)))) + this.A00) * 31) + this.A01) * 31, this.A09) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A07)) * 31) + AbstractC93734aB.A04(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Download(imageId=");
        AbstractC36440HSv.A1J(sbA0k, this.A04);
        AbstractC36440HSv.A1L(sbA0k, this.A05);
        sbA0k.append(this.A02);
        sbA0k.append(", imagineType=");
        sbA0k.append(this.A03);
        sbA0k.append(", imageIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", maxIndex=");
        sbA0k.append(this.A01);
        sbA0k.append(", isEditScreen=");
        sbA0k.append(this.A09);
        sbA0k.append(", promptId=");
        AbstractC36440HSv.A1M(sbA0k, this.A06);
        AbstractC36440HSv.A1N(sbA0k, this.A07);
        return AbstractC22360AkL.A0t(this.A08, sbA0k);
    }
}
