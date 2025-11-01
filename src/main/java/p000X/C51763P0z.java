package p000X;

import java.util.Map;

/* renamed from: X.P0z, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51763P0z extends C0JW {
    public Integer A00;
    public Integer A01;
    public Long A02;
    public Long A03;
    public Long A04;
    public Long A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public Map A0C;
    public boolean A0D;
    public boolean A0E;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C51763P0z) {
                C51763P0z c51763P0z = (C51763P0z) obj;
                if (this.A0E != c51763P0z.A0E || !C24750yX.areEqual(this.A03, c51763P0z.A03) || !C24750yX.areEqual(this.A0C, c51763P0z.A0C) || !C24750yX.areEqual(this.A00, c51763P0z.A00) || !C24750yX.areEqual(this.A06, c51763P0z.A06) || !C24750yX.areEqual(this.A0B, c51763P0z.A0B) || !C24750yX.areEqual(this.A08, c51763P0z.A08) || !C24750yX.areEqual(this.A04, c51763P0z.A04) || !C24750yX.areEqual(this.A0A, c51763P0z.A0A) || !C24750yX.areEqual(this.A05, c51763P0z.A05) || !C24750yX.areEqual(this.A09, c51763P0z.A09) || !C24750yX.areEqual(this.A02, c51763P0z.A02) || this.A0D != c51763P0z.A0D || !C24750yX.areEqual(this.A01, c51763P0z.A01) || !C24750yX.areEqual(this.A07, c51763P0z.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(((((((((((((((((((((((AbstractC56782gY.A02(this.A0E) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + C18P.A05(this.A0A)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A02)) * 31, this.A0D) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A04(this.A07);
    }
}
