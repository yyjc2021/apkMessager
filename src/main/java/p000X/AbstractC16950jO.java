package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.0jO */
/* loaded from: classes.dex */
public abstract class AbstractC16950jO {
    public static final List A1N(Iterable iterable) {
        C24750yX.A0G(iterable, 0);
        List listA0n = AbstractC12100Xa.A0n(iterable);
        Collections.shuffle(listA0n);
        return listA0n;
    }

    public static final C09H A1O() {
        return new C09H(10);
    }

    public static final C09H A1P(List list) {
        C09H c09h = (C09H) list;
        if (c09h.isReadOnly) {
            C09H.A06(c09h);
        }
        c09h.isReadOnly = true;
        return c09h.length <= 0 ? C09H.A00 : c09h;
    }
}
