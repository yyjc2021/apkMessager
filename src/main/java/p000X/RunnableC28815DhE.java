package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.DhE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28815DhE implements Runnable {
    public static final String __redex_internal_original_name = "CompareKeysFragment$setUpViewData$1$callback$1$onSuccess$2";
    public final /* synthetic */ B62 A00;
    public final /* synthetic */ List A01;
    public final /* synthetic */ Map A02;

    public RunnableC28815DhE(B62 b62, List list, Map map) {
        this.A00 = b62;
        this.A01 = list;
        this.A02 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B62 b62 = this.A00;
        List list = this.A01;
        Map map = this.A02;
        if (b62.getContext() != null) {
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(b62);
            LithoView lithoView = b62.A02;
            if (lithoView != null) {
                FbUserSession fbUserSession = b62.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                C26943Cm6 c26943Cm6 = new C26943Cm6(b62);
                C18Q.A0W(migColorSchemeA0V, list, map);
                C24510Bgx c24510Bgx = new C24510Bgx();
                c24510Bgx.A02 = migColorSchemeA0V;
                c24510Bgx.A03 = list;
                c24510Bgx.A04 = map;
                c24510Bgx.A00 = fbUserSession;
                c24510Bgx.A01 = c26943Cm6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24510Bgx);
            }
        }
    }
}
