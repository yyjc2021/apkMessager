package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Hdq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36822Hdq {
    public static C40339JAi A00;
    public static final C36822Hdq A01 = new C36822Hdq();
    public static final Map A02 = C18N.A10();

    public static final C40339JAi A00(String str) {
        C24750yX.A0G(str, 0);
        C40339JAi c40339JAi = A00;
        if (c40339JAi == null || !C24750yX.areEqual(c40339JAi.A03, str)) {
            return null;
        }
        return c40339JAi;
    }

    public final C40339JAi A01(String str) {
        Object next;
        C24750yX.A0G(str, 0);
        Iterator itA0u = C18O.A0u(A02);
        while (true) {
            if (!itA0u.hasNext()) {
                next = null;
                break;
            }
            next = itA0u.next();
            if (C24750yX.areEqual(((C40339JAi) next).A05, str)) {
                break;
            }
        }
        C40339JAi c40339JAi = (C40339JAi) next;
        if (c40339JAi != null) {
            return c40339JAi;
        }
        return null;
    }
}
