package p000X;

/* renamed from: X.JAt */
/* loaded from: classes8.dex */
public final class C40350JAt {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public Float A04;
    public Float A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40350JAt) {
                C40350JAt c40350JAt = (C40350JAt) obj;
                if (this.A09 != c40350JAt.A09 || this.A07 != c40350JAt.A07 || this.A06 != c40350JAt.A06 || this.A02 != c40350JAt.A02 || Float.compare(this.A00, c40350JAt.A00) != 0 || this.A08 != c40350JAt.A08 || this.A03 != c40350JAt.A03 || this.A01 != c40350JAt.A01 || !C24750yX.areEqual(this.A04, c40350JAt.A04) || !C24750yX.areEqual(this.A05, c40350JAt.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC56782gY.A01(C18N.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A09), this.A07), this.A06) + this.A02) * 31, this.A00), this.A08) + this.A03) * 31) + this.A01) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AdvancedListFormatConfig(isNestedUnorderedListEnabled=");
        sbA0k.append(this.A09);
        sbA0k.append(", isNestedOrderedListEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", isBulletScalerEnabled=");
        sbA0k.append(this.A06);
        sbA0k.append(", lineHeight=");
        sbA0k.append(this.A02);
        sbA0k.append(", fontSize=");
        sbA0k.append(this.A00);
        sbA0k.append(", isNestedOrderedListStylingEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", topListSpacing=");
        sbA0k.append(this.A03);
        sbA0k.append(", bottomListSpacing=");
        sbA0k.append(this.A01);
        sbA0k.append(", bulletRadiusScale=");
        sbA0k.append(this.A04);
        sbA0k.append(", leadingMarginScale=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }
}
