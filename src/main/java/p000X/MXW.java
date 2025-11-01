package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebookpay.logging.FBPayLoggerData;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MXW {
    public Context A00;
    public C273418w A01;
    public InterfaceC50570OZf A02;
    public Map A03;

    public C49872O1y A00(C0TY c0ty, FBPayLoggerData fBPayLoggerData, String str) {
        boolean zA0Q = C24750yX.A0Q(0, str, fBPayLoggerData);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A01);
        Map map = this.A03;
        C48330MzP c48330MzP = (C48330MzP) map.get(str);
        if (c48330MzP == null) {
            Context context = this.A00;
            InterfaceC50570OZf interfaceC50570OZf = this.A02;
            C24750yX.A0H(context, zA0Q ? 1 : 0, interfaceC50570OZf);
            c48330MzP = new C48330MzP();
            c48330MzP.A00 = context;
            c48330MzP.A01 = interfaceC50570OZf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(str, c48330MzP);
        }
        return c48330MzP.A00(c0ty, fbUserSessionA04, fBPayLoggerData, str, false);
    }
}
