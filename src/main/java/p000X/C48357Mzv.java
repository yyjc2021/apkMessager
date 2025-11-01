package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mzv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48357Mzv {
    public C48213Mw2 A00;
    public C99424kh A01;
    public InterfaceC12750aj A02;

    public static final C45033LLb A00(C48357Mzv c48357Mzv, String str, String str2, String str3, String str4, boolean z) {
        C49872O1y c49872O1y;
        O20 o20;
        C48118Mu3 c48118Mu3 = new C48118Mu3();
        c48118Mu3.A02 = str;
        c48118Mu3.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC12750aj interfaceC12750aj = c48357Mzv.A02;
        C48398N2q c48398N2q = new C48398N2q(((N0Y) interfaceC12750aj.get()).A01(c48357Mzv.A00, c48357Mzv.A01), new C36872Heh(c48118Mu3, 24));
        FbW3CGraphApi fbW3CGraphApi = (FbW3CGraphApi) ((N0Y) interfaceC12750aj.get()).A04;
        FbUserSession fbUserSessionA03 = C1BN.A03();
        if (C18N.A1V(C1DO.A09, AbstractC93744aC.A0L(fbW3CGraphApi.A01.A00), 36311728009514822L)) {
            SettableFuture settableFutureA0f = C18N.A0f();
            AbstractC42681u7.A02(null, null, new C29020DlZ(fbW3CGraphApi, fbUserSessionA03, settableFutureA0f, str, str2, str3, str4, null, 0, z), AbstractC43061un.A01(AbstractC43031uk.A05(false)), 3);
            c49872O1y = new C49872O1y(fbW3CGraphApi.A08, settableFutureA0f);
            o20 = new O20(fbW3CGraphApi, 2);
        } else {
            SettableFuture settableFutureA02 = FbW3CGraphApi.A02(fbW3CGraphApi, str, str2, str3, str4);
            c49872O1y = new C49872O1y(fbW3CGraphApi.A08, ECI.A0o(((C185998pF) C273418w.A0D(fbW3CGraphApi.A02)).A00, new L7T((Function1) new OP2(fbW3CGraphApi, str3, str, str4, z), 17), settableFutureA02));
            o20 = new O20(fbW3CGraphApi, 1);
        }
        c49872O1y.A6q(o20);
        C48398N2q[] c48398N2qArr = {c48398N2q, new C48398N2q(c49872O1y, new C36872Heh(c48118Mu3, 25))};
        M7O m7o = new M7O();
        int i = 0;
        do {
            C48398N2q c48398N2q2 = c48398N2qArr[i];
            c48398N2q2.A00.A6q(new O21(c48398N2q2, m7o, 0));
            i++;
        } while (i < 2);
        return new C45033LLb(m7o);
    }

    public final String A01() {
        User userAwz = ((C4BJ) C273418w.A0D(((FbW3CGraphApi) ((N0Y) this.A02.get()).A04).A03)).Awz();
        return AbstractC44812L6r.A16(new M7X(userAwz != null ? userAwz.A17 : null).A02());
    }
}
