package p000X;

import android.view.ViewManager;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* renamed from: X.KVw */
/* loaded from: classes8.dex */
public final class RunnableC43048KVw implements Runnable {
    public static final String __redex_internal_original_name = "QPLOverlayUiController$attach$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41656JlF A01;
    public final /* synthetic */ C40219J5i A02;

    public RunnableC43048KVw(FbUserSession fbUserSession, C41656JlF c41656JlF, C40219J5i c40219J5i) {
        this.A02 = c40219J5i;
        this.A00 = fbUserSession;
        this.A01 = c41656JlF;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 2038, 264, -3);
        layoutParams.gravity = 80;
        C40219J5i c40219J5i = this.A02;
        ViewManager viewManager = (ViewManager) C273418w.A0D(c40219J5i.A03);
        LithoView lithoView = c40219J5i.A05;
        viewManager.addView(lithoView, layoutParams);
        FbUserSession fbUserSession = this.A00;
        C41656JlF c41656JlF = this.A01;
        JKY jky = c40219J5i.A00;
        C18P.A1J(fbUserSession, jky);
        ILS ils = new ILS();
        ils.A00 = fbUserSession;
        ils.A01 = c41656JlF;
        ils.A02 = jky;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(ils);
    }
}
