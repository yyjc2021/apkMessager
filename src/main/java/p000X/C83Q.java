package p000X;

import android.view.View;
import java.util.List;

/* renamed from: X.83Q, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C83Q {
    public static final int[] A00(C41681s6 c41681s6, List list) {
        C24750yX.A0G(list, 1);
        int[] iArr = new int[list.size()];
        C44301x5 c44301x5 = new C44301x5();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1GB c1gb = (C1GB) list.get(i);
            if (c41681s6 == null) {
                C24750yX.A0F(c41681s6);
            }
            c1gb.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
            iArr[i] = c44301x5.A01;
        }
        return iArr;
    }
}
