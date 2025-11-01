package p000X;

import android.os.SystemClock;

/* renamed from: X.6JP */
/* loaded from: classes4.dex */
public final class C6JP {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public long A0N;
    public long A0O;
    public long A0P;
    public long A0Q;
    public long A0R;
    public long A0S;
    public long A0T;
    public C53877Qho A0U;
    public C9HT A0V;
    public Boolean A0W;
    public Boolean A0X;
    public Integer A0Y;
    public Integer A0Z;
    public Integer A0a;
    public String A0b;
    public String A0c;
    public String A0d;
    public String A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public final int A0o;
    public final long A0p;
    public final String A0q;
    public final String A0r;
    public final boolean A0s;

    public C6JP(Boolean bool, Boolean bool2, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A0S = -9223372036854775807L;
        this.A0f = false;
        this.A0P = j;
        this.A0k = z;
        this.A0m = z2;
        this.A0h = z3;
        this.A0p = j2;
        this.A0C = j3;
        this.A0B = j4;
        this.A0L = j5;
        this.A0F = j6;
        this.A0E = j7;
        this.A0Q = j8;
        this.A0e = str;
        this.A0N = j9;
        this.A0O = j10;
        this.A07 = i;
        this.A06 = i2;
        this.A0I = j11;
        this.A0J = j12;
        this.A0R = j13;
        this.A0D = j14;
        this.A04 = i3;
        this.A05 = i4;
        this.A0A = i5;
        this.A08 = i6;
        this.A02 = i7;
        this.A03 = i8;
        this.A00 = f;
        this.A0T = System.currentTimeMillis();
        this.A09 = i9;
        this.A0g = z4;
        this.A0q = str2;
        this.A0o = i10;
        this.A0j = z5;
        this.A0n = z6;
        this.A0r = str3;
        SystemClock.uptimeMillis();
        this.A0a = num;
        this.A0Z = num3;
        this.A0Y = num2;
        this.A0W = bool;
        this.A01 = i11;
        this.A0K = j15;
        this.A0H = j16;
        this.A0G = j17;
        this.A0X = bool2;
        this.A0b = str4;
        this.A0s = z7;
    }

    public long A00() {
        Integer num = C0RG.A0C;
        String strA02 = AbstractC132046Ji.A02(num);
        String str = this.A0e;
        long j = strA02.equals(str) ? this.A0L : this.A0B;
        if (!AbstractC132046Ji.A02(num).equals(str)) {
            if (j < 0) {
                C18960nH.A0O("ServicePlayerState", "negative position=%d", C18N.A1a(j));
                return 0L;
            }
            long j2 = this.A0p;
            if (j2 > 0 && j > j2) {
                C18960nH.A0O("ServicePlayerState", "position=%d bigger than duration=%d", AbstractC93754aD.A1a(j, j2));
                return j2;
            }
        }
        return j;
    }

    public boolean A01() {
        return this.A0N > 0 || this.A0h;
    }

    public C6JP() {
        this.A0S = -9223372036854775807L;
        this.A0f = false;
        this.A0P = 0L;
        this.A0k = false;
        this.A0m = false;
        this.A0h = false;
        this.A0p = 0L;
        this.A0C = 0L;
        this.A0B = 0L;
        this.A0L = 0L;
        this.A0F = 0L;
        this.A0E = 0L;
        this.A0Q = 0L;
        this.A0e = "";
        this.A0N = -1L;
        this.A0O = -1L;
        this.A07 = 0;
        this.A06 = 0;
        this.A0I = -1L;
        this.A0J = 0L;
        this.A0R = -1L;
        this.A0D = -1L;
        this.A04 = 0;
        this.A05 = 0;
        this.A0A = 0;
        this.A08 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A01 = 0;
        this.A00 = 1.0f;
        this.A0T = System.currentTimeMillis();
        this.A09 = 0;
        this.A0g = false;
        this.A0q = null;
        this.A0r = null;
        this.A0o = -1;
        this.A0j = false;
        this.A0n = false;
        this.A0c = "";
        this.A0l = false;
        this.A0S = -9223372036854775807L;
        this.A0V = null;
        SystemClock.uptimeMillis();
        this.A0d = "";
        this.A0a = null;
        this.A0Y = null;
        this.A0Z = null;
        this.A0W = null;
        this.A01 = 0;
        this.A0K = -1L;
        this.A0H = -1L;
        this.A0G = -1L;
        this.A0X = null;
        this.A0b = "";
        this.A0s = false;
    }
}
