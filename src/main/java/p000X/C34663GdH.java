package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import java.util.concurrent.ExecutorService;

/* renamed from: X.GdH */
/* loaded from: classes7.dex */
public final class C34663GdH implements CallerContextable {
    public static final String __redex_internal_original_name = "UnseenCountFetchRunner";
    public C47g A00;
    public final BlueServiceOperationFactory A04 = AbstractC22359AkK.A0J();
    public final ExecutorService A06 = (ExecutorService) C272118f.A01(16414);
    public final C56Z A03 = (C56Z) C272118f.A01(98433);
    public final C2AO A05 = (C2AO) C272118f.A01(66068);
    public volatile boolean A07 = true;
    public final C273418w A01 = C273518x.A00(100111);
    public final C273418w A02 = C273318u.A00(101385);

    public final synchronized C47g A00(FbUserSession fbUserSession) {
        C47g c47g;
        C24750yX.A0G(fbUserSession, 0);
        c47g = this.A00;
        if (c47g == null) {
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), fbUserSession, CallerContext.A09(C34663GdH.class, __redex_internal_original_name), this.A04, "update_unseen_counts", -1517994465), true);
            this.A00 = c1ezA00;
            C1E6.A0E(ED8.A00(this, fbUserSession, 7), c1ezA00, this.A06);
            c47g = this.A00;
        }
        return c47g;
    }
}
