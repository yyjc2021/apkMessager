package p000X;

import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.quicksilver.webviewprocess.QuicksilverMainProcessWebView;

/* renamed from: X.DgJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28758DgJ implements Runnable {
    public static final String __redex_internal_original_name = "CoplayPlayerView$handleWebViewCrashRetry$1$onClick$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CoplayPlayerView A01;

    public RunnableC28758DgJ(FbUserSession fbUserSession, CoplayPlayerView coplayPlayerView) {
        this.A01 = coplayPlayerView;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CoplayPlayerView coplayPlayerView = this.A01;
        C27792D4l c27792D4lA02 = ((C22539AnJ) C273418w.A0D(coplayPlayerView.A0A)).A02(CO6.A0G, this.A00);
        c27792D4lA02.A01 = EnumC26023CNx.A06;
        c27792D4lA02.A00 = CO3.A0M;
        c27792D4lA02.A01();
        coplayPlayerView.A05 = new QuicksilverMainProcessWebView(AbstractC93734aB.A0B(coplayPlayerView));
        coplayPlayerView.A01();
        QuicksilverMainProcessWebView quicksilverMainProcessWebView = coplayPlayerView.A05;
        if (quicksilverMainProcessWebView != null) {
            quicksilverMainProcessWebView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
        coplayPlayerView.addView(coplayPlayerView.A05, 0);
        AbstractC93754aD.A17(coplayPlayerView.A02);
        C176248Ks c176248Ks = coplayPlayerView.A03;
        if (c176248Ks != null) {
            c176248Ks.A0P = false;
            C176248Ks.A03(c176248Ks);
        }
    }
}
