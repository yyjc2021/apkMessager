package p000X;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class RX7 implements Comparator {
    public static final Comparator A00 = new RX7();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C52882Pv4 c52882Pv4 = (C52882Pv4) obj;
        C52882Pv4 c52882Pv42 = (C52882Pv4) obj2;
        C24750yX.A0I(c52882Pv4, c52882Pv42);
        if (c52882Pv4.equals(c52882Pv42)) {
            return 0;
        }
        int i = c52882Pv4.A04.value;
        int i2 = c52882Pv42.A04.value;
        if (i == i2) {
            i = c52882Pv4.A00;
            i2 = c52882Pv42.A00;
        }
        return i - i2;
    }
}
