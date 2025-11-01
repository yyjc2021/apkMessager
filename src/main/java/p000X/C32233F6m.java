package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.F6m */
/* loaded from: classes7.dex */
public final class C32233F6m extends GLE {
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

    public static final void A00(C31762EsC c31762EsC, InterfaceC36350HPb interfaceC36350HPb, C32233F6m c32233F6m) throws NumberFormatException {
        int i;
        long j = Long.parseLong(c31762EsC.A07);
        boolean z = c31762EsC.A08;
        C877146l c877146l = (C877146l) C273418w.A0D(c32233F6m.A05);
        Long lValueOf = Long.valueOf(j);
        String str = c31762EsC.A05;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146l.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        if (z) {
            int iA03 = AbstractC62092re.A03(c1070751eA07, "messageBlockContact");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35684Gyh(c1070751eA07, c877146l, (Number) lValueOf, str, iA03, 7), false), iA03);
            i = 38;
        } else {
            int iA032 = AbstractC62092re.A03(c1070751eA07, "messageUnblockContact");
            C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35684Gyh(c1070751eA07, c877146l, (Number) lValueOf, str, iA032, 8), false), iA032);
            i = 39;
        }
        c1070751eA07.addResultCallback(new EDN(i, interfaceC36350HPb, c31762EsC, c32233F6m));
    }
}
