package p000X;

import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RWr implements Comparator {
    public boolean A00;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C52858Pue c52858Pue = (C52858Pue) obj;
        C52858Pue c52858Pue2 = (C52858Pue) obj2;
        C24750yX.A0I(c52858Pue, c52858Pue2);
        C51764P1g c51764P1g = c52858Pue.A00;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        long jMax = (long) Math.max(0.0d, c51764P1g.A02(timeUnit));
        long jA00 = c52858Pue.A00();
        long jMax2 = (long) Math.max(0.0d, c52858Pue2.A00.A02(timeUnit));
        long jA002 = c52858Pue2.A00();
        if (this.A00) {
            int i = (jMax > jMax2 ? 1 : (jMax == jMax2 ? 0 : -1));
            return i == 0 ? (jA00 > jA002 ? 1 : (jA00 == jA002 ? 0 : -1)) : i;
        }
        int i2 = (jA00 > jA002 ? 1 : (jA00 == jA002 ? 0 : -1));
        return i2 == 0 ? (jMax > jMax2 ? 1 : (jMax == jMax2 ? 0 : -1)) : i2;
    }
}
