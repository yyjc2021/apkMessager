package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dho, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28851Dho implements Runnable {
    public static final String __redex_internal_original_name = "GQLProfileContextHelper$fetchProfileContextItems$critPathTask$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C84793wt A01;
    public final /* synthetic */ DHW A02;
    public final /* synthetic */ SettableFuture A03;

    public RunnableC28851Dho(FbUserSession fbUserSession, C84793wt c84793wt, DHW dhw, SettableFuture settableFuture) {
        this.A03 = settableFuture;
        this.A02 = dhw;
        this.A00 = fbUserSession;
        this.A01 = c84793wt;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettableFuture settableFuture = this.A03;
        DHW dhw = this.A02;
        FbUserSession fbUserSession = this.A00;
        C84793wt c84793wt = this.A01;
        C24750yX.A0F(c84793wt);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(dhw.A00);
        c84793wt.A0C(86400L);
        c0m4A0I.get();
        c84793wt.A0B(86400L);
        c84793wt.A01 = CallerContext.A06(dhw.getClass());
        settableFuture.setFuture(C2AA.A02(new C28510Dc0((Function1) new C29706Dwz(18, fbUserSession, dhw), 3), ((C1OB) AbstractC29061Hl.A06(fbUserSession, 16586)).A06(c84793wt), dhw.A04));
    }
}
