package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;

/* loaded from: classes7.dex */
public final class HBE implements Runnable {
    public static final String __redex_internal_original_name = "MessageRefreshExponentialBackoffManager$1";
    public final /* synthetic */ C34674GdS A00;

    public HBE(C34674GdS c34674GdS) {
        this.A00 = c34674GdS;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zA1P;
        C34674GdS c34674GdS = this.A00;
        CallerContext callerContext = C34674GdS.A0C;
        synchronized (c34674GdS) {
            c34674GdS.A0A = null;
            C33944Fyb c33944Fyb = c34674GdS.A09;
            int i = c34674GdS.A00;
            GBX gbx = c33944Fyb.A00;
            synchronized (gbx) {
                zA1P = AnonymousClass001.A1P(gbx.A00, i);
            }
            if (zA1P) {
                FbUserSession fbUserSession = c34674GdS.A04;
                C47g c47gA01 = ((N2G) C1C7.A04(fbUserSession, 131905)).A01(C1EO.A00(c34674GdS.A03, fbUserSession, C34674GdS.A0C, (BlueServiceOperationFactory) c34674GdS.A07.get(), C18M.A00(557), -295940619));
                c34674GdS.A05 = c47gA01;
                C1E6.A0C(c34674GdS.A06, new C30632EYr(c34674GdS, 0), c47gA01);
            }
        }
    }
}
