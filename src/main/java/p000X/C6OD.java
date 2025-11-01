package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.6OD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OD {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final long A09;
    public final long A0A;
    public final long A0B;
    public final long A0C;
    public final long A0D;
    public final long A0E;
    public final long A0F;
    public final C6OF A0G;
    public final C6OE A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final String A0M;
    public final String A0N;
    public final String A0O;
    public final Map A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;

    /* JADX WARN: Illegal instructions before constructor call */
    public C6OD(C6OD c6od, String str) {
        String str2 = c6od.A0L;
        long j = c6od.A09;
        boolean z = c6od.A0T;
        int i = c6od.A07;
        int i2 = c6od.A06;
        int i3 = c6od.A00;
        int i4 = c6od.A08;
        boolean z2 = c6od.A0V;
        boolean z3 = c6od.A0R;
        int i5 = c6od.A04;
        long j2 = c6od.A0B;
        C6OE c6oe = c6od.A0H;
        boolean z4 = c6od.A0U;
        int i6 = c6od.A05;
        long j3 = c6od.A0C;
        long j4 = c6od.A0E;
        long j5 = c6od.A0A;
        int i7 = c6od.A01;
        Map map = c6od.A0P;
        int i8 = c6od.A03;
        String str3 = c6od.A0J;
        String str4 = c6od.A0I;
        this(c6od.A0G, c6oe, str2, str3, str4, c6od.A0N, c6od.A0K, c6od.A0O, str, map, i, i2, i3, i4, i5, i6, i7, i8, c6od.A02, j, j2, j3, j4, j5, -1L, -1L, z, z2, z3, z4, c6od.A0Q, c6od.A0S);
    }

    public static C6OD A00(C6OB c6ob) {
        if (c6ob != null) {
            Object obj = c6ob.A07;
            if (obj instanceof C6OD) {
                return (C6OD) obj;
            }
        }
        return new C6OD();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A0L);
        sbA0k.append(", ");
        sbA0k.append(this.A09);
        sbA0k.append(", ");
        sbA0k.append(this.A0T);
        sbA0k.append(", ");
        sbA0k.append(this.A07);
        sbA0k.append(", ");
        sbA0k.append(this.A06);
        sbA0k.append(", ");
        sbA0k.append(this.A00);
        sbA0k.append(", ");
        sbA0k.append(this.A08);
        sbA0k.append(", ");
        sbA0k.append(this.A0V);
        sbA0k.append(", ");
        sbA0k.append(this.A0R);
        sbA0k.append(", ");
        sbA0k.append(this.A04);
        sbA0k.append(", ");
        sbA0k.append(this.A0E);
        sbA0k.append(", ");
        sbA0k.append(this.A0A);
        sbA0k.append(", ");
        sbA0k.append(this.A01);
        sbA0k.append(", ");
        sbA0k.append(this.A03);
        sbA0k.append(", ");
        sbA0k.append(this.A05);
        sbA0k.append(", ");
        sbA0k.append(this.A0C);
        sbA0k.append(", ");
        sbA0k.append(this.A02);
        sbA0k.append(", ");
        sbA0k.append(this.A0Q);
        sbA0k.append(", ");
        return AnonymousClass001.A0e(this.A0N, sbA0k);
    }

    public C6OD(C6OF c6of, C6OE c6oe, String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        HashMap map2 = new HashMap();
        this.A0P = map2;
        this.A0L = str;
        this.A09 = j;
        this.A0T = z;
        this.A07 = i;
        this.A06 = i2;
        this.A00 = i3;
        this.A08 = i4;
        this.A0V = z2;
        this.A0R = z3;
        this.A04 = i5;
        this.A0B = j2;
        this.A0H = c6oe;
        this.A0U = z4;
        this.A05 = i6;
        this.A0C = j3;
        this.A0E = j4;
        this.A0A = j5;
        this.A01 = i7;
        this.A03 = i8;
        this.A0I = str3;
        this.A0J = str2;
        if (map != null) {
            map2.putAll(map);
        }
        this.A0G = c6of;
        this.A02 = i9;
        this.A0Q = z5;
        this.A0N = str4;
        this.A0K = str5;
        this.A0O = str6;
        this.A0M = str7;
        this.A0F = j6;
        this.A0D = j7;
        this.A0S = z6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6OD(C6OF c6of, C6OE c6oe, C6OD c6od, String str, int i, int i2, boolean z) {
        String str2 = c6od.A0L;
        long j = c6od.A09;
        boolean z2 = c6od.A0T;
        int i3 = c6od.A07;
        int i4 = c6od.A06;
        int i5 = c6od.A00;
        int i6 = c6od.A08;
        boolean z3 = c6od.A0V;
        boolean z4 = c6od.A0R;
        long j2 = c6od.A0B;
        boolean z5 = c6od.A0U;
        int i7 = c6od.A05;
        long j3 = c6od.A0C;
        long j4 = c6od.A0E;
        long j5 = c6od.A0A;
        int i8 = c6od.A01;
        this(c6of, c6oe, str2, c6od.A0J, c6od.A0I, str, c6od.A0K, c6od.A0O, c6od.A0M, c6od.A0P, i3, i4, i5, i6, i, i7, i8, c6od.A03, i2, j, j2, j3, j4, j5, -1L, -1L, z2, z3, z4, z5, z, c6od.A0S);
    }

    public C6OD() {
        this(C6OF.A02, new C6OE(), "", null, null, "", "", "", null, null, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1L, -1L, -1L, -1L, -1L, -1L, -1L, false, false, false, false, false, false);
    }
}
