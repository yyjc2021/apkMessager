package p000X;

import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.7JN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7JN extends C0JW {
    public final Uri A00;
    public final Uri A01;
    public final Integer A02;
    public final Integer A03;
    public final Integer A04;
    public final Integer A05;
    public final Integer A06;
    public final Integer A07;
    public final Integer A08;
    public final Integer A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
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
    public final List A0O;
    public final boolean A0P;
    public final byte[] A0Q;
    public final byte[] A0R;

    public C7JN(Uri uri, Uri uri2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, List list, byte[] bArr, byte[] bArr2, boolean z) {
        this.A0I = str;
        this.A0M = str2;
        this.A0F = str3;
        this.A0E = str4;
        this.A0H = str5;
        this.A0K = str6;
        this.A0B = str7;
        this.A0G = str8;
        this.A0J = str9;
        this.A0D = str10;
        this.A0C = str11;
        this.A02 = num;
        this.A0N = str12;
        this.A08 = num2;
        this.A09 = num3;
        this.A0A = str13;
        this.A0O = list;
        this.A00 = uri;
        this.A01 = uri2;
        this.A0L = str14;
        this.A0R = bArr;
        this.A0Q = bArr2;
        this.A07 = num4;
        this.A06 = num5;
        this.A05 = num6;
        this.A04 = num7;
        this.A0P = z;
        this.A03 = num8;
    }

    public boolean equals(Object obj) {
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        if (this != obj) {
            if (obj instanceof C7JN) {
                C7JN c7jn = (C7JN) obj;
                if (C24750yX.areEqual(this.A0I, c7jn.A0I) && C24750yX.areEqual(this.A0M, c7jn.A0M) && C24750yX.areEqual(this.A0F, c7jn.A0F) && C24750yX.areEqual(this.A0E, c7jn.A0E) && C24750yX.areEqual(this.A0H, c7jn.A0H) && C24750yX.areEqual(this.A0K, c7jn.A0K) && C24750yX.areEqual(this.A0B, c7jn.A0B) && C24750yX.areEqual(this.A0G, c7jn.A0G) && C24750yX.areEqual(this.A0J, c7jn.A0J) && C24750yX.areEqual(this.A0D, c7jn.A0D) && C24750yX.areEqual(this.A0C, c7jn.A0C) && C24750yX.areEqual(this.A02, c7jn.A02) && C24750yX.areEqual(this.A0N, c7jn.A0N) && C24750yX.areEqual(this.A08, c7jn.A08) && C24750yX.areEqual(this.A09, c7jn.A09) && C24750yX.areEqual(this.A0A, c7jn.A0A) && C24750yX.areEqual(this.A0O, c7jn.A0O) && (((uri = this.A00) == (uri2 = c7jn.A00) || (uri != null && uri2 != null && uri.compareTo(uri2) == 0)) && (((uri3 = this.A01) == (uri4 = c7jn.A01) || (uri3 != null && uri4 != null && uri3.compareTo(uri4) == 0)) && C24750yX.areEqual(this.A0L, c7jn.A0L)))) {
                    byte[] bArr = this.A0R;
                    byte[] bArr2 = c7jn.A0R;
                    if (bArr != null ? !(bArr2 == null || !Arrays.equals(bArr, bArr2)) : bArr2 == null) {
                        byte[] bArr3 = this.A0Q;
                        byte[] bArr4 = c7jn.A0Q;
                        if (bArr3 != null ? !(bArr4 == null || !Arrays.equals(bArr3, bArr4)) : bArr4 == null) {
                            if (!C24750yX.areEqual(this.A07, c7jn.A07) || !C24750yX.areEqual(this.A06, c7jn.A06) || !C24750yX.areEqual(this.A05, c7jn.A05) || !C24750yX.areEqual(this.A04, c7jn.A04) || this.A0P != c7jn.A0P || this.A03 != c7jn.A03) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA03 = (((((((((((((((AnonymousClass002.A03(this.A0O, (((((((((((((((((((((((((((((AbstractC93734aB.A03(this.A0I) + C18P.A06(this.A0M)) * 31) + C18P.A06(this.A0F)) * 31) + C18P.A06(this.A0E)) * 31) + C18P.A06(this.A0H)) * 31) + C18P.A06(this.A0K)) * 31) + C18P.A06(this.A0B)) * 31) + C18P.A06(this.A0G)) * 31) + C18P.A06(this.A0J)) * 31) + C18P.A06(this.A0D)) * 31) + C18P.A06(this.A0C)) * 31) + AnonymousClass001.A03(this.A02)) * 31) + C18P.A06(this.A0N)) * 31) + AnonymousClass001.A03(this.A08)) * 31) + AnonymousClass001.A03(this.A09)) * 31) + C18P.A06(this.A0A)) * 31) + AnonymousClass001.A03(this.A00)) * 31) + AnonymousClass001.A03(this.A01)) * 31) + C18P.A06(this.A0L)) * 31) + Arrays.hashCode(this.A0R)) * 31) + Arrays.hashCode(this.A0Q)) * 31) + AnonymousClass001.A03(this.A07)) * 31) + AnonymousClass001.A03(this.A06)) * 31) + AnonymousClass001.A03(this.A05)) * 31;
        Integer num = this.A04;
        int iA01 = AbstractC56782gY.A01((iA03 + (num != null ? num.hashCode() : 0)) * 31, this.A0P);
        int iIntValue = this.A03.intValue();
        switch (iIntValue) {
            case 1:
                str = "USE_DATA_DIALTONE";
                break;
            case 2:
                str = "LOADING_PAGE";
                break;
            default:
                str = "EXTERNAL_LINK_PAGE";
                break;
        }
        return iA01 + str.hashCode() + iIntValue;
    }
}
