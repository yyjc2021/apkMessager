package p000X;

import android.util.SparseArray;

/* renamed from: X.HeX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36862HeX {
    public static final void A00(C49632Go c49632Go, HTZ htz) {
        C49592Gk c49592Gk = (C49592Gk) c49632Go.A06.getValue();
        Integer numValueOf = Integer.valueOf(htz.A04);
        Object objA00 = c49592Gk.A00(numValueOf);
        if ((objA00 instanceof SparseArray) && objA00 != null) {
            c49592Gk.A01(numValueOf, objA00);
        }
        Object objA002 = c49592Gk.A00(htz);
        if (objA002 != null) {
            c49592Gk.A01(htz, objA002);
        }
    }
}
