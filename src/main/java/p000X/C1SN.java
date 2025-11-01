package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1SN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1SN {
    public static C1SN A02;
    public boolean A00;
    public final List A01 = new ArrayList();

    public final void A00(InterfaceC90274Jd interfaceC90274Jd) {
        C24750yX.A0G(interfaceC90274Jd, 0);
        List list = this.A01;
        synchronized (list) {
            list.add(interfaceC90274Jd);
        }
    }

    public final void A01(String str, String str2, int i) {
        C24750yX.A0G(str, 1);
        List list = this.A01;
        synchronized (list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC90274Jd) it.next()).Bu8(str, i, str2);
            }
        }
    }

    public final boolean A02() {
        boolean z;
        synchronized (this.A01) {
            z = this.A00;
        }
        return z;
    }
}
