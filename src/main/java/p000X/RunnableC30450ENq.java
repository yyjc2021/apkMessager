package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ENq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC30450ENq implements Runnable {
    public static final String __redex_internal_original_name = "BuyerViewCatalogEntrypointVisibilityFetcher$fetchEntrypointVisibility$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C30449ENp A01;
    public final /* synthetic */ Function1 A02;
    public final /* synthetic */ C03G A03;

    public RunnableC30450ENq(FbUserSession fbUserSession, C30449ENp c30449ENp, Function1 function1, C03G c03g) {
        this.A01 = c30449ENp;
        this.A00 = fbUserSession;
        this.A03 = c03g;
        this.A02 = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C30449ENp c30449ENp = this.A01;
        C5LB c5lbA0d = ECH.A0d(c30449ENp.A03);
        FbUserSession fbUserSession = this.A00;
        C273418w.A0G(c30449ENp.A02);
        c5lbA0d.A04(new ED5(this.A02, 3), AbstractC119455kA.A00(C1O9.A02(fbUserSession).A06((InterfaceC89604Fx) this.A03.element)), "bmc_conversion_foundations_buyer_view_catalog_entry");
    }
}
