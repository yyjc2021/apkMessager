package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GQY {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C0NX A05;

    public static final C877146l A00(GQY gqy) {
        return (C877146l) C273418w.A0D(gqy.A03);
    }

    public static final C112785Qg A01(GQY gqy) {
        return (C112785Qg) C273418w.A0D(gqy.A04);
    }

    public static final void A02(GQY gqy, String str) {
        C27U c27u = (C27U) C272118f.A01(16750);
        C31461Sv c31461Sv = (C31461Sv) C272118f.A01(67816);
        FbNetworkManager fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
        InterfaceC09250Jq interfaceC09250JqACl = gqy.A05.ACl(str, 752359525);
        interfaceC09250JqACl.A8c("TAG", "MsysSdkMutationService");
        ECL.A0I(fbNetworkManager, c31461Sv, c27u, interfaceC09250JqACl);
    }

    public final void A03(ThreadKey threadKey) {
        C877146l c877146lA00 = A00(this);
        String strA01 = A01(this).A01(threadKey);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146lA00.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "ignoreThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C35648Gwx(c877146lA00, c1070751eA07, strA01, iA03, 1), false), iA03);
        ECr.A01(c1070751eA07, this, 70);
    }

    public final void A04(ThreadKey threadKey, Long l) {
        C24750yX.A0G(threadKey, 0);
        C877146l c877146lA00 = A00(this);
        String strA01 = A01(this).A01(threadKey);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146lA00, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "updateImageForThreadWithThreadIdentifier");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C35684Gyh(c1070751eA07, c877146lA00, (Number) l, strA01, iA03, 4), false), iA03);
        ECr.A01(c1070751eA07, this, 71);
    }
}
