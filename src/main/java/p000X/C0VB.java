package p000X;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* renamed from: X.0VB */
/* loaded from: classes.dex */
public abstract class C0VB extends C0VA {
    public static final void A01(List list) {
        C24750yX.A0G(list, 0);
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static final void A02(List list, Comparator comparator) {
        C24750yX.A0G(list, 0);
        C24750yX.A0G(comparator, 1);
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
