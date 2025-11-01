package p000X;

import java.util.Arrays;

/* renamed from: X.Mct, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47133Mct {
    public static final String A00(long j) {
        Object[] objArrCopyOf;
        String str;
        long jA03 = AbstractC065506r.A03(C06q.A05, j);
        long jA07 = C065606s.A07(C06q.A03, jA03);
        int iA00 = C065606s.A00(jA03);
        int iA02 = C065606s.A02(jA03);
        int iA01 = C065606s.A01(jA03);
        if (Math.abs(jA07) > 0) {
            objArrCopyOf = Arrays.copyOf(AnonymousClass001.A1a(Long.valueOf(jA07), iA00), 2);
            str = "%dh %dm";
        } else if (Math.abs(iA00) > 0) {
            objArrCopyOf = Arrays.copyOf(AbstractC44813L6s.A1b(iA00, iA02), 2);
            str = "%dm %ds";
        } else {
            if (Math.abs(iA02) <= 10) {
                return AbstractC10760Rg.A0K(j, "ms");
            }
            objArrCopyOf = Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(iA02), C09670Ly.A01(C065606s.A04(AbstractC065506r.A02(C06q.A07, iA01)) / 100.0f)), 2);
            str = "%d.%ds";
        }
        return AbstractC93744aC.A0v(str, objArrCopyOf);
    }
}
