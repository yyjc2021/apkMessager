package p000X;

import java.util.Iterator;

/* renamed from: X.2YR, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2YR {
    public static final C1GB A00(C41681s6 c41681s6, C2YN c2yn, Object obj, Object obj2) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c2yn, 1);
        C24750yX.A0G(obj, 2);
        Iterator itAWS = c2yn.A01.AWS(obj);
        while (itAWS.hasNext()) {
            C2YB c2yb = (C2YB) itAWS.next();
            C1GB c1gbCpm = c2yb.Cpm(c41681s6, obj, obj2);
            if (c1gbCpm != null) {
                Iterator it = c2yn.A00.AWe(c2yb, obj).iterator();
                while (it.hasNext()) {
                    c1gbCpm = ((C4EP) it.next()).ANH(c1gbCpm, c41681s6, obj, obj2);
                }
                return c1gbCpm;
            }
        }
        return null;
    }
}
