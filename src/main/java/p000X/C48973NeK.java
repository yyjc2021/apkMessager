package p000X;

import com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon;

/* renamed from: X.NeK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48973NeK implements BackgroundSyncDaemon.LogoutCallback {
    public static final C48973NeK A00 = new C48973NeK();

    @Override // com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon.LogoutCallback
    public final void startLogout(String str, BackgroundSyncDaemon.CompleteLogoutCallback completeLogoutCallback) {
        C24750yX.A0I(str, completeLogoutCallback);
        OZD ozd = NBW.A00;
        if (ozd == null) {
            throw AnonymousClass001.A0O();
        }
        L72 l72 = new L72(completeLogoutCallback, 9);
        C48974NeL c48974NeL = (C48974NeL) ozd;
        synchronized (c48974NeL) {
            C273418w.A0G(c48974NeL.A00);
            C18960nH.A0E("MsgrBackgroundSyncPluginImpl", "FbUserSession is null.");
            l72.invoke();
        }
    }
}
