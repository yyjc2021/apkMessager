package p000X;

import com.facebook.litho.ComponentsSystrace;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7va */
/* loaded from: classes5.dex */
public abstract class AbstractC169227va {
    public static final C1GB A00(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, C168337u4 c168337u4, List list, int i) {
        C1GB c1gbCq3;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c168337u4, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            ComponentsSystrace.A01("RenderMessageOrchestrator.renderMessage");
        }
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C24750yX.A0G(interfaceC164647mX, 0);
        Iterator it = c168337u4.A01.AWI(interfaceC164647mX).iterator();
        while (true) {
            if (!it.hasNext()) {
                c1gbCq3 = null;
                break;
            }
            InterfaceC22152Agc interfaceC22152Agc = (InterfaceC22152Agc) it.next();
            c1gbCq3 = interfaceC22152Agc.Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i);
            if (c1gbCq3 != null) {
                Iterator it2 = c168337u4.A00.AWJ(interfaceC22152Agc).iterator();
                while (it2.hasNext()) {
                    c1gbCq3 = ((InterfaceC165467o1) it2.next()).ANG(c1gbCq3, c44101wk, c6ba, interfaceC21908AcS, list, i);
                }
            }
        }
        if (zBc3) {
            ComponentsSystrace.A00();
        }
        if (c1gbCq3 != null) {
            return c1gbCq3;
        }
        throw AnonymousClass001.A0P("No renderer found!");
    }
}
