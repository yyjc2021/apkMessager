package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messagingconnectivitylogger.mclapplayerdataprovider.MCLAppLayerDataProvider;
import com.facebook.messagingconnectivitylogger.mclbase.MessagingConnectivityLogger;

/* renamed from: X.HFf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36115HFf implements Runnable {
    public static final RunnableC36115HFf A00 = new RunnableC36115HFf();
    public static final String __redex_internal_original_name = "MCLAppJobDelegate$foregrounded$1";

    @Override // java.lang.Runnable
    public final void run() {
        MessagingConnectivityLogger.setAppTrigger("UI");
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (C18N.A1X(C1CO.A03(), 72343192184039097L)) {
            C20050pB.loadLibrary("mclapplayerdataprovider-jni");
            MCLAppLayerDataProvider.instance.initializeNative();
            GGK.A00("UI");
        }
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA02;
        MessagingConnectivityLogger.onAppForegrounded(fbUserSessionImpl.A04 ? "" : fbUserSessionImpl.A00);
    }
}
