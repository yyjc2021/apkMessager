package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class HWe implements Runnable {
    public static final String __redex_internal_original_name = "PlaybackControllerImpl$registerHeadsetPlugReceiverAsync$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C51056OjJ A01;

    public HWe(FbUserSession fbUserSession, C51056OjJ c51056OjJ) {
        this.A01 = c51056OjJ;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C51056OjJ c51056OjJ = this.A01;
            FbUserSession fbUserSession = this.A00;
            if (c51056OjJ.A05 == null) {
                c51056OjJ.A05 = new C08100Dq(new C51096Ojy(fbUserSession, c51056OjJ));
            }
            Context context = c51056OjJ.A03;
            C09a.A00();
            C08100Dq c08100Dq = c51056OjJ.A05;
            if (c08100Dq == null) {
                C24750yX.A0O("headsetPlugReceiver");
                throw C0RU.createAndThrow();
            }
            C23940wd.A04(context, c08100Dq);
        } catch (IllegalArgumentException | RuntimeException unused) {
        }
    }
}
