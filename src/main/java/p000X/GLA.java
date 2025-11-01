package p000X;

/* loaded from: classes7.dex */
public final class GLA {
    public final EnumC34131dQ A00;
    public final E7D A01;
    public final UBW A02;
    public final InterfaceC165347no A03;
    public final Boolean A04;
    public final Boolean A05;
    public final CharSequence A06;
    public final CharSequence A07;
    public final CharSequence A08;
    public final String A09;

    public GLA(GRY gry) {
        this.A03 = gry.A03;
        this.A02 = gry.A02;
        this.A06 = gry.A06;
        this.A04 = gry.A04;
        this.A00 = gry.A00;
        this.A09 = gry.A09;
        this.A07 = gry.A07;
        this.A01 = gry.A01;
        CharSequence charSequence = gry.A08;
        ECF.A1Y(charSequence);
        this.A08 = charSequence;
        Boolean bool = gry.A05;
        this.A05 = bool;
        boolean zA1S = AnonymousClass001.A1S(this.A00);
        boolean zA1S2 = AnonymousClass001.A1S(this.A01);
        if (zA1S && zA1S2) {
            throw AnonymousClass001.A0P("Must only define icon and icon background color OR tile");
        }
        boolean zA1S3 = AnonymousClass001.A1S(bool);
        boolean z = this.A03 != null;
        if (zA1S3 && z) {
            throw AnonymousClass001.A0P("Must only define toggle switch OR accessory");
        }
    }

    public static GLA A00(GRY gry, UBW ubw) {
        gry.A02 = ubw;
        return new GLA(gry);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GLA) {
                GLA gla = (GLA) obj;
                if (!C24750yX.areEqual(this.A03, gla.A03) || !C24750yX.areEqual(this.A02, gla.A02) || !C24750yX.areEqual(this.A06, gla.A06) || !C24750yX.areEqual(this.A04, gla.A04) || this.A00 != gla.A00 || !C24750yX.areEqual(this.A09, gla.A09) || !C24750yX.areEqual(this.A07, gla.A07) || !C24750yX.areEqual(this.A01, gla.A01) || !C24750yX.areEqual(this.A08, gla.A08) || !C24750yX.areEqual(this.A05, gla.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A05, C2N6.A04(this.A08, C2N6.A04(this.A01, C2N6.A04(this.A07, C2N6.A04(this.A09, (C2N6.A04(this.A04, C2N6.A04(this.A06, C2N6.A04(this.A02, C2N6.A03(this.A03)))) * 31) + AbstractC165647oU.A08(this.A00))))));
    }
}
