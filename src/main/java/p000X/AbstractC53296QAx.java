package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.QAx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53296QAx {
    public static final void A00(List list, InterfaceC55845Rqs interfaceC55845Rqs) {
        InterfaceC55845Rqs interfaceC55845Rqs2;
        if (interfaceC55845Rqs instanceof RZM) {
            list.add(((RZM) interfaceC55845Rqs).A00);
            return;
        }
        if (interfaceC55845Rqs instanceof RZH) {
            Iterator it = ((RZH) interfaceC55845Rqs).A00.iterator();
            while (it.hasNext()) {
                A00(list, (InterfaceC55845Rqs) it.next());
            }
            return;
        }
        if (interfaceC55845Rqs instanceof RZI) {
            return;
        }
        if (interfaceC55845Rqs instanceof RZL) {
            interfaceC55845Rqs2 = ((RZL) interfaceC55845Rqs).A01;
        } else {
            if (interfaceC55845Rqs instanceof RZJ) {
                RZJ rzj = (RZJ) interfaceC55845Rqs;
                A00(list, rzj.A01);
                Iterator it2 = rzj.A00.iterator();
                while (it2.hasNext()) {
                    A00(list, (InterfaceC55845Rqs) it2.next());
                }
                return;
            }
            if (!(interfaceC55845Rqs instanceof RZK)) {
                return;
            } else {
                interfaceC55845Rqs2 = ((RZK) interfaceC55845Rqs).A02;
            }
        }
        A00(list, interfaceC55845Rqs2);
    }
}
