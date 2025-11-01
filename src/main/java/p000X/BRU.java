package p000X;

import android.net.Uri;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class BRU extends C0JW {
    public final int A00;
    public final Uri A01;
    public final EnumC25983CMd A02;
    public final EnumC25989CMj A03;
    public final EnumC25990CMk A04;
    public final BTM A05;
    public final E6D A06;
    public final ThreadKey A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final List A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final int A0J;
    public final Uri A0K;
    public final Uri A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final String A0P;
    public final String A0Q;
    public final String A0R;
    public final String A0S;
    public final Map A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;

    public BRU(Uri uri, Uri uri2, Uri uri3, EnumC25983CMd enumC25983CMd, EnumC25989CMj enumC25989CMj, EnumC25990CMk enumC25990CMk, BTM btm, E6D e6d, ThreadKey threadKey, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, List list, Map map, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        AbstractC93744aC.A1L(str3, 5, btm);
        C24750yX.A0G(list, 27);
        C24750yX.A0G(map, 29);
        this.A07 = threadKey;
        this.A0B = str;
        this.A08 = str2;
        this.A01 = uri;
        this.A0A = str3;
        this.A0D = str4;
        this.A0J = i;
        this.A0U = z;
        this.A0H = z2;
        this.A05 = btm;
        this.A0E = str5;
        this.A03 = enumC25989CMj;
        this.A09 = str6;
        this.A0C = str7;
        this.A0L = uri2;
        this.A0K = uri3;
        this.A0Q = str8;
        this.A0R = str9;
        this.A0S = str10;
        this.A0M = str11;
        this.A0N = str12;
        this.A0O = str13;
        this.A0P = str14;
        this.A06 = e6d;
        this.A0W = z3;
        this.A0V = z4;
        this.A0F = list;
        this.A00 = i2;
        this.A0T = map;
        this.A04 = enumC25990CMk;
        this.A02 = enumC25983CMd;
        this.A0I = z5;
        this.A0G = z6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRU) {
                BRU bru = (BRU) obj;
                if (!C24750yX.areEqual(this.A07, bru.A07) || !C24750yX.areEqual(this.A0B, bru.A0B) || !C24750yX.areEqual(this.A08, bru.A08) || !C24750yX.areEqual(this.A01, bru.A01) || !C24750yX.areEqual(this.A0A, bru.A0A) || !C24750yX.areEqual(this.A0D, bru.A0D) || this.A0J != bru.A0J || this.A0U != bru.A0U || this.A0H != bru.A0H || !C24750yX.areEqual(this.A05, bru.A05) || !C24750yX.areEqual(this.A0E, bru.A0E) || this.A03 != bru.A03 || !C24750yX.areEqual(this.A09, bru.A09) || !C24750yX.areEqual(this.A0C, bru.A0C) || !C24750yX.areEqual(this.A0L, bru.A0L) || !C24750yX.areEqual(this.A0K, bru.A0K) || !C24750yX.areEqual(this.A0Q, bru.A0Q) || !C24750yX.areEqual(this.A0R, bru.A0R) || !C24750yX.areEqual(this.A0S, bru.A0S) || !C24750yX.areEqual(this.A0M, bru.A0M) || !C24750yX.areEqual(this.A0N, bru.A0N) || !C24750yX.areEqual(this.A0O, bru.A0O) || !C24750yX.areEqual(this.A0P, bru.A0P) || !C24750yX.areEqual(this.A06, bru.A06) || this.A0W != bru.A0W || this.A0V != bru.A0V || !C24750yX.areEqual(this.A0F, bru.A0F) || this.A00 != bru.A00 || !C24750yX.areEqual(this.A0T, bru.A0T) || this.A04 != bru.A04 || this.A02 != bru.A02 || this.A0I != bru.A0I || this.A0G != bru.A0G) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01((((AnonymousClass002.A03(this.A0T, (AnonymousClass002.A03(this.A0F, AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A06, (((((((((((((((((((((((((AnonymousClass002.A03(this.A05, AbstractC56782gY.A01(AbstractC56782gY.A01((((AnonymousClass001.A04(this.A0A, ((((((AnonymousClass001.A00(this.A07) * 31) + C18P.A05(this.A0B)) * 31) + C18P.A05(this.A08)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A0D)) * 31) + this.A0J) * 31, this.A0U), this.A0H)) + C18P.A05(this.A0E)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A0C)) * 31) + AnonymousClass001.A00(this.A0L)) * 31) + AnonymousClass001.A00(this.A0K)) * 31) + C18P.A05(this.A0Q)) * 31) + C18P.A05(this.A0R)) * 31) + C18P.A05(this.A0S)) * 31) + C18P.A05(this.A0M)) * 31) + C18P.A05(this.A0N)) * 31) + C18P.A05(this.A0O)) * 31) + C18P.A05(this.A0P)) * 31), this.A0W), this.A0V)) + this.A00) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A02)) * 31, this.A0I), this.A0G);
    }
}
