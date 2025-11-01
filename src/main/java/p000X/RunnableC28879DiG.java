package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DiG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28879DiG implements Runnable {
    public static final String __redex_internal_original_name = "GroupUsersFragment$setUpViewData$1$1$onSuccess$2";
    public final /* synthetic */ CSR A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ B61 A02;
    public final /* synthetic */ List A03;
    public final /* synthetic */ Map A04;

    public RunnableC28879DiG(CSR csr, ThreadKey threadKey, B61 b61, List list, Map map) {
        this.A02 = b61;
        this.A00 = csr;
        this.A01 = threadKey;
        this.A03 = list;
        this.A04 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B61 b61 = this.A02;
        ThreadKey threadKey = this.A01;
        List list = this.A03;
        Map map = this.A04;
        if (b61.A02 != null) {
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b61);
            LithoView lithoView = b61.A02;
            if (lithoView != null) {
                FbUserSession fbUserSession = b61.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C26941Cm4 c26941Cm4 = new C26941Cm4(b61);
                AbstractC22363AkO.A1U(migColorSchemeA0V, list, threadKey, map);
                C24618Bih c24618Bih = new C24618Bih();
                c24618Bih.A03 = migColorSchemeA0V;
                c24618Bih.A04 = list;
                c24618Bih.A01 = threadKey;
                c24618Bih.A05 = map;
                c24618Bih.A00 = fbUserSession;
                c24618Bih.A02 = c26941Cm4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24618Bih);
            }
        }
    }
}
