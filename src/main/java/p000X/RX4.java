package p000X;

import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RX4 implements Comparator {
    public static final RX4 A00 = new RX4();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C52850PuV c52850PuV = (C52850PuV) obj;
        C52850PuV c52850PuV2 = (C52850PuV) obj2;
        boolean zA0Q = C24750yX.A0Q(0, c52850PuV, c52850PuV2);
        C51764P1g c51764P1g = c52850PuV.A01;
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        long jA02 = c51764P1g.A02(timeUnit);
        long jA01 = c51764P1g.A01(timeUnit);
        C51764P1g c51764P1g2 = c52850PuV2.A01;
        long jA022 = c51764P1g2.A02(timeUnit);
        long jA012 = c51764P1g2.A01(timeUnit);
        if (jA02 < jA022) {
            return -1;
        }
        if (jA01 > jA012) {
            return zA0Q ? 1 : 0;
        }
        return 0;
    }
}
