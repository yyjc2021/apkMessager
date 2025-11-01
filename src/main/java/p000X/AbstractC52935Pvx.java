package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Pvx */
/* loaded from: classes10.dex */
public abstract class AbstractC52935Pvx {
    public static final R7L A00(Context context, InterfaceC55626Rlo interfaceC55626Rlo, Integer num, boolean z) {
        QMV qmv = new QMV("SmartCaptureSelfie");
        qmv.A00(InterfaceC56061Rv9.A0A, Boolean.valueOf(z));
        R5U r5uA00 = P35.A00(context, qmv);
        r5uA00.A02(new C174988Ev());
        C51678OxX c51678OxX = new C51678OxX(r5uA00);
        c51678OxX.D3N(1920, 1920);
        r5uA00.A01(c51678OxX, L6K.A00);
        r5uA00.A01(new C51672OxP(r5uA00, false), InterfaceC56151Rwq.A00);
        r5uA00.A01(new C51776P2h(r5uA00), InterfaceC56152Rwr.A00);
        P3F p3f = InterfaceC56147Rwm.A00;
        r5uA00.A01(new C51671OxO(r5uA00), p3f);
        P3F p3f2 = L6I.A00;
        C51670OxN c51670OxN = new C51670OxN(r5uA00);
        c51670OxN.A01 = new C54463R6w(c51670OxN, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5uA00.A01(c51670OxN, p3f2);
        r5uA00.A01(new C51667OxK(r5uA00), L6J.A01);
        c51678OxX.D3Q(interfaceC55626Rlo);
        if (num != null) {
            c51678OxX.A0Q = num;
            P3O p3o = c51678OxX.A0A;
            if (p3o != null) {
                p3o.A01 = num;
            }
        }
        ((InterfaceC56147Rwm) r5uA00.AfJ(p3f)).CwN();
        return new R7L(r5uA00);
    }
}
