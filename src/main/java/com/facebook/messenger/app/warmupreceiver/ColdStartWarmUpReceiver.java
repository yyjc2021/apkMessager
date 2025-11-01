package com.facebook.messenger.app.warmupreceiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messenger.app.warmupreceiver.ColdStartWarmUpReceiver;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC272018e;
import p000X.C0DX;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class ColdStartWarmUpReceiver extends BroadcastReceiver {
    public volatile BroadcastReceiver.PendingResult A00 = null;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(552593461);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        final long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36604163723238501L);
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        AsyncBroadcastReceiverObserver.goAsync(this, pendingResultGoAsync);
        this.A00 = pendingResultGoAsync;
        new Thread(new Runnable() { // from class: X.2Cg
            public static final String __redex_internal_original_name = "ColdStartWarmUpReceiver$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                BroadcastReceiver.PendingResult pendingResult;
                ColdStartWarmUpReceiver coldStartWarmUpReceiver = this.A01;
                long j = jAxI;
                try {
                    if (j == -1) {
                        pendingResult = coldStartWarmUpReceiver.A00;
                        if (pendingResult == null) {
                            return;
                        }
                    } else {
                        try {
                            Thread.sleep(j);
                        } catch (InterruptedException unused) {
                        } catch (Throwable th) {
                            try {
                                BroadcastReceiver.PendingResult pendingResult2 = coldStartWarmUpReceiver.A00;
                                if (pendingResult2 != null) {
                                    pendingResult2.finish();
                                    AsyncBroadcastReceiverObserver.finish(pendingResult2);
                                }
                            } catch (IllegalStateException unused2) {
                            }
                            throw th;
                        }
                        pendingResult = coldStartWarmUpReceiver.A00;
                        if (pendingResult == null) {
                            return;
                        }
                    }
                    pendingResult.finish();
                    AsyncBroadcastReceiverObserver.finish(pendingResult);
                } catch (IllegalStateException unused3) {
                }
            }
        }).start();
        C0DX.A0D(-1854485952, iA01, intent);
    }
}
