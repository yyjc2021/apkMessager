package p000X;

import android.content.Context;
import android.os.Handler;

/* renamed from: X.Rvt */
/* loaded from: classes10.dex */
public interface InterfaceC56103Rvt {
    static Handler A00(InterfaceC56103Rvt interfaceC56103Rvt, Q6E q6e) {
        return ((InterfaceC56157Rww) interfaceC56103Rvt.AfK(q6e)).Aqv("Lite-Controller-Thread");
    }

    static InterfaceC56160Rwz A01(InterfaceC56103Rvt interfaceC56103Rvt, P3F p3f) {
        InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt.AfJ(p3f);
        C24750yX.A0C(interfaceC56160RwzAfJ);
        return interfaceC56160RwzAfJ;
    }

    static InterfaceC56158Rwx A02(InterfaceC56103Rvt interfaceC56103Rvt, Q6E q6e) {
        return (InterfaceC56158Rwx) interfaceC56103Rvt.AfK(q6e);
    }

    static Object A03(QSt qSt, InterfaceC56103Rvt interfaceC56103Rvt, Object obj) {
        Object objAfr = interfaceC56103Rvt.Afr(qSt);
        return objAfr != null ? objAfr : obj;
    }

    InterfaceC56160Rwz AfJ(P3F p3f);

    InterfaceC55689Rmq AfK(Q6E q6e);

    Object Afq(Q64 q64);

    Object Afr(QSt qSt);

    boolean BVx(P3F p3f);

    boolean BVy(Q6E q6e);

    Context getContext();
}
