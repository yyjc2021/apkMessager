package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.DalvikConstants;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Alw */
/* loaded from: classes6.dex */
public final class C22456Alw extends C0JW {
    public C194979Hm A00;
    public BSk A01;
    public BSk A02;
    public C22381Akh A03;
    public C22454Alu A04;
    public BTM A05;
    public BTM A06;
    public BSa A07;
    public C23960BSx A08;
    public C23960BSx A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    public C22456Alw() {
        C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C22454Alu c22454Alu = new C22454Alu((String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C194979Hm c194979Hm = new C194979Hm(null, 3, 1, false, false);
        BSa bSa = new BSa(null, null, null, null, null, null, null, null, null, false);
        this.A0A = null;
        this.A0G = null;
        this.A0H = null;
        this.A0E = null;
        this.A0B = null;
        this.A06 = null;
        this.A05 = null;
        this.A0F = null;
        this.A0J = null;
        this.A03 = c22381Akh;
        this.A04 = c22454Alu;
        this.A09 = null;
        this.A08 = null;
        this.A00 = c194979Hm;
        A08(this, bSa);
        this.A02 = null;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static /* synthetic */ C22456Alw A00(C194979Hm c194979Hm, BSk bSk, C22381Akh c22381Akh, C22454Alu c22454Alu, BTM btm, BTM btm2, C22456Alw c22456Alw, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        C194979Hm c194979Hm2 = c194979Hm;
        C22454Alu c22454Alu2 = c22454Alu;
        C22381Akh c22381Akh2 = c22381Akh;
        BTM btm3 = btm;
        boolean z8 = z7;
        boolean z9 = z5;
        boolean z10 = z6;
        boolean z11 = z4;
        boolean z12 = z3;
        String str11 = str;
        String str12 = str2;
        String str13 = str3;
        String str14 = str4;
        String str15 = str5;
        BTM btm4 = btm2;
        boolean z13 = z;
        boolean z14 = z2;
        String str16 = str6;
        String str17 = str7;
        String str18 = str8;
        String str19 = str9;
        String str20 = str10;
        if ((i & 1) != 0) {
            str11 = c22456Alw.A0A;
        }
        if ((i & 2) != 0) {
            str12 = c22456Alw.A0G;
        }
        if ((i & 4) != 0) {
            str13 = c22456Alw.A0H;
        }
        if ((i & 8) != 0) {
            str14 = c22456Alw.A0E;
        }
        if ((i & 16) != 0) {
            str15 = c22456Alw.A0B;
        }
        if ((i & 32) != 0) {
            btm3 = c22456Alw.A06;
        }
        if ((i & 64) != 0) {
            btm4 = c22456Alw.A05;
        }
        if ((i & 128) != 0) {
            str16 = c22456Alw.A0F;
        }
        if ((i & 256) != 0) {
            str17 = c22456Alw.A0J;
        }
        if ((i & 512) != 0) {
            c22381Akh2 = c22456Alw.A03;
        }
        if ((i & 1024) != 0) {
            c22454Alu2 = c22456Alw.A04;
        }
        C23960BSx c23960BSx = c22456Alw.A09;
        C23960BSx c23960BSx2 = c22456Alw.A08;
        if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
            c194979Hm2 = c22456Alw.A00;
        }
        BSa bSa = c22456Alw.A07;
        if ((i & Constants.LOAD_RESULT_PGO) != 0) {
            z13 = c22456Alw.A0T;
        }
        if ((i & 65536) != 0) {
            str18 = c22456Alw.A0C;
        }
        if ((i & 131072) != 0) {
            str19 = c22456Alw.A0I;
        }
        if ((i & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            str20 = c22456Alw.A0D;
        }
        if ((i & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0) {
            z14 = c22456Alw.A0M;
        }
        boolean z15 = c22456Alw.A0O;
        if ((i & 2097152) != 0) {
            z12 = c22456Alw.A0K;
        }
        boolean z16 = c22456Alw.A0L;
        if ((i & DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE) != 0) {
            z11 = c22456Alw.A0W;
        }
        boolean z17 = c22456Alw.A0V;
        boolean z18 = c22456Alw.A0U;
        if ((i & 67108864) != 0) {
            z9 = c22456Alw.A0N;
        }
        boolean z19 = c22456Alw.A0Q;
        if ((i & 268435456) != 0) {
            z10 = c22456Alw.A0S;
        }
        boolean z20 = c22456Alw.A0P;
        if ((i & Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING) != 0) {
            z8 = c22456Alw.A0R;
        }
        BSk bSk2 = c22456Alw.A02;
        if ((i2 & 1) != 0) {
            bSk = c22456Alw.A01;
        }
        AbstractC93744aC.A1L(c22381Akh2, 9, c22454Alu2);
        AbstractC22360AkL.A1R(c194979Hm2, bSa);
        C22456Alw c22456Alw2 = new C22456Alw();
        c22456Alw2.A0A = str11;
        c22456Alw2.A0G = str12;
        c22456Alw2.A0H = str13;
        c22456Alw2.A0E = str14;
        c22456Alw2.A0B = str15;
        c22456Alw2.A06 = btm3;
        c22456Alw2.A05 = btm4;
        c22456Alw2.A0F = str16;
        c22456Alw2.A0J = str17;
        c22456Alw2.A03 = c22381Akh2;
        c22456Alw2.A04 = c22454Alu2;
        c22456Alw2.A09 = c23960BSx;
        c22456Alw2.A08 = c23960BSx2;
        c22456Alw2.A00 = c194979Hm2;
        c22456Alw2.A07 = bSa;
        c22456Alw2.A0T = z13;
        c22456Alw2.A0C = str18;
        c22456Alw2.A0I = str19;
        c22456Alw2.A0D = str20;
        c22456Alw2.A0M = z14;
        c22456Alw2.A0O = z15;
        c22456Alw2.A0K = z12;
        c22456Alw2.A0L = z16;
        c22456Alw2.A0W = z11;
        c22456Alw2.A0V = z17;
        c22456Alw2.A0U = z18;
        c22456Alw2.A0N = z9;
        c22456Alw2.A0Q = z19;
        c22456Alw2.A0S = z10;
        c22456Alw2.A0P = z20;
        c22456Alw2.A0R = z8;
        c22456Alw2.A02 = bSk2;
        c22456Alw2.A01 = bSk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22456Alw2;
    }

    public static void A08(C22456Alw c22456Alw, BSa bSa) {
        c22456Alw.A07 = bSa;
        c22456Alw.A0T = false;
        c22456Alw.A0C = null;
        c22456Alw.A0I = null;
        c22456Alw.A0D = null;
        c22456Alw.A0M = false;
        c22456Alw.A0O = false;
        c22456Alw.A0K = false;
        c22456Alw.A0L = false;
        c22456Alw.A0W = false;
        c22456Alw.A0V = false;
        c22456Alw.A0U = false;
        c22456Alw.A0N = false;
        c22456Alw.A0Q = false;
        c22456Alw.A0S = false;
        c22456Alw.A0P = true;
        c22456Alw.A0R = true;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22456Alw) {
                C22456Alw c22456Alw = (C22456Alw) obj;
                if (!C24750yX.areEqual(this.A0A, c22456Alw.A0A) || !C24750yX.areEqual(this.A0G, c22456Alw.A0G) || !C24750yX.areEqual(this.A0H, c22456Alw.A0H) || !C24750yX.areEqual(this.A0E, c22456Alw.A0E) || !C24750yX.areEqual(this.A0B, c22456Alw.A0B) || !C24750yX.areEqual(this.A06, c22456Alw.A06) || !C24750yX.areEqual(this.A05, c22456Alw.A05) || !C24750yX.areEqual(this.A0F, c22456Alw.A0F) || !C24750yX.areEqual(this.A0J, c22456Alw.A0J) || !C24750yX.areEqual(this.A03, c22456Alw.A03) || !C24750yX.areEqual(this.A04, c22456Alw.A04) || !C24750yX.areEqual(this.A09, c22456Alw.A09) || !C24750yX.areEqual(this.A08, c22456Alw.A08) || !C24750yX.areEqual(this.A00, c22456Alw.A00) || !C24750yX.areEqual(this.A07, c22456Alw.A07) || this.A0T != c22456Alw.A0T || !C24750yX.areEqual(this.A0C, c22456Alw.A0C) || !C24750yX.areEqual(this.A0I, c22456Alw.A0I) || !C24750yX.areEqual(this.A0D, c22456Alw.A0D) || this.A0M != c22456Alw.A0M || this.A0O != c22456Alw.A0O || this.A0K != c22456Alw.A0K || this.A0L != c22456Alw.A0L || this.A0W != c22456Alw.A0W || this.A0V != c22456Alw.A0V || this.A0U != c22456Alw.A0U || this.A0N != c22456Alw.A0N || this.A0Q != c22456Alw.A0Q || this.A0S != c22456Alw.A0S || this.A0P != c22456Alw.A0P || this.A0R != c22456Alw.A0R || !C24750yX.areEqual(this.A02, c22456Alw.A02) || !C24750yX.areEqual(this.A01, c22456Alw.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((((((AbstractC56782gY.A01(AnonymousClass002.A03(this.A07, AnonymousClass002.A03(this.A00, (((AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, ((((((((((((((((C18P.A05(this.A0A) * 31) + C18P.A05(this.A0G)) * 31) + C18P.A05(this.A0H)) * 31) + C18P.A05(this.A0E)) * 31) + C18P.A05(this.A0B)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + C18P.A05(this.A0F)) * 31) + C18P.A05(this.A0J)) * 31)) + AnonymousClass001.A00(this.A09)) * 31) + AnonymousClass001.A00(this.A08)) * 31)), this.A0T) + C18P.A05(this.A0C)) * 31) + C18P.A05(this.A0I)) * 31) + C18P.A05(this.A0D)) * 31, this.A0M), this.A0O), this.A0K), this.A0L), this.A0W), this.A0V), this.A0U), this.A0N), this.A0Q), this.A0S), this.A0P), this.A0R) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }
}
