package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* renamed from: X.06s */
/* loaded from: classes.dex */
public final class C065606s implements Comparable {
    public static final long A01 = (4611686018427387903L << 1) + 1;
    public static final long A02 = ((-4611686018427387903L) << 1) + 1;
    public final long A00;

    public static final long A04(long j) {
        return ((((int) j) & 1) == 1 && (A0B(j) ^ true)) ? j >> 1 : A07(C06q.A05, j);
    }

    public static final long A05(long j, long j2) {
        return A06(j, ((-(j2 >> 1)) << 1) + (((int) j2) & 1));
    }

    public static final String A09(C06q c06q, long j) {
        double dA00;
        if (j == A01) {
            dA00 = Double.POSITIVE_INFINITY;
        } else if (j == A02) {
            dA00 = Double.NEGATIVE_INFINITY;
        } else {
            dA00 = AbstractC17780kz.A00((((int) j) & 1) == 0 ? C06q.A07 : C06q.A05, c06q, j >> 1);
        }
        if (Double.isInfinite(dA00)) {
            return String.valueOf(dA00);
        }
        ThreadLocal threadLocal = C0l0.A00[1];
        Object obj = threadLocal.get();
        Object obj2 = obj;
        if (obj == null) {
            DecimalFormat decimalFormat = new DecimalFormat(ConstantsKt.CAMERA_ID_FRONT);
            decimalFormat.setMinimumFractionDigits(1);
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            threadLocal.set(decimalFormat);
            obj2 = decimalFormat;
        }
        String str = ((NumberFormat) obj2).format(dA00);
        C24750yX.A0C(str);
        return AbstractC10760Rg.A0Z(str, MDp.__redex_internal_original_name);
    }

    public static int A03(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return C24750yX.A01(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long A07(C06q c06q, long j) {
        if (j == A01) {
            return Long.MAX_VALUE;
        }
        if (j == A02) {
            return Long.MIN_VALUE;
        }
        return c06q.timeUnit.convert(j >> 1, ((((int) j) & 1) == 0 ? C06q.A07 : C06q.A05).timeUnit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x007f, code lost:
    
        if (r4 == false) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ab A[PHI: r0
      0x00ab: PHI (r0v16 int) = (r0v15 int), (r0v13 int) binds: [B:124:0x00a9, B:119:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A08(long j) {
        boolean z;
        String str;
        int i;
        boolean z2;
        long j2 = j;
        if (j == 0) {
            return "0s";
        }
        if (j == A01) {
            return "Infinity";
        }
        if (j == A02) {
            return "-Infinity";
        }
        boolean z3 = j < 0;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (z3) {
            sbA0k.append('-');
        }
        if (j < 0) {
            j2 = ((-(j >> 1)) << 1) + (((int) j2) & 1);
        }
        long jA07 = A07(C06q.A02, j2);
        int iA07 = A0B(j2) ? 0 : (int) (A07(C06q.A03, j2) % 24);
        int iA00 = A00(j2);
        int iA02 = A02(j2);
        int iA01 = A01(j2);
        int i2 = 0;
        boolean zA1N = AnonymousClass001.A1N((jA07 > 0L ? 1 : (jA07 == 0L ? 0 : -1)));
        boolean zA1N2 = AnonymousClass001.A1N(iA07);
        boolean zA1N3 = AnonymousClass001.A1N(iA00);
        if (iA02 == 0) {
            z = iA01 != 0;
        }
        if (zA1N) {
            sbA0k.append(jA07);
            sbA0k.append('d');
            i2 = 1;
        }
        if (zA1N2) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sbA0k.append(' ');
            }
            sbA0k.append(iA07);
            sbA0k.append('h');
            i2 = i3;
            if (zA1N3) {
                int i4 = i2 + 1;
                if (i2 > 0) {
                    sbA0k.append(' ');
                }
                sbA0k.append(iA00);
                sbA0k.append('m');
                i2 = i4;
                if (z) {
                    int i5 = i2 + 1;
                    if (i2 > 0) {
                        sbA0k.append(' ');
                    }
                    if (iA02 != 0 || zA1N || zA1N2 || zA1N3) {
                        str = MDp.__redex_internal_original_name;
                        i = 9;
                        z2 = false;
                    } else if (iA01 >= 1000000) {
                        iA02 = iA01 / 1000000;
                        iA01 %= 1000000;
                        str = "ms";
                        z2 = false;
                        i = 6;
                    } else if (iA01 >= 1000) {
                        iA02 = iA01 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        iA01 %= SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        str = "us";
                        z2 = false;
                        i = 3;
                    } else {
                        sbA0k.append(iA01);
                        sbA0k.append("ns");
                        i2 = i5;
                    }
                    A0A(str, sbA0k, iA02, iA01, i, z2);
                    i2 = i5;
                }
            } else if (z) {
                if (zA1N2 || zA1N) {
                }
            }
        } else if (zA1N) {
            if (!zA1N3) {
            }
            int i32 = i2 + 1;
            if (i2 > 0) {
            }
            sbA0k.append(iA07);
            sbA0k.append('h');
            i2 = i32;
            if (zA1N3) {
            }
        } else if (zA1N3) {
        }
        if (z3 && i2 > 1) {
            sbA0k.insert(1, '(');
            sbA0k.append(')');
        }
        return sbA0k.toString();
    }

    @NeverInline
    public static final boolean A0B(long j) {
        return j == A01 || j == A02;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return A03(this.A00, ((C065606s) obj).A00);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C065606s) && this.A00 == ((C065606s) obj).A00;
    }

    public int hashCode() {
        long j = this.A00;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return A08(this.A00);
    }

    public static final int A00(long j) {
        if (A0B(j)) {
            return 0;
        }
        return (int) (A07(C06q.A06, j) % 60);
    }

    public static final int A01(long j) {
        if (A0B(j)) {
            return 0;
        }
        boolean z = (((int) j) & 1) == 1;
        long j2 = j >> 1;
        return (int) (z ? (j2 % 1000) * 1000000 : j2 % 1000000000);
    }

    public static final int A02(long j) {
        if (A0B(j)) {
            return 0;
        }
        return (int) (A07(C06q.A08, j) % 60);
    }

    public static final long A06(long j, long j2) {
        char c;
        long j3;
        long j4;
        long jA04;
        if (A0B(j)) {
            if ((!A0B(j2)) || (j2 ^ j) >= 0) {
                return j;
            }
            throw AnonymousClass001.A0L("Summing infinite durations of different signs yields an undefined result.");
        }
        if (A0B(j2)) {
            return j2;
        }
        int i = ((int) j) & 1;
        if (i == (((int) j2) & 1)) {
            c = 1;
            long j5 = (j >> 1) + (j2 >> 1);
            if (i != 0) {
                return AbstractC065506r.A00(j5);
            }
            if (-4611686018426999999L <= j5 && j5 < 4611686018427000000L) {
                return j5 << 1;
            }
            jA04 = j5 / 1000000;
        } else {
            c = 1;
            if (i == 1) {
                j3 = j >> 1;
                j4 = j2 >> 1;
            } else {
                j3 = j2 >> 1;
                j4 = j >> 1;
            }
            long j6 = j4 / 1000000;
            long j7 = j3 + j6;
            if (-4611686018426L <= j7 && j7 < 4611686018427L) {
                return ((j7 * 1000000) + (j4 - (j6 * 1000000))) << 1;
            }
            jA04 = AbstractC066207a.A04(j7, -4611686018427387903L, 4611686018427387903L);
        }
        return (jA04 << c) + 1;
    }

    public static final void A0A(String str, StringBuilder sb, int i, int i2, int i3, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String strA0F = AbstractC18130li.A0F(String.valueOf(i2), i3);
            int i4 = -1;
            int length = strA0F.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strA0F.charAt(length) == '0') {
                        if (i5 < 0) {
                            break;
                        } else {
                            length = i5;
                        }
                    } else {
                        i4 = length;
                        break;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                i6 = ((i6 + 2) / 3) * 3;
            }
            sb.append((CharSequence) strA0F, 0, i6);
        }
        sb.append(str);
    }
}
