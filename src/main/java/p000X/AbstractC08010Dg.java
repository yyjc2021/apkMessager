package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Random;

/* renamed from: X.0Dg */
/* loaded from: classes.dex */
public abstract class AbstractC08010Dg {
    public static final C08020Dh A00 = new C08020Dh();
    public static final AbstractC08010Dg A01;

    public abstract double A00();

    public abstract float A02();

    public abstract int A03();

    public abstract int A04(int i);

    public abstract int A05(int i);

    public abstract long A08();

    public abstract boolean A0A();

    public abstract byte[] A0B(byte[] bArr);

    static {
        Integer num = AbstractC08030Di.A00;
        A01 = (num == null || num.intValue() >= 34) ? new C08040Dj() : new C0NQ() { // from class: X.0E6
            public final C0E7 A00 = new ThreadLocal() { // from class: X.0E7
                @Override // java.lang.ThreadLocal
                public /* bridge */ /* synthetic */ Object initialValue() {
                    return new Random();
                }
            };

            @Override // p000X.C0NQ
            public Random A0C() {
                Object obj = this.A00.get();
                C24750yX.A0C(obj);
                return (Random) obj;
            }
        };
    }

    public double A01(double d, double d2) {
        double dA00;
        if (d2 <= d) {
            throw AnonymousClass001.A0L(AbstractC22910uE.A00(Double.valueOf(d), Double.valueOf(d2)));
        }
        double d3 = d2 - d;
        if (!Double.isInfinite(d3) || Double.isInfinite(d) || Double.isNaN(d) || Double.isInfinite(d2) || Double.isNaN(d2)) {
            dA00 = d + (A00() * d3);
        } else {
            double dA002 = A00() * ((d2 / 2.0d) - (d / 2.0d));
            dA00 = d + dA002 + dA002;
        }
        return dA00 >= d2 ? Math.nextAfter(d2, Double.NEGATIVE_INFINITY) : dA00;
    }

    public int A06(int i, int i2) {
        int iA03;
        int iA04;
        if (i2 <= i) {
            throw AnonymousClass001.A0L(AbstractC22910uE.A00(Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i2 - i;
        if (i3 > 0) {
            if (((-i3) & i3) != i3) {
                do {
                    iA03 = A03() >>> 1;
                    iA04 = iA03 % i3;
                } while ((iA03 - iA04) + (i3 - 1) < 0);
            }
            return i + iA04;
        }
        if (i3 != Integer.MIN_VALUE) {
            while (true) {
                int iA032 = A03();
                if (i <= iA032 && iA032 < i2) {
                    return iA032;
                }
            }
        }
        iA04 = A04(31 - Integer.numberOfLeadingZeros(i3));
        return i + iA04;
    }

    public long A07() {
        return A09(0L, 1000L);
    }

    public long A09(long j, long j2) {
        long jA08;
        long jA04;
        int iA03;
        if (j2 <= j) {
            throw AnonymousClass001.A0L(AbstractC22910uE.A00(Long.valueOf(j), Long.valueOf(j2)));
        }
        long j3 = j2 - j;
        if (j3 > 0) {
            if (((-j3) & j3) == j3) {
                int i = (int) j3;
                int i2 = (int) (j3 >>> 32);
                if (i != 0) {
                    iA03 = A04(31 - Integer.numberOfLeadingZeros(i));
                } else if (i2 == 1) {
                    iA03 = A03();
                } else {
                    jA04 = (A04(31 - Integer.numberOfLeadingZeros(i2)) << 32) + (A03() & KeyPairVersion.UINT32MAX);
                }
                jA04 = iA03 & KeyPairVersion.UINT32MAX;
            } else {
                do {
                    jA08 = A08() >>> 1;
                    jA04 = jA08 % j3;
                } while ((jA08 - jA04) + (j3 - 1) < 0);
            }
            return j + jA04;
        }
        while (true) {
            long jA082 = A08();
            if (j <= jA082 && jA082 < j2) {
                return jA082;
            }
        }
    }
}
