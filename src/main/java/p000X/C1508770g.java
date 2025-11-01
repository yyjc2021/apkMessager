package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.70g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1508770g {
    public List A00;
    public final Map A01 = new C06A(0);

    public final void A00(InterfaceC21903AcN interfaceC21903AcN, List list) {
        C24750yX.A0G(interfaceC21903AcN, 0);
        Map map = this.A01;
        if (list == null) {
            list = C17700kr.A00;
        }
        map.put(interfaceC21903AcN, list);
    }

    public final void A01(InterfaceC21903AcN interfaceC21903AcN, List list) {
        C24750yX.A0G(list, 1);
        if (this.A01.containsKey(interfaceC21903AcN)) {
            return;
        }
        A00(interfaceC21903AcN, list);
    }
}
