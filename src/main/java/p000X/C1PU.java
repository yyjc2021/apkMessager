package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1PU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1PU {
    public final Map A00 = new HashMap();
    public final List A01;

    public C1PU(List list) {
        this.A01 = AbstractC12100Xa.A0m(list);
    }

    public final InterfaceC873144l A00(String str) {
        String str2;
        C55782eR c55782eR = (C55782eR) this.A00.get(str);
        if (c55782eR == null || (str2 = c55782eR.A00) == null) {
            return null;
        }
        return (InterfaceC873144l) c55782eR.A01.get(str2);
    }

    public final void A01(InterfaceC873144l interfaceC873144l) {
        Map map = this.A00;
        String strAif = interfaceC873144l.Aif();
        C55782eR c55782eR = (C55782eR) map.get(strAif);
        if (c55782eR == null) {
            c55782eR = new C55782eR();
            map.put(strAif, c55782eR);
        }
        String strAug = interfaceC873144l.Aug();
        c55782eR.A00 = strAug;
        C55792eS c55792eS = c55782eR.A01;
        c55792eS.remove(strAug);
        c55792eS.put(strAug, interfaceC873144l);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            try {
                ((C4Jn) it.next()).COf(interfaceC873144l);
            } catch (Exception unused) {
            }
        }
    }
}
