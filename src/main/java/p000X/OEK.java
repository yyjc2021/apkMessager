package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes9.dex */
public final class OEK implements Runnable {
    public static final String __redex_internal_original_name = "CarrierSignalConfigFetcher$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ OX7 A01;
    public final /* synthetic */ MRW A02;

    public OEK(FbUserSession fbUserSession, OX7 ox7, MRW mrw) {
        this.A02 = mrw;
        this.A00 = fbUserSession;
        this.A01 = ox7;
    }

    @Override // java.lang.Runnable
    public void run() {
        MRW mrw = this.A02;
        AbstractC272018e.A09(mrw.A01, 66026);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45853LlI.class, null, "FetchCarrierSignalConfigV2GraphQL", null, "fbandroid", null, 1836759423, 0, 4120031868L, 4120031868L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1OB c1obA02 = C1O9.A02(this.A00);
        AbstractC93734aB.A1N(c84793wtA0F, 453586272481763L);
        SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA0F);
        C1E6.A0C(mrw.A00, new C45184LWe(this.A01, mrw, 15), settableFutureA06);
    }
}
