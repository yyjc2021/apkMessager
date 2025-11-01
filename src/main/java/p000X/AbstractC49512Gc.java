package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2Gc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC49512Gc {
    public static final int A00(long j) {
        int iA02 = C49502Gb.A02(j);
        return (iA02 == C49502Gb.A00(j) ? C49562Gh.A00 : iA02 == 0 ? C49532Ge.A00 : C35P.A00).A01.A01;
    }

    public static final int A01(long j) {
        int iA03 = C49502Gb.A03(j);
        return (iA03 == C49502Gb.A01(j) ? C49562Gh.A00 : iA03 == 0 ? C49532Ge.A00 : C35P.A00).A01.A01;
    }

    public static final int A02(long j) {
        int i;
        int iA02 = C49502Gb.A02(j);
        int iA00 = C49502Gb.A00(j);
        if (iA02 == iA00) {
            i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        } else {
            i = Integer.MIN_VALUE;
            if (iA00 == Integer.MAX_VALUE) {
                return View.MeasureSpec.makeMeasureSpec(0, 0);
            }
        }
        return View.MeasureSpec.makeMeasureSpec(iA00, i);
    }

    public static final int A03(long j) {
        int i;
        int iA03 = C49502Gb.A03(j);
        int iA01 = C49502Gb.A01(j);
        if (iA03 == iA01) {
            i = Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING;
        } else {
            i = Integer.MIN_VALUE;
            if (iA01 == Integer.MAX_VALUE) {
                return View.MeasureSpec.makeMeasureSpec(0, 0);
            }
        }
        return View.MeasureSpec.makeMeasureSpec(iA01, i);
    }

    public static final long A04(int i, int i2, int i3, int i4) {
        long jA00 = C49522Gd.A00.A00(i, i2, i3, i4);
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        return jA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(long j, long j2, long j3) {
        if (j != j2) {
            if (C49502Gb.A08(j)) {
                boolean z = C49502Gb.A01(j) == C2HK.A00(j3);
                int iA03 = C49502Gb.A03(j2);
                int iA032 = C49502Gb.A03(j);
                if (iA03 <= iA032) {
                    boolean z2 = C49502Gb.A01(j2) >= C49502Gb.A01(j);
                    int iA01 = C49502Gb.A01(j);
                    int iA00 = C2HK.A00(j3);
                    if (iA032 <= iA00) {
                        boolean z3 = iA00 <= iA01;
                        boolean z4 = z || (z2 && z3);
                        if (C49502Gb.A07(j)) {
                            boolean z5 = C49502Gb.A00(j) == ((int) (j3 & KeyPairVersion.UINT32MAX));
                            int iA02 = C49502Gb.A02(j2);
                            int iA022 = C49502Gb.A02(j);
                            if (iA02 <= iA022) {
                                boolean z6 = C49502Gb.A00(j2) >= C49502Gb.A00(j);
                                int iA002 = C49502Gb.A00(j);
                                int i = (int) (j3 & KeyPairVersion.UINT32MAX);
                                if (iA022 <= i) {
                                    boolean z7 = i <= iA002;
                                    boolean z8 = z5 || (z6 && z7);
                                    if (!z4 || !z8) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
