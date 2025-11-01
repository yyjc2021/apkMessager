package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.GFx */
/* loaded from: classes7.dex */
public final class C34274GFx {
    public static C32789Fbq A00(FbUserSession fbUserSession, C62082rd c62082rd, GLS gls, C34973GiR c34973GiR) {
        C24750yX.A0G(fbUserSession, 1);
        C32789Fbq c32789Fbq = new C32789Fbq();
        c32789Fbq.A00 = fbUserSession;
        c32789Fbq.A02 = gls;
        C0Js c0JsA0G = ECI.A0G();
        c32789Fbq.A01 = c0JsA0G;
        C1071251k c1071251kA00 = C1071251k.A00();
        c32789Fbq.A05 = c1071251kA00;
        c32789Fbq.A04 = new ELJ(c62082rd);
        gls.A03(c34973GiR, 1, 0L);
        C24750yX.A0G(c0JsA0G, 3);
        H95 h95 = new H95();
        h95.A00 = fbUserSession;
        h95.A02 = gls;
        h95.A01 = c0JsA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Gz9 gz9 = new Gz9();
        gz9.A01 = c1071251kA00;
        gz9.A00 = h95;
        gz9.A02 = new WeakHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32789Fbq.A03 = gz9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32789Fbq;
    }
}
