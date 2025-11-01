package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public abstract class FEP extends AbstractC120205lZ {
    public static void A01(BitSet bitSet, String[] strArr, int i) {
        if (bitSet.nextClearBit(0) < i) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (int i2 = 0; i2 < i; i2++) {
                if (!bitSet.get(i2)) {
                    arrayListA0t.add(strArr[i2]);
                }
            }
            throw C18O.A0W(AbstractC76793hO.A00(55), Arrays.toString(arrayListA0t.toArray()));
        }
    }
}
