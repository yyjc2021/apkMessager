package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0XM, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0XM extends C0X7 {
    public static final void A0D(List list) {
        C24750yX.A0G(list, 0);
        Collections.reverse(list);
    }

    public static final List A0C(Class cls, Iterable iterable) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : iterable) {
            if (cls.isInstance(obj)) {
                arrayListA0t.add(obj);
            }
        }
        return arrayListA0t;
    }
}
