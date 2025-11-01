package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;

/* loaded from: classes8.dex */
public final class JW7 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LiveLocationForegroundService A01;

    public JW7(FbUserSession fbUserSession, LiveLocationForegroundService liveLocationForegroundService) {
        this.A01 = liveLocationForegroundService;
        this.A00 = fbUserSession;
    }

    public void A00() {
        LiveLocationForegroundService liveLocationForegroundService = this.A01;
        try {
            try {
                AbstractC07770Ce.A05(liveLocationForegroundService);
            } catch (Exception e) {
                C18960nH.A0Q("LiveLocationForegroundService", e, "Failed to stop service.");
            }
        } finally {
            liveLocationForegroundService.stopSelf();
        }
    }
}
