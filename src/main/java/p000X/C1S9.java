package p000X;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1S9, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1S9 {
    public static final void A00(InterfaceC89024Dd interfaceC89024Dd, C1S5 c1s5, File file) {
        ArrayList arrayList = new ArrayList(c1s5.A04.values());
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4KT c4kt = (C4KT) it.next();
            InterfaceC883849v interfaceC883849vAII = interfaceC89024Dd.AII(c4kt);
            if (interfaceC883849vAII == null) {
                interfaceC89024Dd.Cc2(c1s5, c4kt);
            } else {
                interfaceC883849vAII.CJJ(c1s5, c4kt, file);
            }
        }
    }
}
