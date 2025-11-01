package p000X;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jan */
/* loaded from: classes8.dex */
public final class C41016Jan {
    public static /* synthetic */ void A00(C41016Jan c41016Jan) {
        Object c54s;
        InterfaceC90384Js interfaceC90384Js = AbstractC33501c9.A01;
        HTa hTa = new HTa(null, null, 1);
        C2FC c2fc = C2FC.A00;
        C5LW c5lw = new C5LW();
        synchronized (c41016Jan) {
            C18O.A1O(interfaceC90384Js, 4, c2fc);
            if (!AbstractC40560JJb.A00) {
                C2DT c2dtA0A = C2CI.A00().A0A();
                Executor executorAVG = c2dtA0A.A05.AnH().AVG();
                C54I c54iA00 = C54I.A00();
                InterfaceC90384Js interfaceC90384Js2 = AbstractC33501c9.A00;
                C24750yX.A0G(interfaceC90384Js2, 1);
                C1076453r c1076453r = new C1076453r(new C1076353q(AnonymousClass001.A1U(interfaceC90384Js.get()) ? new C1076253p(interfaceC90384Js2) : null));
                K7Y k7y = new K7Y();
                C24750yX.A0G(executorAVG, 4);
                C42433K7j c42433K7j = new C42433K7j();
                c42433K7j.A00 = hTa;
                if (!C2CI.A04()) {
                    throw AnonymousClass001.A0T("Fresco must be initialized before DefaultFrescoVitoProvider can be used!");
                }
                c42433K7j.A02 = new C1077854g(c1076453r, c2fc, c2dtA0A);
                C1076553s c1076553s = new C1076553s(hTa, c1076453r, c2dtA0A);
                c42433K7j.A03 = c1076553s;
                InterfaceC163537kc interfaceC163537kcA0B = C2CI.A00().A0B();
                InterfaceC162187iK interfaceC162187iKA00 = interfaceC163537kcA0B != null ? C54K.A00(interfaceC163537kcA0B) : null;
                C54A c54a = new C54A();
                C2CI.A00().A0D.AnL();
                List listA1E = AbstractC93734aB.A1E(new InterfaceC162187iK[]{c54a, interfaceC162187iKA00, null});
                if (listA1E.size() == 1) {
                    c54s = listA1E.get(0);
                } else {
                    InterfaceC162187iK[] interfaceC162187iKArr = (InterfaceC162187iK[]) listA1E.toArray(new InterfaceC162187iK[0]);
                    c54s = new C54S((InterfaceC162187iK[]) Arrays.copyOf(interfaceC162187iKArr, interfaceC162187iKArr.length));
                }
                c42433K7j.A01 = new C5LY(null, hTa, c5lw, null, new C36446HTd((InterfaceC162187iK) c54s), c1076553s, k7y, executorAVG, c54iA00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    if (!AbstractC40560JJb.A00) {
                        C33481c7.A01(c42433K7j);
                        AbstractC40560JJb.A00 = true;
                    }
                } catch (Throwable th) {
                }
            }
        }
    }
}
