package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* renamed from: X.2fx */
/* loaded from: classes2.dex */
public final class C56552fx {
    public C475727j A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;

    public C56552fx(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273318u.A00(65947);
        this.A03 = C273518x.A00(49570);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 131905);
    }

    public static final void A00(Bundle bundle, FbUserSession fbUserSession, C56552fx c56552fx) {
        if (c56552fx.A00 == null) {
            C47g c47gA01 = ((N2G) C273418w.A0D(c56552fx.A02)).A01(((BlueServiceOperationFactory) C273418w.A0D(c56552fx.A01)).newInstance("ensure_sync", bundle, CallerContext.A0B("ThreadListSyncHelper"), fbUserSession));
            C63042tE c63042tE = new C63042tE(c56552fx, 2);
            c56552fx.A00 = new C475727j(c63042tE, c47gA01);
            C1E6.A0D(c63042tE, c47gA01);
        }
    }
}
