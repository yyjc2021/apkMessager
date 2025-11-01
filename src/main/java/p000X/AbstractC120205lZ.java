package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;

/* renamed from: X.5lZ */
/* loaded from: classes4.dex */
public abstract class AbstractC120205lZ {
    public final C4N1 A00;

    public AbstractC120205lZ(Context context, C4N1 c4n1) {
        this.A00 = c4n1;
        c4n1.A00 = context.getApplicationContext();
    }

    public static void A00(BitSet bitSet, String[] strArr, int i) {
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
