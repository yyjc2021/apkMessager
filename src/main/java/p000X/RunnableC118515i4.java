package p000X;

import com.facebook.distribgw.client.p012di.AppStateSyncerProvider;

/* renamed from: X.5i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class RunnableC118515i4 implements Runnable {
    public static final String __redex_internal_original_name = "AppStateSyncerProvider$$ExternalSyntheticLambda1";
    public final /* synthetic */ AppStateSyncerProvider A00;

    public /* synthetic */ RunnableC118515i4(AppStateSyncerProvider appStateSyncerProvider) {
        this.A00 = appStateSyncerProvider;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppStateSyncerProvider appStateSyncerProvider = this.A00;
        try {
            C02M.A05("DGWAppStateSyncerNetworkConnectivityChanged", 1603620857);
            appStateSyncerProvider.A06.notifyNetworkStateChange(appStateSyncerProvider.A05.isNetworkConnected());
            C02M.A00(-1954074976);
        } catch (Throwable th) {
            C02M.A00(441619704);
            throw th;
        }
    }
}
