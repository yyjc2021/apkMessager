package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* renamed from: X.4DK, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4DK {
    public final AbstractC874845h A00;
    public final C41731sB A01;

    public C4DK(AbstractC874845h abstractC874845h, C44101wk c44101wk) {
        this.A00 = abstractC874845h;
        this.A01 = c44101wk.A0E;
    }

    public static void A00(BitSet bitSet, String[] strArr, int i) {
        if (bitSet != null) {
            if (bitSet.nextClearBit(0) < i) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int i2 = 0; i2 < i; i2++) {
                    if (!bitSet.get(i2)) {
                        arrayListA0t.add(strArr[i2]);
                    }
                }
                throw C18O.A0W("The following props are not marked as optional and were not supplied: ", Arrays.toString(arrayListA0t.toArray()));
            }
        }
    }

    public abstract AbstractC874845h A01();
}
