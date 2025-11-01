package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R4Q implements InterfaceC21938Acx {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.InterfaceC21938Acx
    public C53710QYr BDH(FbUserSession fbUserSession, QYq qYq, C51701OyT c51701OyT, C174498Ct c174498Ct, R3L r3l, EffectItem effectItem, Integer num, boolean z) {
        C18O.A1M(fbUserSession, 0, num);
        ((AGZ) AbstractC93754aD.A0m(this.A01, fbUserSession, 67077)).A00();
        C48619NCr c48619NCr = C51692OyK.A01;
        Context context = this.A00;
        qYq.A00(c48619NCr, new C51692OyK(new C58795Tcn(context, C0RG.A00, 1, false)));
        R3P r3p = new R3P();
        r3p.setDeviceLocaleIdentifier(((C1D3) C273418w.A0D(this.A02)).A04().toString());
        C48619NCr c48619NCr2 = C51687OyE.A01;
        C51687OyE c51687OyE = new C51687OyE();
        c51687OyE.A00 = r3p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qYq.A00(c48619NCr2, c51687OyE);
        C48619NCr c48619NCr3 = C51686OyD.A01;
        QHI qhi = new QHI(context);
        C51686OyD c51686OyD = new C51686OyD();
        c51686OyD.A00 = qhi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        qYq.A00(c48619NCr3, c51686OyD);
        return ((R4R) C273418w.A0D(this.A03)).BDH(fbUserSession, qYq, c51701OyT, c174498Ct, r3l, effectItem, num, z);
    }
}
