package p000X;

import java.util.Comparator;
import java.util.List;

/* loaded from: classes7.dex */
public final class GGG {
    public static final void A00(FNA fna, List list) {
        Comparator c36126HFq;
        C24750yX.A0G(fna, 0);
        C24750yX.A0G(list, 1);
        int iOrdinal = fna.ordinal();
        if (iOrdinal == 8) {
            c36126HFq = new C36126HFq();
        } else if (iOrdinal != 10) {
            return;
        } else {
            c36126HFq = new C36125HFp();
        }
        Comparator comparator = c36126HFq;
        if (comparator != null) {
            if (((GLG) C272118f.A01(101072)).A01()) {
                C0VB.A02(list, comparator);
            }
        }
    }
}
