package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.F6k */
/* loaded from: classes7.dex */
public final class C32231F6k extends AbstractC32837Fd4 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C0K4 A0B;

    public static final void A00(C31762EsC c31762EsC, InterfaceC36349HPa interfaceC36349HPa, C32231F6k c32231F6k) {
        int i;
        boolean z = c31762EsC.A08;
        C877146l c877146l = (C877146l) C273418w.A0D(c32231F6k.A05);
        Long lA0c = C18O.A0c(c31762EsC.A07);
        String str = c31762EsC.A05;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        if (z) {
            int iA03 = AbstractC62092re.A03(c1070751eA07, "facebookBlockContact");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35684Gyh(c1070751eA07, c877146l, (Number) lA0c, str, iA03, 5), false), iA03);
            i = 33;
        } else {
            int iA032 = AbstractC62092re.A03(c1070751eA07, "facebookUnblockContact");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35684Gyh(c1070751eA07, c877146l, (Number) lA0c, str, iA032, 6), false), iA032);
            i = 34;
        }
        c1070751eA07.addResultCallback(new EDN(i, c31762EsC, interfaceC36349HPa, c32231F6k));
    }
}
