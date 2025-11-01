package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101914pP;

/* loaded from: classes4.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    public static final String A00 = C101804pE.A00("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(1184958104);
        C101804pE.A01();
        String str = A00;
        try {
            C101914pP c101914pPA00 = C101914pP.A00(context);
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            AsyncBroadcastReceiverObserver.goAsync(this, pendingResultGoAsync);
            synchronized (C101914pP.A0E) {
                BroadcastReceiver.PendingResult pendingResult = c101914pPA00.A00;
                if (pendingResult != null) {
                    pendingResult.finish();
                    AsyncBroadcastReceiverObserver.finish(pendingResult);
                }
                c101914pPA00.A00 = pendingResultGoAsync;
                if (c101914pPA00.A08) {
                    pendingResultGoAsync.finish();
                    AsyncBroadcastReceiverObserver.finish(pendingResultGoAsync);
                    c101914pPA00.A00 = null;
                }
            }
        } catch (IllegalStateException e) {
            C101804pE.A01();
            Log.e(str, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
        C0DX.A0D(634861243, iA01, intent);
    }
}
