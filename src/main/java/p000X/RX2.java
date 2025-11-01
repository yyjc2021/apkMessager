package p000X;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class RX2 implements Comparator {
    public static final RX2 A00 = new RX2();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C116825eJ c116825eJ = (C116825eJ) obj;
        C116825eJ c116825eJ2 = (C116825eJ) obj2;
        long j = c116825eJ.A02;
        long j2 = c116825eJ2.A02;
        return j - j2 == 0 ? c116825eJ.compareTo(c116825eJ2) : j < j2 ? -1 : 1;
    }
}
