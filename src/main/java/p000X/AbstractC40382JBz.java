package p000X;

import java.util.Set;

/* renamed from: X.JBz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40382JBz {
    public static C2FD A00(InterfaceC44505Kxn interfaceC44505Kxn) {
        C2FD c2fd;
        if (!(interfaceC44505Kxn instanceof AbstractC37853Hys)) {
            return null;
        }
        AbstractC37853Hys abstractC37853Hys = (AbstractC37853Hys) interfaceC44505Kxn;
        synchronized (abstractC37853Hys) {
            Set set = abstractC37853Hys.A09;
            c2fd = set != null ? new C2FD(set) : null;
        }
        return c2fd;
    }
}
