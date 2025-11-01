package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QTY {
    public static RXC A00(InterfaceC83833ut multiset) {
        Iterator it = multiset.entrySet().iterator();
        RXC rxc = new RXC();
        rxc.A00 = multiset;
        rxc.A01 = it;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rxc;
    }

    public static boolean A01(InterfaceC83833ut multiset, Object object) {
        if (object != multiset) {
            if (object instanceof InterfaceC83833ut) {
                InterfaceC83833ut interfaceC83833ut = (InterfaceC83833ut) object;
                if (multiset.size() == interfaceC83833ut.size() && multiset.entrySet().size() == interfaceC83833ut.entrySet().size()) {
                    for (QRh qRh : interfaceC83833ut.entrySet()) {
                        if (multiset.AIk(qRh.A01()) != qRh.A00()) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
