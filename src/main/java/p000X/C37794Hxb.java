package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBloksLogin;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.concurrent.TimeUnit;

/* renamed from: X.Hxb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37794Hxb extends MYP {
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ AccountLoginSegueBloksLogin A02;
    public final /* synthetic */ C41681Jlg A03;
    public final /* synthetic */ JXA A04;
    public final /* synthetic */ QuickPerformanceLogger A05;
    public final /* synthetic */ JP6 A06;
    public final /* synthetic */ Runnable A07;

    public C37794Hxb(Activity activity, FbUserSession fbUserSession, AccountLoginSegueBloksLogin accountLoginSegueBloksLogin, C41681Jlg c41681Jlg, JXA jxa, QuickPerformanceLogger quickPerformanceLogger, JP6 jp6, Runnable runnable) {
        this.A02 = accountLoginSegueBloksLogin;
        this.A05 = quickPerformanceLogger;
        this.A04 = jxa;
        this.A03 = c41681Jlg;
        this.A00 = activity;
        this.A06 = jp6;
        this.A01 = fbUserSession;
        this.A07 = runnable;
    }

    @Override // p000X.MYP
    public void A00() {
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        quickPerformanceLogger.markerPoint(896612552, "request_login_screen_end");
        JXA jxa = this.A04;
        Runnable runnable = jxa.A06;
        if (runnable != null) {
            jxa.A01.removeCallbacks(runnable);
        }
        C41681Jlg c41681Jlg = this.A03;
        if (!C41681Jlg.A01(c41681Jlg)) {
            JSS jss = c41681Jlg.A01;
            jss.A01.post(new KQZ(jss));
        }
        this.A00.finish();
        AbstractC85643yp.A01(quickPerformanceLogger, C0RG.A0N, ConstantsKt.CAMERA_ID_BACK, TimeUnit.NANOSECONDS, 896612552, 0);
    }

    @Override // p000X.MYP
    public void A01(Throwable th) {
        if (this.A06.A00.A00.A01.get()) {
            return;
        }
        QuickPerformanceLogger quickPerformanceLogger = this.A05;
        quickPerformanceLogger.markerPoint(896612552, "request_login_screen_end");
        JXA jxa = this.A04;
        Runnable runnable = jxa.A06;
        if (runnable != null) {
            jxa.A01.removeCallbacks(runnable);
        }
        AbstractC85643yp.A01(quickPerformanceLogger, C0RG.A0N, ConstantsKt.CAMERA_ID_BACK, TimeUnit.NANOSECONDS, 896612552, 0);
        quickPerformanceLogger.markerAnnotate(896612552, "failure_reason", (th == null || th.getMessage() == null) ? XplatRemoteAsset.UNKNOWN : th.getMessage());
        FbUserSession fbUserSession = this.A01;
        if (JXA.A00(jxa)) {
            jxa.A01(fbUserSession, "failure");
        } else {
            this.A03.A02(this.A07);
            quickPerformanceLogger.markerEnd(896612552, (short) 3);
        }
    }
}
