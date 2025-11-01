package p000X;

import android.net.Uri;
import android.util.Pair;
import java.io.FileNotFoundException;

/* renamed from: X.Qjh */
/* loaded from: classes10.dex */
public abstract class AbstractC53950Qjh {
    public static final long A00(C53733QZw c53733QZw, QJ4 qj4, Double d, Double d2, boolean z) {
        long jMax;
        Pair pairA03 = A03(c53733QZw, qj4, z);
        C53734QZx c53734QZxA03 = AbstractC54022QmM.A03(c53733QZw, null, C53868Qhf.A00(AbstractC50864Ofz.A0B(pairA03.first), AbstractC50864Ofz.A0B(pairA03.second)), null, true, false);
        long jMin = c53733QZw.A07;
        long jA01 = A01(d);
        long jA012 = A01(d2);
        if (jMin <= 0) {
            jMax = 0;
        } else {
            if (jA012 != -1) {
                jMin = Math.min(jMin, jA012);
            }
            if (jA01 == -1) {
                jA01 = 0;
            }
            jMax = Math.max(0L, jMin - jA01);
        }
        return AbstractC50863Ofy.A03(((c53734QZxA03.A00() + 64000) / 8.0f) * jMax, 1000.0f);
    }

    public static final long A01(Double d) {
        if (d == null) {
            return -1L;
        }
        double dDoubleValue = d.doubleValue();
        if (dDoubleValue >= 0.0d) {
            return (long) (dDoubleValue * 1000.0d);
        }
        return -1L;
    }

    public static final Uri A02(String str) {
        Uri uriA0F = AbstractC93734aB.A0F(str);
        String scheme = uriA0F.getScheme();
        if (!C24750yX.areEqual(scheme, "file")) {
            throw AbstractC10760Rg.A04("Transcoder only support local files as input (file://). Invalid input file URI scheme: ", scheme);
        }
        String path = uriA0F.getPath();
        if (path == null || path.length() == 0) {
            throw AbstractC10760Rg.A04("Invalid input file URI passed to the transcoder: ", str);
        }
        if (AnonymousClass001.A1V(path)) {
            return uriA0F;
        }
        throw new FileNotFoundException(AbstractC10760Rg.A0Z("Input file to the transcoder is not found: ", str));
    }

    public static final Pair A03(C53733QZw c53733QZw, QJ4 qj4, boolean z) {
        int iA06;
        int iA062;
        int iA063;
        int iMin;
        int iA07;
        int iA072;
        long j;
        long j2;
        int iA09;
        if (qj4 != null) {
            Pair pair = qj4.A02;
            iMin = AbstractC50864Ofz.A07(pair);
            iA06 = AbstractC50864Ofz.A06(pair);
            Pair pair2 = qj4.A00;
            iA07 = AbstractC50864Ofz.A07(pair2);
            iA062 = AbstractC50864Ofz.A06(pair2);
            Pair pair3 = qj4.A01;
            iA072 = AbstractC50864Ofz.A07(pair3);
            iA063 = AbstractC50864Ofz.A06(pair3);
        } else {
            iA06 = 5000000;
            iA062 = 2500000;
            iA063 = 1000000;
            iMin = 1920;
            iA07 = 1280;
            iA072 = 1280;
        }
        int iMax = Math.max(c53733QZw.A03, c53733QZw.A05);
        if (iMax > 1920) {
            j = c53733QZw.A06;
            j2 = iA06;
        } else {
            if (iMax > 1280) {
                iA09 = AbstractC50863Ofy.A09(c53733QZw.A06, iA062);
                iMin = iA07;
                if (z && iMin < 1280) {
                    iMin = 1280;
                }
                return C18O.A09(Integer.valueOf(iMin), iA09);
            }
            iMin = Math.min(iMax, iA072);
            j = c53733QZw.A06;
            j2 = iA063;
        }
        iA09 = AbstractC50863Ofy.A09(j, j2);
        if (z) {
            iMin = 1280;
        }
        return C18O.A09(Integer.valueOf(iMin), iA09);
    }
}
