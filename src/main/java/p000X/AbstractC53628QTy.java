package p000X;

import android.content.Context;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.QTy */
/* loaded from: classes10.dex */
public abstract class AbstractC53628QTy {
    public static final Set A00 = AbstractC23750vr.A07("qr_code", "p2m_qr_code", "messenger_eb_network_verification_qr_code");

    public static final R7L A00(Context context, QHH qhh, String str) {
        boolean zA0V = C24750yX.A0V(context, str);
        QMV qmv = new QMV(str);
        QSt qSt = InterfaceC56061Rv9.A01;
        Boolean boolValueOf = Boolean.valueOf(zA0V);
        qmv.A00(qSt, boolValueOf);
        if (A00.contains(str)) {
            qmv.A00(InterfaceC56058Rv6.A02, boolValueOf);
        }
        AbstractC93754aD.A13(context);
        qmv.A00(AbstractC53323QCf.A01, C18P.A0b(C1CO.A03(), 72340297375486677L));
        R5U r5uA00 = P35.A00(context, qmv);
        r5uA00.A02((AbstractC54465R6y) C272118f.A01(66328));
        AtomicLong atomicLong = C174388Cf.A03;
        r5uA00.A02(new C174388Cf(r5uA00, new C54421R5d()));
        r5uA00.A01(new C51678OxX(r5uA00), L6K.A00);
        r5uA00.A01(new C51672OxP(r5uA00, zA0V), InterfaceC56151Rwq.A00);
        r5uA00.A01(new C174808Dy(r5uA00), InterfaceC56131RwW.A00);
        r5uA00.A01(new C51671OxO(r5uA00), InterfaceC56147Rwm.A00);
        r5uA00.A01(new P2V(r5uA00), L6I.A00);
        P3F p3f = InterfaceC56140Rwf.A00;
        C51669OxM c51669OxM = new C51669OxM(r5uA00);
        c51669OxM.A00 = qhh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5uA00.A01(c51669OxM, p3f);
        r5uA00.A01(new C51667OxK(r5uA00), L6J.A01);
        r5uA00.A01(new C51665OxI(r5uA00), InterfaceC56149Rwo.A01);
        r5uA00.A01(new C51775P2g(r5uA00, zA0V, zA0V), InterfaceC56152Rwr.A00);
        r5uA00.A01(new C51772P2d(r5uA00), InterfaceC56145Rwk.A00);
        r5uA00.A01(new C51769P2a(r5uA00), InterfaceC56143Rwi.A01);
        r5uA00.A01(new P2N(r5uA00), InterfaceC56148Rwn.A01);
        r5uA00.A01(new C51664OxH(r5uA00), InterfaceC56150Rwp.A04);
        r5uA00.A01(new P2U(r5uA00), InterfaceC56128RwT.A00);
        r5uA00.A01(new P2M(r5uA00), InterfaceC56136Rwb.A00);
        return new R7L(r5uA00);
    }
}
