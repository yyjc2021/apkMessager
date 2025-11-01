package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.host.camera.HeraMessengerLiteCameraCoordinator;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraCallManager;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHost;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* loaded from: classes10.dex */
public final class QYh {
    public Context A00;
    public R7L A01;
    public QKn A02;
    public C273418w A03;
    public C273418w A04;

    public static final boolean A00(QYh qYh) {
        C51176Olb c51176OlbA00;
        C95764e4 c95764e4 = (C95764e4) C273418w.A0D(qYh.A04);
        if (c95764e4 == null || c95764e4.A00() == null) {
            return false;
        }
        C95764e4 c95764e42 = (C95764e4) C273418w.A0D(qYh.A04);
        return c95764e42 == null || (c51176OlbA00 = c95764e42.A00()) == null || c51176OlbA00.A06();
    }

    public static final boolean A01(QYh qYh) {
        C51176Olb c51176OlbA00;
        IHeraCallManager callManager;
        if (A00(qYh)) {
            C95764e4 c95764e4 = (C95764e4) C273418w.A0D(qYh.A04);
            if (c95764e4 == null || (c51176OlbA00 = c95764e4.A00()) == null || !c51176OlbA00.A06()) {
                WarpLog.Companion.m486w("WearableCameraController", "WARP Plugin not initialized", (Throwable) null);
            } else {
                IHeraHost iHeraHostA02 = c51176OlbA00.A02();
                if (iHeraHostA02 != null && (callManager = iHeraHostA02.getCallManager()) != null) {
                    return callManager.isWearableCameraEnabled();
                }
            }
        }
        return false;
    }

    public final void A02() {
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
        C272118f.A01(66143);
        if (A00(this)) {
            HeraMessengerLiteCameraCoordinator.INSTANCE.onLiteCameraStopped(fbUserSessionA04);
        }
    }
}
