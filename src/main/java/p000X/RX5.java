package p000X;

import android.util.Pair;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class RX5 implements Comparator {
    public static final RX5 A00 = new RX5();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Pair pair = (Pair) obj2;
        Object obj3 = ((Pair) obj).second;
        if (obj3 == pair.second) {
            return 0;
        }
        return AnonymousClass001.A07(obj3) < AnonymousClass001.A07(pair.second) ? -1 : 1;
    }
}
