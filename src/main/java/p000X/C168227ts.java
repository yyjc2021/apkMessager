package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168227ts {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public C168227ts(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 65701);
        this.A01 = C273518x.A00(68564);
    }

    public void A00(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(threadKey, 0);
        C143026mR c143026mR = (C143026mR) interfaceC164647mX.B09(C1296468p.A00);
        if ((c143026mR != null ? c143026mR.A00 : null) == C0RG.A01) {
            C877146l c877146l = (C877146l) C273418w.A0D(this.A00);
            String strA01 = ((C112785Qg) C273418w.A0D(this.A01)).A01(threadKey);
            String str = ((AbstractC187088rA) interfaceC164647mX).A08;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146l, 0);
            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
            int iA00 = AbstractC1070851f.A00("sendVisualMessageOpened", "mca");
            c1070751e.A00 = iA00;
            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new NsI(c1070751e, AbstractC1070851f.A01(null), c877146l, strA01, str, iA00), false), iA00);
        }
    }
}
