package p000X;

import com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon;
import java.util.Map;

/* renamed from: X.NeJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48972NeJ implements BackgroundSyncDaemon.LoginCallback {
    public static final C48972NeJ A00 = new C48972NeJ();

    @Override // com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon.LoginCallback
    public final void startLogin(String str, BackgroundSyncDaemon.CompleteLoginCallback completeLoginCallback, Map map) {
        C24750yX.A0I(str, completeLoginCallback);
        OZD ozd = NBW.A00;
        if (ozd == null) {
            throw AnonymousClass001.A0O();
        }
        C48974NeL c48974NeL = (C48974NeL) ozd;
        synchronized (c48974NeL) {
            C273418w.A0G(c48974NeL.A00);
            C18960nH.A0E("MsgrBackgroundSyncPluginImpl", "FbUserSession is null.");
            completeLoginCallback.completeLogin(null, null, null, null);
        }
    }
}
