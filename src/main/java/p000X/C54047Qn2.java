package p000X;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qn2, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54047Qn2 {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public C132756Mc A0E;
    public List A0F;
    public List A0G;
    public List A0H;
    public List A0I;
    public List A0J;
    public List A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public long[] A0S;
    public int A0T;
    public int A0U;
    public int A0V;
    public int A0W;
    public long A0X;
    public long A0Y;
    public long A0Z;
    public long A0a;
    public long A0b;
    public long A0c;
    public long A0d;
    public long A0e;
    public long A0f;
    public C132756Mc A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;

    private void A00(long j) {
        int i = this.A01;
        if (i == 6 || i == 7 || i == 10) {
            long j2 = j - this.A0a;
            long j3 = this.A0D;
            if (j3 == -9223372036854775807L || j2 > j3) {
                this.A0D = j2;
            }
        }
    }

    public static void A01(C132756Mc c132756Mc, C6NK c6nk, C54047Qn2 c54047Qn2) {
        int i;
        if (AbstractC57752iI.A00(c54047Qn2.A0g, c132756Mc)) {
            return;
        }
        A04(c54047Qn2, c6nk.A04);
        if (c132756Mc != null && c54047Qn2.A0B == -1 && (i = c132756Mc.A05) != -1) {
            c54047Qn2.A0B = i;
        }
        c54047Qn2.A0g = c132756Mc;
        if (c54047Qn2.A0Q) {
            List list = c54047Qn2.A0F;
            C52810Ptm c52810Ptm = new C52810Ptm();
            c52810Ptm.A01 = c6nk;
            c52810Ptm.A00 = c132756Mc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c52810Ptm);
        }
    }

    public static void A02(C132756Mc c132756Mc, C6NK c6nk, C54047Qn2 c54047Qn2) {
        int i;
        int i2;
        if (AbstractC57752iI.A00(c54047Qn2.A0E, c132756Mc)) {
            return;
        }
        A05(c54047Qn2, c6nk.A04);
        if (c132756Mc != null) {
            if (c54047Qn2.A03 == -1 && (i2 = c132756Mc.A0D) != -1) {
                c54047Qn2.A03 = i2;
            }
            if (c54047Qn2.A0C == -1 && (i = c132756Mc.A05) != -1) {
                c54047Qn2.A0C = i;
            }
        }
        c54047Qn2.A0E = c132756Mc;
        if (c54047Qn2.A0Q) {
            List list = c54047Qn2.A0K;
            C52810Ptm c52810Ptm = new C52810Ptm();
            c52810Ptm.A01 = c6nk;
            c52810Ptm.A00 = c132756Mc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c52810Ptm);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C6NK c6nk, C54047Qn2 c54047Qn2, int i) {
        boolean z;
        long j = c6nk.A04;
        AbstractC116205dI.A05(C18O.A1S((j > c54047Qn2.A08 ? 1 : (j == c54047Qn2.A08 ? 0 : -1))));
        long j2 = j - c54047Qn2.A08;
        long[] jArr = c54047Qn2.A0S;
        int i2 = c54047Qn2.A01;
        jArr[i2] = jArr[i2] + j2;
        if (c54047Qn2.A0A == -9223372036854775807L) {
            c54047Qn2.A0A = j;
        }
        boolean z2 = c54047Qn2.A0j;
        boolean z3 = false;
        if ((i2 == 1 || i2 == 2 || i2 == 14) && i != 1 && i != 2 && i != 14 && i != 3 && i != 4 && i != 9 && i != 11) {
            z3 = true;
        }
        c54047Qn2.A0j = z2 | z3;
        boolean z4 = c54047Qn2.A0h;
        if (i == 3 || i == 4) {
            z = true;
        } else {
            z = false;
            if (i == 9) {
            }
        }
        c54047Qn2.A0h = z4 | z;
        c54047Qn2.A0i |= i == 11;
        if (i2 != 4 && i2 != 7 && (i == 4 || i == 7)) {
            c54047Qn2.A0U++;
        }
        if (i == 5) {
            c54047Qn2.A0W++;
        }
        if (i2 == 6) {
            if (i == 7) {
                c54047Qn2.A0T++;
            }
        } else if (i2 != 7) {
            if (i2 != 10) {
                if (i == 6 || i == 7 || i == 10) {
                    c54047Qn2.A0V++;
                    c54047Qn2.A0a = j;
                }
            }
        }
        c54047Qn2.A00(j);
        c54047Qn2.A01 = i;
        c54047Qn2.A08 = j;
        if (c54047Qn2.A0Q) {
            List list = c54047Qn2.A0J;
            C52811Ptn c52811Ptn = new C52811Ptn();
            c52811Ptn.A01 = c6nk;
            c52811Ptn.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c52811Ptn);
        }
    }

    public static void A04(C54047Qn2 c54047Qn2, long j) {
        C132756Mc c132756Mc;
        int i;
        if (c54047Qn2.A01 == 3 && (c132756Mc = c54047Qn2.A0g) != null && (i = c132756Mc.A05) != -1) {
            long j2 = (long) ((j - c54047Qn2.A0Z) * c54047Qn2.A00);
            c54047Qn2.A0Y += j2;
            c54047Qn2.A0X += j2 * i;
        }
        c54047Qn2.A0Z = j;
    }

    public static void A05(C54047Qn2 c54047Qn2, long j) {
        C132756Mc c132756Mc;
        if (c54047Qn2.A01 == 3 && (c132756Mc = c54047Qn2.A0E) != null) {
            long j2 = (long) ((j - c54047Qn2.A0b) * c54047Qn2.A00);
            int i = c132756Mc.A0D;
            if (i != -1) {
                c54047Qn2.A0e += j2;
                c54047Qn2.A0f += i * j2;
            }
            int i2 = c132756Mc.A05;
            if (i2 != -1) {
                c54047Qn2.A0c += j2;
                c54047Qn2.A0d += j2 * i2;
            }
        }
        c54047Qn2.A0b = j;
    }

    public static void A06(C54047Qn2 c54047Qn2, long j, long j2) {
        long[] jArr;
        if (c54047Qn2.A0Q) {
            if (c54047Qn2.A01 != 3) {
                if (j2 == -9223372036854775807L) {
                    return;
                }
                List list = c54047Qn2.A0H;
                if (!list.isEmpty()) {
                    long j3 = ((long[]) AbstractC50864Ofz.A0z(list))[1];
                    if (j3 != j2) {
                        list.add(new long[]{j, j3});
                    }
                }
            }
            List list2 = c54047Qn2.A0H;
            if (j2 != -9223372036854775807L) {
                jArr = new long[]{j, j2};
            } else {
                if (list2.isEmpty()) {
                    return;
                }
                jArr = new long[]{j, ((long[]) AbstractC50864Ofz.A0z(c54047Qn2.A0H))[1] + ((long) ((j - r2[0]) * c54047Qn2.A00))};
            }
            list2.add(jArr);
        }
    }

    public C53877Qho A07(boolean z) {
        int i;
        long j;
        long[] jArrCopyOf = this.A0S;
        List list = this.A0H;
        List list2 = list;
        if (!z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, 16);
            long jMax = Math.max(0L, jElapsedRealtime - this.A08);
            int i2 = this.A01;
            jArrCopyOf[i2] = jArrCopyOf[i2] + jMax;
            A00(jElapsedRealtime);
            A05(this, jElapsedRealtime);
            A04(this, jElapsedRealtime);
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            list2 = arrayListA0v;
            if (this.A0Q) {
                list2 = arrayListA0v;
                if (this.A01 == 3) {
                    List list3 = this.A0H;
                    arrayListA0v.add(new long[]{jElapsedRealtime, ((long[]) list3.get(list3.size() - 1))[1] + ((long) ((jElapsedRealtime - r3[0]) * this.A00))});
                    list2 = arrayListA0v;
                }
            }
        }
        if (this.A0j || !this.A0h) {
            i = 1;
            j = -9223372036854775807L;
        } else {
            i = 0;
            j = jArrCopyOf[2];
        }
        boolean zA1T = C18O.A1T((jArrCopyOf[1] > 0L ? 1 : (jArrCopyOf[1] == 0L ? 0 : -1)));
        List list4 = this.A0K;
        List listA0v = z ? list4 : AnonymousClass001.A0v(list4);
        List list5 = this.A0F;
        List listA0v2 = z ? list5 : AnonymousClass001.A0v(list5);
        C53877Qho c53877Qho = C53877Qho.A0e;
        List list6 = this.A0J;
        List listA0v3 = z ? list6 : AnonymousClass001.A0v(list6);
        long j2 = this.A0A;
        boolean z2 = this.A0N;
        int i3 = !this.A0h ? 1 : 0;
        boolean z3 = this.A0i;
        int i4 = i ^ 1;
        int i5 = this.A0U;
        int i6 = this.A0T;
        int i7 = this.A0W;
        int i8 = this.A0V;
        long j3 = this.A0D;
        boolean z4 = this.A0M;
        long j4 = this.A0e;
        long j5 = this.A0f;
        long j6 = this.A0c;
        long j7 = this.A0d;
        long j8 = this.A0Y;
        long j9 = this.A0X;
        int i9 = this.A03;
        int i10 = i9 == -1 ? 0 : 1;
        long j10 = this.A0C;
        boolean zA1X = AbstractC50864Ofz.A1X((j10 > (-1L) ? 1 : (j10 == (-1L) ? 0 : -1)));
        long j11 = this.A0B;
        boolean zA1X2 = AbstractC50864Ofz.A1X((j11 > (-1L) ? 1 : (j11 == (-1L) ? 0 : -1)));
        long j12 = this.A07;
        long j13 = this.A06;
        long j14 = this.A09;
        long j15 = this.A05;
        int i11 = this.A02;
        return new C53877Qho(listA0v3, list2, listA0v, listA0v2, this.A0G, this.A0I, jArrCopyOf, 1, z2 ? 1 : 0, i3, z3 ? 1 : 0, zA1T ? 1 : 0, i4, i5, i6, i7, i8, z4 ? 1 : 0, i10, zA1X ? 1 : 0, i9, zA1X2 ? 1 : 0, C18O.A1T(i11) ? 1 : 0, i11, this.A04, j2, j, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15);
    }
}
