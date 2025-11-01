package p000X;

import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.List;
import java.util.Map;

/* renamed from: X.8xx */
/* loaded from: classes5.dex */
public final class C190438xx extends C0JW {
    public final float A00;
    public final int A01;
    public final int A02;
    public final C1287664v A03;
    public final AnonymousClass834 A04;
    public final AnonymousClass834 A05;
    public final Photo A06;
    public final C1282862g A07;
    public final C9HD A08;
    public final EnumC190568yD A09;
    public final C28u A0A;
    public final EnumC49622Gn A0B;
    public final Boolean A0C;
    public final Integer A0D;
    public final Integer A0E;
    public final Integer A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final List A0N;
    public final List A0O;
    public final Map A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;

    public C190438xx(C1287664v c1287664v, AnonymousClass834 anonymousClass834, AnonymousClass834 anonymousClass8342, Photo photo, C1282862g c1282862g, C9HD c9hd, EnumC190568yD enumC190568yD, C28u c28u, EnumC49622Gn enumC49622Gn, Boolean bool, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, List list2, Map map, float f, int i, int i2, boolean z, boolean z2, boolean z3) {
        AbstractC165617oR.A1V(str, 1, list);
        C24750yX.A0G(list2, 25);
        C24750yX.A0G(enumC190568yD, 26);
        this.A0K = str;
        this.A0I = str2;
        this.A0C = bool;
        this.A0M = str3;
        this.A0L = str4;
        this.A0G = str5;
        this.A02 = i;
        this.A0J = str6;
        this.A08 = c9hd;
        this.A0D = num;
        this.A0N = list;
        this.A01 = i2;
        this.A0H = str7;
        this.A04 = anonymousClass834;
        this.A05 = anonymousClass8342;
        this.A0R = z;
        this.A0S = z2;
        this.A0Q = z3;
        this.A0F = num2;
        this.A00 = f;
        this.A03 = c1287664v;
        this.A0A = c28u;
        this.A0B = enumC49622Gn;
        this.A0E = num3;
        this.A0O = list2;
        this.A09 = enumC190568yD;
        this.A0P = map;
        this.A07 = c1282862g;
        this.A06 = photo;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C190438xx) {
                C190438xx c190438xx = (C190438xx) obj;
                if (!C24750yX.areEqual(this.A0K, c190438xx.A0K) || !C24750yX.areEqual(this.A0I, c190438xx.A0I) || !C24750yX.areEqual(this.A0C, c190438xx.A0C) || !C24750yX.areEqual(this.A0M, c190438xx.A0M) || !C24750yX.areEqual(this.A0L, c190438xx.A0L) || !C24750yX.areEqual(this.A0G, c190438xx.A0G) || this.A02 != c190438xx.A02 || !C24750yX.areEqual(this.A0J, c190438xx.A0J) || !C24750yX.areEqual(this.A08, c190438xx.A08) || !C24750yX.areEqual(this.A0D, c190438xx.A0D) || !C24750yX.areEqual(this.A0N, c190438xx.A0N) || this.A01 != c190438xx.A01 || !C24750yX.areEqual(this.A0H, c190438xx.A0H) || !C24750yX.areEqual(this.A04, c190438xx.A04) || !C24750yX.areEqual(this.A05, c190438xx.A05) || this.A0R != c190438xx.A0R || this.A0S != c190438xx.A0S || this.A0Q != c190438xx.A0Q || this.A0F != c190438xx.A0F || Float.compare(this.A00, c190438xx.A00) != 0 || !C24750yX.areEqual(this.A03, c190438xx.A03) || this.A0A != c190438xx.A0A || this.A0B != c190438xx.A0B || !C24750yX.areEqual(this.A0E, c190438xx.A0E) || !C24750yX.areEqual(this.A0O, c190438xx.A0O) || this.A09 != c190438xx.A09 || !C24750yX.areEqual(this.A0P, c190438xx.A0P) || !C24750yX.areEqual(this.A07, c190438xx.A07) || !C24750yX.areEqual(this.A06, c190438xx.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode;
        int iA01 = AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((((AnonymousClass002.A03(this.A0N, (((((((((((((((((AbstractC93734aB.A03(this.A0K) + C18P.A05(this.A0I)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + C18P.A05(this.A0M)) * 31) + C18P.A05(this.A0L)) * 31) + C18P.A05(this.A0G)) * 31) + this.A02) * 31) + C18P.A05(this.A0J)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + AnonymousClass001.A00(this.A0D)) * 31) + this.A01) * 31) + C18P.A05(this.A0H)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A05)) * 31, this.A0R), this.A0S), this.A0Q);
        Integer num = this.A0F;
        if (num == null) {
            iHashCode = 0;
        } else {
            int iIntValue = num.intValue();
            iHashCode = (1 != iIntValue ? "LOADING" : "ERROR").hashCode() + iIntValue;
        }
        return ((((((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A0O, (AnonymousClass002.A03(this.A0B, AnonymousClass002.A03(this.A0A, (C18N.A01((iA01 + iHashCode) * 31, this.A00) + AnonymousClass001.A00(this.A03)) * 31)) + AnonymousClass001.A00(this.A0E)) * 31)) + AnonymousClass001.A00(this.A0P)) * 31) + AbstractC56782gY.A00()) * 31 * 31) + AnonymousClass001.A00(this.A07)) * 31) + AbstractC93734aB.A02(this.A06);
    }
}
