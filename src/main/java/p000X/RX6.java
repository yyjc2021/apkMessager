package p000X;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class RX6 implements Comparator {
    public static final RX6 A00 = new RX6();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C53769Qah c53769Qah = (C53769Qah) obj;
        C53769Qah c53769Qah2 = (C53769Qah) obj2;
        boolean zA0V = C24750yX.A0V(c53769Qah, c53769Qah2);
        if (c53769Qah.equals(c53769Qah2)) {
            return 0;
        }
        int i = c53769Qah.A04.value;
        int i2 = c53769Qah2.A04.value;
        if (i != i2) {
            return i - i2;
        }
        if (c53769Qah.A03 - c53769Qah2.A03 <= 0) {
            return -1;
        }
        return zA0V ? 1 : 0;
    }
}
