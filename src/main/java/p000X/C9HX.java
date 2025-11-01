package p000X;

import com.facebook.stickers.model.Sticker;

/* renamed from: X.9HX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9HX extends C0JW {
    public final int A00;
    public final long A01;
    public final Sticker A02;
    public final EnumC78663l7 A03;
    public final C9YZ A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;

    public C9HX(Sticker sticker, EnumC78663l7 enumC78663l7, C9YZ c9yz, Long l, String str, String str2, String str3, String str4, String str5, String str6, int i, long j) {
        C18O.A1M(str, 2, c9yz);
        this.A01 = j;
        this.A0B = str;
        this.A00 = i;
        this.A04 = c9yz;
        this.A0A = str2;
        this.A09 = str3;
        this.A08 = str4;
        this.A06 = str5;
        this.A02 = sticker;
        this.A05 = l;
        this.A03 = enumC78663l7;
        this.A07 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HX) {
                C9HX c9hx = (C9HX) obj;
                if (this.A01 != c9hx.A01 || !C24750yX.areEqual(this.A0B, c9hx.A0B) || this.A00 != c9hx.A00 || this.A04 != c9hx.A04 || !C24750yX.areEqual(this.A0A, c9hx.A0A) || !C24750yX.areEqual(this.A09, c9hx.A09) || !C24750yX.areEqual(this.A08, c9hx.A08) || !C24750yX.areEqual(this.A06, c9hx.A06) || !C24750yX.areEqual(this.A02, c9hx.A02) || !C24750yX.areEqual(this.A05, c9hx.A05) || this.A03 != c9hx.A03 || !C24750yX.areEqual(this.A07, c9hx.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((AnonymousClass002.A03(this.A04, (AnonymousClass001.A04(this.A0B, C18O.A00(this.A01) * 31) + this.A00) * 31) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A06)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A04(this.A07);
    }
}
