package p000X;

import java.util.Arrays;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* renamed from: X.PvO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52900PvO {
    public static final Qy2 A00(Collection collection) {
        C24750yX.A0G(collection, 0);
        C52422Pn3[] c52422Pn3Arr = (C52422Pn3[]) collection.toArray(new C52422Pn3[0]);
        C52422Pn3[] c52422Pn3Arr2 = (C52422Pn3[]) Arrays.copyOf(c52422Pn3Arr, c52422Pn3Arr.length);
        C24750yX.A0G(c52422Pn3Arr2, 1);
        Qy2 qy2 = new Qy2();
        qy2.A00 = c52422Pn3Arr2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qy2;
    }
}
