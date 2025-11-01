package p000X;

/* renamed from: X.5I6 */
/* loaded from: classes4.dex */
public final class C5I6 {
    public Integer A00;
    public final String A01;
    public final String A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;

    public C5I6(Integer num, String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        C24750yX.A0G(str, 7);
        C24750yX.A0G(str2, 10);
        C24750yX.A0G(num, 17);
        this.A09 = z;
        this.A0B = z2;
        this.A0C = z3;
        this.A05 = z4;
        this.A0D = z5;
        this.A0A = z6;
        this.A02 = str;
        this.A07 = z7;
        this.A0F = z8;
        this.A01 = str2;
        this.A04 = z9;
        this.A0E = z10;
        this.A08 = z11;
        this.A06 = z12;
        this.A03 = z13;
        this.A00 = num;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("JsonConfiguration(encodeDefaults=");
        sbA0k.append(this.A09);
        sbA0k.append(", ignoreUnknownKeys=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isLenient=");
        sbA0k.append(this.A0C);
        sbA0k.append(", allowStructuredMapKeys=");
        sbA0k.append(this.A05);
        sbA0k.append(", prettyPrint=");
        sbA0k.append(this.A0D);
        sbA0k.append(", explicitNulls=");
        sbA0k.append(this.A0A);
        sbA0k.append(", prettyPrintIndent='");
        sbA0k.append(this.A02);
        sbA0k.append("', coerceInputValues=");
        sbA0k.append(this.A07);
        sbA0k.append(", useArrayPolymorphism=");
        sbA0k.append(this.A0F);
        sbA0k.append(", classDiscriminator='");
        sbA0k.append(this.A01);
        sbA0k.append("', allowSpecialFloatingPointValues=");
        sbA0k.append(this.A04);
        sbA0k.append(", useAlternativeNames=");
        sbA0k.append(this.A0E);
        sbA0k.append(", namingStrategy=");
        sbA0k.append((Object) null);
        sbA0k.append(", decodeEnumsCaseInsensitive=");
        sbA0k.append(this.A08);
        sbA0k.append(", allowTrailingComma=");
        sbA0k.append(this.A06);
        sbA0k.append(", allowComments=");
        sbA0k.append(this.A03);
        sbA0k.append(", classDiscriminatorMode=");
        switch (this.A00.intValue()) {
            case 1:
                str = "ALL_JSON_OBJECTS";
                break;
            case 2:
                str = "POLYMORPHIC";
                break;
            default:
                str = "NONE";
                break;
        }
        sbA0k.append(str);
        return C18P.A0o(sbA0k);
    }

    public C5I6() {
        this(C0RG.A0C, "    ", "type", false, false, false, false, false, true, false, false, false, true, false, false, false);
    }
}
