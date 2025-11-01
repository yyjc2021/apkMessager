package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.Map;

/* renamed from: X.BRb */
/* loaded from: classes6.dex */
public final class C23924BRb extends C0JW {
    public final int A00;
    public final int A01;
    public final Uri A02;
    public final Uri A03;
    public final Uri A04;
    public final Uri A05;
    public final Uri A06;
    public final EnumC25983CMd A07;
    public final EnumC25989CMj A08;
    public final EnumC25990CMk A09;
    public final BTM A0A;
    public final ThreadKey A0B;
    public final Integer A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final List A0S;
    public final List A0T;
    public final Map A0U;
    public final C03R A0V;
    public final C03R A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;

    public C23924BRb(Uri uri, Uri uri2, Uri uri3, Uri uri4, Uri uri5, EnumC25983CMd enumC25983CMd, EnumC25989CMj enumC25989CMj, EnumC25990CMk enumC25990CMk, BTM btm, ThreadKey threadKey, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, List list, List list2, Map map, C03R c03r, C03R c03r2, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C24750yX.A0G(str3, 7);
        this.A0B = threadKey;
        this.A0I = str;
        this.A0D = str2;
        this.A05 = uri;
        this.A03 = uri2;
        this.A02 = uri3;
        this.A0H = str3;
        this.A0K = str4;
        this.A01 = i;
        this.A0d = z;
        this.A0Z = z2;
        this.A0A = btm;
        this.A0L = str5;
        this.A08 = enumC25989CMj;
        this.A0E = str6;
        this.A0J = str7;
        this.A0P = str8;
        this.A0Q = str9;
        this.A0R = str10;
        this.A0F = str11;
        this.A0G = str12;
        this.A0M = str13;
        this.A0N = str14;
        this.A0O = str15;
        this.A0f = z3;
        this.A0e = z4;
        this.A0T = list;
        this.A00 = i2;
        this.A0S = list2;
        this.A0U = map;
        this.A09 = enumC25990CMk;
        this.A07 = enumC25983CMd;
        this.A0a = z5;
        this.A0b = z6;
        this.A06 = uri4;
        this.A04 = uri5;
        this.A0W = c03r;
        this.A0V = c03r2;
        this.A0C = num;
        this.A0Y = z7;
        this.A0c = z8;
        this.A0X = z9;
    }

    public final boolean A00() {
        return (this.A02 == null || this.A03 == null) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23924BRb) {
                C23924BRb c23924BRb = (C23924BRb) obj;
                if (!C24750yX.areEqual(this.A0B, c23924BRb.A0B) || !C24750yX.areEqual(this.A0I, c23924BRb.A0I) || !C24750yX.areEqual(this.A0D, c23924BRb.A0D) || !C24750yX.areEqual(this.A05, c23924BRb.A05) || !C24750yX.areEqual(this.A03, c23924BRb.A03) || !C24750yX.areEqual(this.A02, c23924BRb.A02) || !C24750yX.areEqual(this.A0H, c23924BRb.A0H) || !C24750yX.areEqual(this.A0K, c23924BRb.A0K) || this.A01 != c23924BRb.A01 || this.A0d != c23924BRb.A0d || this.A0Z != c23924BRb.A0Z || !C24750yX.areEqual(this.A0A, c23924BRb.A0A) || !C24750yX.areEqual(this.A0L, c23924BRb.A0L) || this.A08 != c23924BRb.A08 || !C24750yX.areEqual(this.A0E, c23924BRb.A0E) || !C24750yX.areEqual(this.A0J, c23924BRb.A0J) || !C24750yX.areEqual(this.A0P, c23924BRb.A0P) || !C24750yX.areEqual(this.A0Q, c23924BRb.A0Q) || !C24750yX.areEqual(this.A0R, c23924BRb.A0R) || !C24750yX.areEqual(this.A0F, c23924BRb.A0F) || !C24750yX.areEqual(this.A0G, c23924BRb.A0G) || !C24750yX.areEqual(this.A0M, c23924BRb.A0M) || !C24750yX.areEqual(this.A0N, c23924BRb.A0N) || !C24750yX.areEqual(this.A0O, c23924BRb.A0O) || this.A0f != c23924BRb.A0f || this.A0e != c23924BRb.A0e || !C24750yX.areEqual(this.A0T, c23924BRb.A0T) || this.A00 != c23924BRb.A00 || !C24750yX.areEqual(this.A0S, c23924BRb.A0S) || !C24750yX.areEqual(this.A0U, c23924BRb.A0U) || this.A09 != c23924BRb.A09 || this.A07 != c23924BRb.A07 || this.A0a != c23924BRb.A0a || this.A0b != c23924BRb.A0b || !C24750yX.areEqual(this.A06, c23924BRb.A06) || !C24750yX.areEqual(this.A04, c23924BRb.A04) || !C24750yX.areEqual(this.A0W, c23924BRb.A0W) || !C24750yX.areEqual(this.A0V, c23924BRb.A0V) || !C24750yX.areEqual(this.A0C, c23924BRb.A0C) || this.A0Y != c23924BRb.A0Y || this.A0c != c23924BRb.A0c || this.A0X != c23924BRb.A0X) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass002.A03(this.A0U, AnonymousClass002.A03(this.A0S, (AnonymousClass002.A03(this.A0T, AbstractC56782gY.A01(AbstractC56782gY.A01((((((((((((((((((((((((AnonymousClass002.A03(this.A0A, AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass001.A04(this.A0H, (((((((((C18N.A06(this.A0B) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + C18P.A05(this.A0K)) * 31) + this.A01) * 31, this.A0d), this.A0Z)) + C18P.A05(this.A0L)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0P)) * 31) + C18P.A05(this.A0Q)) * 31) + C18P.A05(this.A0R)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0M)) * 31) + C18P.A05(this.A0N)) * 31) + C18P.A05(this.A0O)) * 31, this.A0f), this.A0e)) + this.A00) * 31)) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A07)) * 31, this.A0a), this.A0b) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A0W)) * 31) + AnonymousClass001.A00(this.A0V)) * 31) + AbstractC93734aB.A02(this.A0C)) * 31, this.A0Y), this.A0c), this.A0X);
    }
}
