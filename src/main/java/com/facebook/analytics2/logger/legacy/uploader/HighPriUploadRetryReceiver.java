package com.facebook.analytics2.logger.legacy.uploader;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C07950Cz;
import p000X.C0DX;
import p000X.OKY;

/* loaded from: classes9.dex */
public class HighPriUploadRetryReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(393819729);
        if (!C07950Cz.A03().A04(context, intent, this)) {
            i = -1841735270;
        } else if (AnonymousClass001.A1W(AbstractC76793hO.A00(143), intent)) {
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            AsyncBroadcastReceiverObserver.goAsync(this, pendingResultGoAsync);
            new OKY(pendingResultGoAsync, context, intent, this).start();
            i = -1107968825;
        } else {
            i = -1061341555;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
