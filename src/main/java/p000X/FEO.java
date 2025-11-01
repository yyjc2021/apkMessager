package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class FEO extends AbstractC120205lZ {
    public Context A00;
    public FDv A01;
    public BitSet A02;
    public String[] A03;

    public FDv A00() {
        BitSet bitSet = this.A02;
        String[] strArr = this.A03;
        if (bitSet != null) {
            int i = 0;
            if (bitSet.nextClearBit(0) < 3) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                do {
                    if (!bitSet.get(i)) {
                        arrayListA0t.add(strArr[i]);
                    }
                    i++;
                } while (i < 3);
                throw C18O.A0W(AbstractC76793hO.A00(55), Arrays.toString(arrayListA0t.toArray()));
            }
        }
        return this.A01;
    }
}
