package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ODz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50139ODz implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverBannerController$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C46900MVl A02;

    public RunnableC50139ODz(FbUserSession fbUserSession, C46900MVl c46900MVl, int i) {
        this.A02 = c46900MVl;
        this.A00 = i;
        this.A01 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46900MVl c46900MVl = this.A02;
        C0M4 c0m4 = c46900MVl.A05;
        ((C37811Hxt) c0m4.get()).A00 = this.A00;
        ((C40191pC) c46900MVl.A03.get()).A09((AnonymousClass482) c0m4.get());
        new Handler().postDelayed(new RunnableC50011O8f(this), 3000L);
    }
}
