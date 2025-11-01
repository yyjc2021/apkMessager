package p000X;

import java.util.Iterator;

/* renamed from: X.Fkh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33144Fkh {
    public static final FLM A00(String str) {
        Object next;
        C24750yX.A0G(str, 0);
        Iterator<E> it = FLM.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((FLM) next).type, str)) {
                break;
            }
        }
        FLM flm = (FLM) next;
        return flm == null ? FLM.A02 : flm;
    }
}
