package p000X;

import java.util.Comparator;

/* loaded from: classes10.dex */
public final class RX0 implements Comparator {
    public static final RX0 A00 = new RX0();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return (((QQ1) obj).A01 > ((QQ1) obj2).A01 ? 1 : (((QQ1) obj).A01 == ((QQ1) obj2).A01 ? 0 : -1));
    }
}
