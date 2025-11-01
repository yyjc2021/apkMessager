package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayProgressView;
import redex.C$StoreFenceHelper;

/* renamed from: X.DgK */
/* loaded from: classes6.dex */
public final class RunnableC28759DgK implements Runnable {
    public static final String __redex_internal_original_name = "CoplayPlayerView$showReloadGameUIDelayed$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CoplayPlayerView A01;

    public RunnableC28759DgK(FbUserSession fbUserSession, CoplayPlayerView coplayPlayerView) {
        this.A01 = coplayPlayerView;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LithoView lithoView;
        CoplayPlayerView coplayPlayerView = this.A01;
        FbUserSession fbUserSession = this.A00;
        C27792D4l c27792D4lA03 = ((C22539AnJ) C273418w.A0D(coplayPlayerView.A0A)).A03(fbUserSession);
        c27792D4lA03.A01 = EnumC26023CNx.A06;
        c27792D4lA03.A00 = CO3.A0M;
        c27792D4lA03.A01();
        CoplayProgressView coplayProgressView = coplayPlayerView.A04;
        if (coplayProgressView != null) {
            C176248Ks c176248Ks = coplayPlayerView.A03;
            if (coplayProgressView.A03 == null || c176248Ks == null || (lithoView = coplayProgressView.A00) == null) {
                return;
            }
            lithoView.setVisibility(0);
            String str = coplayProgressView.A03;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            C24276BdB c24276BdB = new C24276BdB();
            c24276BdB.A00 = fbUserSession;
            c24276BdB.A02 = str;
            c24276BdB.A01 = c176248Ks;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24276BdB);
        }
    }
}
