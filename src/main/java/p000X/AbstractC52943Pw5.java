package p000X;

import android.os.Handler;

/* renamed from: X.Pw5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52943Pw5 {
    public static final Handler A00(InterfaceC56103Rvt interfaceC56103Rvt) {
        String strA0V;
        Handler handler = (Handler) interfaceC56103Rvt.Afr(InterfaceC56062RvB.A0J);
        if (handler != null) {
            return handler;
        }
        InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt.AfK(InterfaceC56157Rww.A00);
        Object objAfr = interfaceC56103Rvt.Afr(InterfaceC56062RvB.A0L);
        Boolean boolA0K = AnonymousClass001.A0K();
        if (C24750yX.areEqual(objAfr, boolA0K)) {
            strA0V = "Lite-Urgent-SurfacePipe-Thread";
            P35.A01().A00("Lite-Urgent-SurfacePipe-Thread", -8);
        } else {
            strA0V = "Lite-SurfacePipe-Thread";
        }
        if (C24750yX.areEqual(interfaceC56103Rvt.Afr(InterfaceC56062RvB.A0N), boolA0K)) {
            strA0V = AbstractC10760Rg.A0V("OC-", interfaceC56103Rvt.hashCode());
            P35.A01().A00(strA0V, 0);
        }
        Handler handlerAqv = interfaceC56157Rww.Aqv(strA0V);
        C24750yX.A0C(handlerAqv);
        return handlerAqv;
    }
}
