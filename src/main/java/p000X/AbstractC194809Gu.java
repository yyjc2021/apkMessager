package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Gu */
/* loaded from: classes5.dex */
public abstract class AbstractC194809Gu extends AbstractC878046y {
    public static final C21155AAl A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C21155AAl c21155AAl = new C21155AAl();
        c21155AAl.A0D = c1AeA0D;
        InterfaceC76673fl interfaceC76673fl = c1AeA0D.A00.A00;
        c21155AAl.A0M = C273318u.A03(interfaceC76673fl, 65552);
        c21155AAl.A0F = C273318u.A03(interfaceC76673fl, 69142);
        c21155AAl.A0E = AbstractC165607oQ.A0P();
        Context contextA00 = FbInjector.A00();
        c21155AAl.A05 = contextA00;
        c21155AAl.A0G = AbstractC165607oQ.A0O();
        c21155AAl.A0I = C273318u.A03(interfaceC76673fl, 16425);
        C24750yX.A0C(contextA00);
        c21155AAl.A0L = C27791Ba.A00(contextA00, 49494);
        c21155AAl.A0K = C273318u.A03(interfaceC76673fl, 69143);
        c21155AAl.A0H = C273318u.A03(interfaceC76673fl, 16401);
        C273418w.A0G(c21155AAl.A0F);
        Looper looper = (Looper) C273418w.A0D(c21155AAl.A0H);
        C24750yX.A0G(looper, 1);
        c21155AAl.A0N = new C8J4(contextA00, looper, true);
        c21155AAl.A0J = C273318u.A03(interfaceC76673fl, 69116);
        c21155AAl.A0T = new AtomicBoolean();
        FbUserSession fbUserSession = C19p.A07;
        c21155AAl.A0B = C273418w.A04(c21155AAl.A0M);
        c21155AAl.A02 = C18N.A0B(C1CO.A08(), 36593417715844582L);
        c21155AAl.A0O = new ADG(c21155AAl);
        c21155AAl.A0R = new APQ(c21155AAl);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21155AAl;
    }
}
