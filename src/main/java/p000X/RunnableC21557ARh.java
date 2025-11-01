package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.exoserviceclient.FbVpsController;

/* renamed from: X.ARh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21557ARh implements Runnable {
    public static final String __redex_internal_original_name = "VideoServiceAppStateListener$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C97004gW A01;

    public RunnableC21557ARh(FbUserSession fbUserSession, C97004gW c97004gW) {
        this.A01 = c97004gW;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        C97004gW c97004gW = this.A01;
        try {
            ((FbVpsController) C272118f.A01(49291)).A0D();
        } catch (SecurityException e) {
            C18N.A0I(c97004gW.A02).softReport(AbstractC93724aA.A00(910), "Unable to start VideoPlayerService", e);
        }
    }
}
