package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5Gz */
/* loaded from: classes4.dex */
public final class C110695Gz {
    public C2D2 A00;
    public C5K8 A01;
    public String A02;
    public List A03;
    public final InterfaceC164937n0 A04;

    public C110695Gz(InterfaceC164937n0 interfaceC164937n0) {
        this.A04 = interfaceC164937n0;
    }

    public synchronized C2D2 A00() {
        return C2D2.A02(this.A00);
    }

    public C110695Gz(C2D2 c2d2, C5K8 c5k8, InterfaceC164937n0 interfaceC164937n0, String str, List list) {
        ArrayList arrayListA0u;
        this.A04 = interfaceC164937n0;
        this.A00 = C2D2.A02(c2d2);
        if (list == null) {
            arrayListA0u = null;
        } else {
            arrayListA0u = AnonymousClass001.A0u(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA0u.add(C2D2.A02((C2D2) it.next()));
            }
        }
        this.A03 = arrayListA0u;
        this.A01 = c5k8;
        this.A02 = str;
    }
}
