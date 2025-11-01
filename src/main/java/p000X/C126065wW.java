package p000X;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.PowerManager;
import com.facebook.perf.background.BackgroundStartupDetector;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* renamed from: X.5wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126065wW extends BroadcastReceiver {
    public C126065wW(int i) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        int iA01 = C0DX.A01(-1029753270);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        C126085wY c126085wY = C126075wX.A02;
        C126075wX c126075wX = C126075wX.A03;
        if (c126075wX == null) {
            synchronized (c126085wY) {
                c126075wX = C126075wX.A03;
                if (c126075wX == null) {
                    c126075wX = new C126075wX(context);
                    C126075wX.A03 = c126075wX;
                }
            }
        }
        final Runnable runnable = new Runnable() { // from class: X.5wZ
            public static final String __redex_internal_original_name = "FoaFbnsReceiver$onReceive$1";

            @Override // java.lang.Runnable
            public final void run() {
                C110935If c110935If;
                C0NX c0nx;
                Context context2 = context;
                Intent intent2 = intent;
                if (!C24750yX.areEqual(intent2.getAction(), "com.facebook.rti.fbns.intent.RECEIVE")) {
                    intent2.getAction();
                    return;
                }
                if (!((C07890Cs) AbstractC07800Ch.A00).A00(intent2, new C072109v(context2, null, C072009u.A00, null)).BcY()) {
                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance != null) {
                        qPLInstance.markerAnnotate(875309620, AbstractC90014Hw.A00(intent2), "error", "Auth failed in FoaFbnsReceiver");
                        qPLInstance.markerEnd(875309620, AbstractC90014Hw.A00(intent2), (short) 3);
                        return;
                    }
                    return;
                }
                String stringExtra = intent2.getStringExtra("receive_type");
                if (stringExtra != null && stringExtra.hashCode() == 954925063 && stringExtra.equals("message")) {
                    if (C1YW.A00 == null && (c0nx = C1YW.A01) != null) {
                        c0nx.ACl("PushManager was not initialized before access", 817901599).report();
                    }
                    C32101Ya c32101Ya = C1YW.A00;
                    if (c32101Ya != null && (c110935If = (C110935If) c32101Ya.A08.getValue()) != null) {
                        PushInfraMetaData pushInfraMetaDataA01 = PushInfraMetaData.Companion.A01(intent2);
                        C110935If.A02(c110935If, pushInfraMetaDataA01);
                        QuickPerformanceLogger quickPerformanceLogger = c110935If.A04;
                        if (quickPerformanceLogger != null) {
                            quickPerformanceLogger.markerAnnotate(875309620, "is_background", BackgroundStartupDetector.Companion.A07());
                        }
                        MarkerEditor markerEditorA01 = C110935If.A01(c110935If, pushInfraMetaDataA01);
                        if (markerEditorA01 != null) {
                            markerEditorA01.annotate("push_channel", "FBNS");
                            markerEditorA01.point("received_start");
                        }
                        String stringExtra2 = intent2.getStringExtra("data");
                        String stringExtra3 = intent2.getStringExtra("bin");
                        String stringExtra4 = intent2.getStringExtra("job_id");
                        C110935If.A04(c110935If, new C110955Ih(c110935If.A00, pushInfraMetaDataA01, stringExtra2 != null ? new C110945Ig(stringExtra2) : null, stringExtra3 != null ? new C110945Ig(stringExtra3) : null, null, "FBNS", intent2.getStringExtra("extra_notification_id"), stringExtra4, intent2.getStringExtra("extra_notification_sender"), -1, -1, false, false, true));
                    }
                    String stringExtra5 = intent2.getStringExtra("extra_notification_sender");
                    String stringExtra6 = intent2.getStringExtra("extra_notification_id");
                    String stringExtra7 = intent2.getStringExtra("job_id");
                    Intent intent3 = new Intent("com.facebook.rti.intent.ACTION_NOTIFICATION_ACK");
                    intent3.putExtra("extra_notification_id", stringExtra6);
                    intent3.putExtra("extra_processor_completed", true);
                    if (stringExtra7 != null && stringExtra7.length() != 0) {
                        intent3.putExtra("job_id", stringExtra7);
                    }
                    intent3.setPackage(stringExtra5);
                    C072409y c072409y = new C072409y();
                    c072409y.A0D = true;
                    c072409y.A0B = context2.getPackageName();
                    PendingIntent pendingIntentA01 = c072409y.A01(context2, 0, 134217728);
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("auth_pending_intent", pendingIntentA01);
                    intent3.putExtra("auth_bundle", bundle);
                    context2.sendBroadcast(intent3);
                    QuickPerformanceLogger qPLInstance2 = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance2 != null) {
                        qPLInstance2.markerEnd(875309620, AbstractC90014Hw.A00(intent2), (short) 2);
                    }
                }
            }
        };
        PowerManager powerManager = c126075wX.A00;
        String strA0Z = AbstractC10760Rg.A0Z("push:", "FbFbnsWakefulExecutor");
        final PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, strA0Z);
        C0HQ.A02(wakeLockNewWakeLock, strA0Z);
        C0HT.A02(wakeLockNewWakeLock);
        wakeLockNewWakeLock.acquire(60000L);
        C0HQ.A01(wakeLockNewWakeLock, 60000L);
        c126075wX.A01.execute(new Runnable() { // from class: X.5wa
            public static final String __redex_internal_original_name = "FbFbnsWakefulExecutor$execute$1";

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } finally {
                    C0HT.A01(wakeLockNewWakeLock);
                }
            }
        });
        C0DX.A0D(-1569609037, iA01, intent);
    }

    public C126065wW() {
    }
}
