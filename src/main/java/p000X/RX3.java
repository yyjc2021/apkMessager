package p000X;

import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class RX3 implements Comparator {
    public static final RX3 A00 = new RX3();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC55941Rss interfaceC55941Rss = (InterfaceC55941Rss) obj;
        InterfaceC55941Rss interfaceC55941Rss2 = (InterfaceC55941Rss) obj2;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC55941Rss, interfaceC55941Rss2);
        C51764P1g c51764P1gBEy = interfaceC55941Rss.BEy();
        TimeUnit timeUnit = TimeUnit.MICROSECONDS;
        long jA02 = c51764P1gBEy.A02(timeUnit);
        long jA01 = c51764P1gBEy.A01(timeUnit);
        C51764P1g c51764P1gBEy2 = interfaceC55941Rss2.BEy();
        long jA022 = c51764P1gBEy2.A02(timeUnit);
        long jA012 = c51764P1gBEy2.A01(timeUnit);
        if (jA01 < jA022) {
            return -1;
        }
        if (jA02 > jA012) {
            return zA0Q ? 1 : 0;
        }
        return 0;
    }
}
