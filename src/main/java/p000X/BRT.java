package p000X;

/* loaded from: classes6.dex */
public final class BRT extends C0JW {
    public final int A00;
    public final C2ON A01;
    public final Boolean A02;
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
    public final boolean A0F;

    public BRT(C2ON c2on, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, boolean z) {
        C24750yX.A0G(c2on, 15);
        this.A0B = str;
        this.A0C = str2;
        this.A06 = str3;
        this.A0D = str4;
        this.A0A = str5;
        this.A03 = str6;
        this.A09 = str7;
        this.A04 = str8;
        this.A05 = str9;
        this.A08 = str10;
        this.A02 = bool;
        this.A07 = str11;
        this.A00 = i;
        this.A0E = str12;
        this.A01 = c2on;
        this.A0F = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRT) {
                BRT brt = (BRT) obj;
                if (!C24750yX.areEqual(this.A0B, brt.A0B) || !C24750yX.areEqual(this.A0C, brt.A0C) || !C24750yX.areEqual(this.A06, brt.A06) || !C24750yX.areEqual(this.A0D, brt.A0D) || !C24750yX.areEqual(this.A0A, brt.A0A) || !C24750yX.areEqual(this.A03, brt.A03) || !C24750yX.areEqual(this.A09, brt.A09) || !C24750yX.areEqual(this.A04, brt.A04) || !C24750yX.areEqual(this.A05, brt.A05) || !C24750yX.areEqual(this.A08, brt.A08) || !C24750yX.areEqual(this.A02, brt.A02) || !C24750yX.areEqual(this.A07, brt.A07) || this.A00 != brt.A00 || !C24750yX.areEqual(this.A0E, brt.A0E) || this.A01 != brt.A01 || this.A0F != brt.A0F) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A01, (((((((((((((((((((((((((AbstractC93734aB.A03(this.A0B) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A0D)) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A07)) * 31) + this.A00) * 31) + AbstractC93734aB.A04(this.A0E)) * 31), this.A0F);
    }
}
