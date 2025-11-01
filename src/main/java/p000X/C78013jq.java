package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.facebook.distribgw.client.p012di.AppStateSyncerProvider;
import com.facebook.realtime.common.appstate.AppStateGetter;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.3jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78013jq implements InterfaceC09600Lq {
    public final /* synthetic */ AppStateSyncerProvider A00;

    public C78013jq(AppStateSyncerProvider appStateSyncerProvider) {
        this.A00 = appStateSyncerProvider;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        if (Build.VERSION.SDK_INT >= 33) {
            intentFilter.addAction("android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED");
        }
        return new ArrayList(Collections.singleton(intentFilter));
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        ((C1VQ) this.A00.A02.get()).A00().execute(new Runnable() { // from class: X.3WD
            public static final String __redex_internal_original_name = "AppStateSyncerProvider$DozeActionReceiver$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C78013jq c78013jq = this.A00;
                try {
                    C02M.A05("DGWAppStateSyncerDozeActionReceiverOnReceive", -1322407520);
                    AppStateSyncerProvider appStateSyncerProvider = c78013jq.A00;
                    AppStateGetter appStateGetter = appStateSyncerProvider.A05;
                    if (appStateGetter.mAppForegroundStateGetter.isAppForegrounded()) {
                        appStateSyncerProvider.A06.notifyForegroundStateChange(EnumC96494fX.A03);
                    } else if (appStateGetter.mAppForegroundStateGetter.isAppSuspended()) {
                        appStateSyncerProvider.A06.notifyForegroundStateChange(EnumC96494fX.A04);
                    } else {
                        appStateSyncerProvider.A06.notifyForegroundStateChange(EnumC96494fX.A02);
                    }
                    C02M.A00(1692413582);
                } catch (Throwable th) {
                    C02M.A00(-339096910);
                    throw th;
                }
            }
        });
    }
}
