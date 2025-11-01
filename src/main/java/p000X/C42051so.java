package p000X;

import android.util.SparseArray;
import android.view.ViewOutlineProvider;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42051so implements C4BZ {
    public float A01;
    public float A02;
    public float A03;
    public float A05;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public long A0H;
    public SparseArray A0I;
    public ViewOutlineProvider A0J;
    public C89744Gn A0K;
    public C89744Gn A0L;
    public C89744Gn A0M;
    public C89744Gn A0N;
    public C89744Gn A0O;
    public C89744Gn A0P;
    public C89744Gn A0Q;
    public C89744Gn A0R;
    public C89744Gn A0S;
    public C89744Gn A0T;
    public C89744Gn A0U;
    public C89744Gn A0V;
    public C89744Gn A0W;
    public C89744Gn A0X;
    public C89744Gn A0Y;
    public C89744Gn A0Z;
    public CTA A0a;
    public C3CO A0b;
    public C70173Jq A0c;
    public CharSequence A0d;
    public CharSequence A0e;
    public CharSequence A0f;
    public CharSequence A0g;
    public CharSequence A0h;
    public Integer A0i;
    public Long A0j;
    public Object A0k;
    public Object A0l;
    public String A0m;
    public String A0n;
    public String A0o;
    public boolean A0q;
    public int A08 = -1;
    public int A06 = -16777216;
    public int A07 = -16777216;
    public boolean A0p = true;
    public float A04 = 1.0f;
    public float A00 = 1.0f;

    @NeverInline
    public static void A00(C42051so c42051so, long j) {
        c42051so.A0H |= j;
    }

    public final void A01(C42051so c42051so) {
        if ((this.A0H & 8) != 0) {
            C89744Gn c89744Gn = this.A0K;
            c42051so.A0H |= 8;
            c42051so.A0K = c89744Gn;
        }
        if ((this.A0H & 16) != 0) {
            C89744Gn c89744Gn2 = this.A0O;
            c42051so.A0H |= 16;
            c42051so.A0O = c89744Gn2;
        }
        if ((this.A0H & 131072) != 0) {
            C89744Gn c89744Gn3 = this.A0M;
            A00(c42051so, 131072L);
            c42051so.A0M = c89744Gn3;
        }
        if ((this.A0H & 32) != 0) {
            C89744Gn c89744Gn4 = this.A0Z;
            c42051so.A0H |= 32;
            c42051so.A0Z = c89744Gn4;
        }
        if ((this.A0H & 262144) != 0) {
            C89744Gn c89744Gn5 = this.A0N;
            c42051so.A0H |= 262144;
            c42051so.A0N = c89744Gn5;
        }
        if ((this.A0H & 4194304) != 0) {
            String str = this.A0m;
            c42051so.A0H |= 4194304;
            c42051so.A0m = str;
        }
        if ((this.A0H & 16777216) != 0) {
            CharSequence charSequence = this.A0e;
            A00(c42051so, 16777216L);
            c42051so.A0e = charSequence;
        }
        if ((this.A0H & 64) != 0) {
            C89744Gn c89744Gn6 = this.A0L;
            A00(c42051so, 64L);
            c42051so.A0L = c89744Gn6;
        }
        if ((this.A0H & 128) != 0) {
            C89744Gn c89744Gn7 = this.A0P;
            A00(c42051so, 128L);
            c42051so.A0P = c89744Gn7;
        }
        if ((this.A0H & 256) != 0) {
            C89744Gn c89744Gn8 = this.A0Q;
            c42051so.A0H |= 256;
            c42051so.A0Q = c89744Gn8;
        }
        if ((this.A0H & 512) != 0) {
            C89744Gn c89744Gn9 = this.A0S;
            A00(c42051so, 512L);
            c42051so.A0S = c89744Gn9;
        }
        if ((this.A0H & 536870912) != 0) {
            C89744Gn c89744Gn10 = this.A0T;
            A00(c42051so, 536870912L);
            c42051so.A0T = c89744Gn10;
        }
        if ((this.A0H & 2147483648L) != 0) {
            C89744Gn c89744Gn11 = this.A0V;
            A00(c42051so, 2147483648L);
            c42051so.A0V = c89744Gn11;
        }
        if ((this.A0H & 4294967296L) != 0) {
            C89744Gn c89744Gn12 = this.A0R;
            A00(c42051so, 4294967296L);
            c42051so.A0R = c89744Gn12;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED) != 0) {
            C89744Gn c89744Gn13 = this.A0U;
            A00(c42051so, OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
            c42051so.A0U = c89744Gn13;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET) != 0) {
            C89744Gn c89744Gn14 = this.A0W;
            A00(c42051so, OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET);
            c42051so.A0W = c89744Gn14;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_PGO_NEEDED) != 0) {
            C89744Gn c89744Gn15 = this.A0X;
            A00(c42051so, OdexSchemeArtXdex.STATE_PGO_NEEDED);
            c42051so.A0X = c89744Gn15;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) != 0) {
            C89744Gn c89744Gn16 = this.A0Y;
            A00(c42051so, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED);
            c42051so.A0Y = c89744Gn16;
        }
        if ((this.A0H & 1) != 0) {
            CharSequence charSequence2 = this.A0g;
            c42051so.A0H |= 1;
            c42051so.A0g = charSequence2;
        }
        if ((this.A0H & 274877906944L) != 0) {
            CharSequence charSequence3 = this.A0d;
            A00(c42051so, 274877906944L);
            c42051so.A0d = charSequence3;
        }
        if ((this.A0H & 549755813888L) != 0) {
            Integer num = this.A0i;
            A00(c42051so, 549755813888L);
            c42051so.A0i = num;
        }
        if ((this.A0H & 2199023255552L) != 0) {
            CharSequence charSequence4 = this.A0h;
            A00(c42051so, 2199023255552L);
            c42051so.A0h = charSequence4;
        }
        if ((this.A0H & 8589934592L) != 0) {
            String str2 = this.A0n;
            A00(c42051so, 8589934592L);
            c42051so.A0n = str2;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED) != 0) {
            float f = this.A05;
            c42051so.A0H |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED;
            c42051so.A05 = f;
        }
        if ((this.A0H & 134217728) != 0) {
            int i = this.A06;
            A00(c42051so, 134217728L);
            c42051so.A06 = i;
        }
        if ((this.A0H & 268435456) != 0) {
            int i2 = this.A07;
            A00(c42051so, 268435456L);
            c42051so.A07 = i2;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED) != 0) {
            ViewOutlineProvider viewOutlineProvider = this.A0J;
            c42051so.A0H |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_ATTEMPTED;
            c42051so.A0J = viewOutlineProvider;
        }
        if ((this.A0H & 8796093022208L) != 0) {
            C3CO c3co = this.A0b;
            A00(c42051so, 8796093022208L);
            c42051so.A0b = c3co;
        }
        if ((this.A0H & OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED) != 0) {
            boolean z = this.A0q;
            A00(c42051so, OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED);
            c42051so.A0q = z;
        }
        if ((this.A0H & 8388608) != 0) {
            boolean z2 = this.A0p;
            c42051so.A0H |= 8388608;
            c42051so.A0p = z2;
        }
        if ((this.A0H & 34359738368L) != 0) {
            CTA cta = this.A0a;
            A00(c42051so, 34359738368L);
            c42051so.A0a = cta;
        }
        if ((this.A0H & 1073741824) != 0) {
            int i3 = this.A08;
            A00(c42051so, 1073741824L);
            c42051so.A08 = i3;
        }
        Object obj = this.A0l;
        if (obj != null) {
            c42051so.A0H |= 2;
            c42051so.A0l = obj;
        }
        SparseArray sparseArrayA00 = this.A0I;
        if (sparseArrayA00 != null) {
            c42051so.A0H |= 4;
            SparseArray sparseArray = c42051so.A0I;
            if (sparseArray != null) {
                sparseArrayA00 = AbstractC65222xO.A00(sparseArray, sparseArrayA00);
            }
            c42051so.A0I = sparseArrayA00;
        }
        String str3 = this.A0o;
        if (str3 != null) {
            c42051so.A0o = str3;
        }
        int i4 = this.A0C;
        if (i4 != 0) {
            c42051so.A0C = i4 == 1 ? 1 : 2;
        }
        int i5 = this.A0F;
        if (i5 != 0) {
            c42051so.A0F = i5 == 1 ? 1 : 2;
        }
        int i6 = this.A0D;
        if (i6 != 0) {
            c42051so.A0D = i6 == 1 ? 1 : 2;
        }
        int i7 = this.A0A;
        if (i7 != 0) {
            c42051so.A0A = i7 == 1 ? 1 : 2;
        }
        int i8 = this.A0B;
        if (i8 != 0) {
            c42051so.A0B = i8 == 1 ? 1 : 2;
        }
        int i9 = this.A0G;
        if (i9 != 0) {
            c42051so.A0G = i9 == 1 ? 1 : 2;
        }
        int i10 = this.A09;
        if (i10 != 0) {
            c42051so.A09 = i10 == 1 ? 1 : 2;
        }
        int i11 = this.A0E;
        if (i11 != 0) {
            c42051so.A0E = i11 == 1 ? 1 : 2;
        }
        if ((this.A0H & 524288) != 0) {
            float f2 = this.A04;
            c42051so.A04 = f2;
            long j = c42051so.A0H;
            c42051so.A0H = f2 == 1.0f ? j & (-524289) : j | 524288;
        }
        if ((this.A0H & 1048576) != 0) {
            float f3 = this.A00;
            c42051so.A00 = f3;
            long j2 = c42051so.A0H;
            c42051so.A0H = f3 == 1.0f ? j2 & (-1048577) : j2 | 1048576;
        }
        if ((this.A0H & 2097152) != 0) {
            float f4 = this.A01;
            c42051so.A01 = f4;
            long j3 = c42051so.A0H;
            c42051so.A0H = f4 == 0.0f ? j3 & (-2097153) : j3 | 2097152;
        }
        if ((this.A0H & 33554432) != 0) {
            c42051so.A02 = this.A02;
            A00(c42051so, 33554432L);
        }
        if ((this.A0H & 67108864) != 0) {
            c42051so.A03 = this.A03;
            A00(c42051so, 67108864L);
        }
        if ((this.A0H & 17179869184L) != 0) {
            C70173Jq c70173Jq = this.A0c;
            A00(c42051so, 17179869184L);
            c42051so.A0c = c70173Jq;
        }
        if ((this.A0H & 137438953472L) != 0) {
            Object obj2 = this.A0k;
            A00(c42051so, 137438953472L);
            c42051so.A0k = obj2;
        }
        if ((this.A0H & 68719476736L) != 0) {
            Long l = this.A0j;
            A00(c42051so, 68719476736L);
            c42051so.A0j = l;
        }
        if ((this.A0H & 4398046511104L) != 0) {
            CharSequence charSequence5 = this.A0f;
            A00(c42051so, 4398046511104L);
            c42051so.A0f = charSequence5;
        }
    }

    public final boolean A02() {
        return (this.A0K == null && this.A0O == null && this.A0Z == null && this.A0N == null) ? false : true;
    }

    public final boolean A03() {
        return (this.A0P == null && this.A0Q == null && this.A0S == null && this.A0T == null && this.A0V == null && this.A0R == null && this.A0U == null && this.A0W == null && this.A0L == null && this.A0X == null && this.A0Y == null && this.A0m == null && this.A0e == null && this.A0a == null && this.A0k == null && this.A0j == null && this.A0d == null && this.A0i == null && this.A0F == 0 && this.A0D == 0) ? false : true;
    }

    @Override // p000X.C4BZ
    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        C42051so c42051so = (C42051so) obj;
        C24750yX.A0G(c42051so, 0);
        if (this == c42051so) {
            return true;
        }
        if (this.A0H == c42051so.A0H && C24750yX.areEqual(this.A0m, c42051so.A0m) && this.A00 == c42051so.A00 && C2HV.A01(this.A0K, c42051so.A0K) && this.A0q == c42051so.A0q && this.A0p == c42051so.A0p && C24750yX.areEqual(this.A0g, c42051so.A0g) && C24750yX.areEqual(this.A0d, c42051so.A0d) && C24750yX.areEqual(this.A0i, c42051so.A0i) && C24750yX.areEqual(this.A0h, c42051so.A0h) && C24750yX.areEqual(this.A0n, c42051so.A0n) && C2HV.A01(this.A0L, c42051so.A0L) && this.A0B == c42051so.A0B && C2HV.A01(this.A0M, c42051so.A0M) && this.A0C == c42051so.A0C && this.A0F == c42051so.A0F && this.A0D == c42051so.A0D && C2HV.A01(this.A0N, c42051so.A0N) && C2HV.A01(this.A0O, c42051so.A0O) && C2HV.A01(this.A0P, c42051so.A0P) && C2HV.A01(this.A0Q, c42051so.A0Q) && C2HV.A01(this.A0S, c42051so.A0S) && C2HV.A01(this.A0T, c42051so.A0T) && C2HV.A01(this.A0U, c42051so.A0U) && C24750yX.areEqual(this.A0J, c42051so.A0J) && C24750yX.areEqual(this.A0b, c42051so.A0b) && C2HV.A01(this.A0W, c42051so.A0W) && this.A01 == c42051so.A01 && this.A04 == c42051so.A04 && this.A0G == c42051so.A0G && this.A0E == c42051so.A0E && C2HV.A01(this.A0X, c42051so.A0X) && C2HV.A01(this.A0Y, c42051so.A0Y) && C2HV.A01(this.A0R, c42051so.A0R) && C2HV.A01(this.A0V, c42051so.A0V) && this.A05 == c42051so.A05 && this.A06 == c42051so.A06 && this.A07 == c42051so.A07 && C2HV.A01(this.A0Z, c42051so.A0Z) && C24750yX.areEqual(this.A0l, c42051so.A0l) && C24750yX.areEqual(Integer.valueOf(this.A08), Integer.valueOf(c42051so.A08)) && C24750yX.areEqual(this.A0c, c42051so.A0c) && C24750yX.areEqual(this.A0a, c42051so.A0a) && C24750yX.areEqual(this.A0j, c42051so.A0j) && C24750yX.areEqual(this.A0f, c42051so.A0f)) {
            return C2HV.A00(this.A0I, c42051so.A0I);
        }
        return false;
    }
}
