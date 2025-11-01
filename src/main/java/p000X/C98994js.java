package p000X;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.orca.R;
import java.io.File;
import java.util.concurrent.Executor;

/* renamed from: X.4js */
/* loaded from: classes4.dex */
public final class C98994js extends BroadcastReceiver {
    public final /* synthetic */ C95394dR A00;

    public C98994js(C95394dR c95394dR) {
        this.A00 = c95394dR;
    }

    public static void A00(Context context, Intent intent, C98994js c98994js) {
        Parcelable parcelableExtra;
        int iA02;
        if (intent == null || (parcelableExtra = intent.getParcelableExtra("uploader_service_broadcast_auth_token")) == null) {
            return;
        }
        if (context.getPackageName().equals(((PendingIntent) parcelableExtra).getCreatorPackage())) {
            Bundle extras = intent.getExtras();
            int i = extras.getInt("job_id", -1);
            String string = extras.getString("hack_action");
            boolean z = extras.getBoolean("will_retry");
            C0SJ c0sjA00 = AbstractC100624mx.A00(extras.getStringArrayList("successful_processes"), extras.getStringArrayList("newest_files_uploaded"));
            if (i == -1) {
                throw AnonymousClass001.A0L("jobId = -1");
            }
            C95394dR c95394dR = c98994js.A00;
            if (i == R.id.jobscheduler_analytics2_micro_batch) {
                if (string != null) {
                    synchronized (c95394dR) {
                        if (c95394dR.A0B && "com.facebook.analytics2.logger.UPLOAD_NOW".equals(string)) {
                            C99174kE.A01().A04(c95394dR.A0E, c95394dR.A0H);
                        }
                    }
                    if (z) {
                        return;
                    }
                    synchronized (c95394dR) {
                        String str = c95394dR.A07;
                        if (str != null && str.equals(string)) {
                            c95394dR.A07 = null;
                        }
                    }
                } else if (z) {
                    return;
                } else {
                    C95394dR.A03(c95394dR);
                }
                String strA00 = AbstractC056202d.A00();
                if (strA00 == null || (iA02 = c0sjA00.A02(strA00)) < 0) {
                    return;
                }
                File file = (File) c0sjA00.A06(iA02);
                try {
                    synchronized (c95394dR) {
                        if (c95394dR.A0C) {
                            File file2 = c95394dR.A05;
                            if (file == null) {
                                if (file2 == null) {
                                    File file3 = c95394dR.A06;
                                    if (file == null ? !(file3 == null || file3.compareTo(file) <= 0) : file3 != null) {
                                        c95394dR.Blm();
                                    }
                                }
                                c95394dR.Blh();
                            } else {
                                if (file2 == null || file2.compareTo(file) <= 0) {
                                    File file32 = c95394dR.A06;
                                    if (file == null) {
                                        c95394dR.Blm();
                                    }
                                }
                                c95394dR.Blh();
                            }
                        }
                        c95394dR.A05 = null;
                        c95394dR.A06 = null;
                        c95394dR.A02 = null;
                    }
                } catch (NullPointerException e) {
                    if (!e.getMessage().contains("Attempt to invoke virtual method 'int com.android.server.job.controllers.JobStatus.getUid()' on a null object reference")) {
                        throw e;
                    }
                    C18960nH.A0S("MicroBatchUploadManager", e, "system error while performing catch-up scheduling");
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        int iA01 = C0DX.A01(1051680740);
        C95394dR c95394dR = this.A00;
        if (c95394dR.A0D) {
            final BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            AsyncBroadcastReceiverObserver.goAsync(this, pendingResultGoAsync);
            Executor executor = c95394dR.A08;
            executor.getClass();
            executor.execute(new Runnable() { // from class: X.OEP
                public static final String __redex_internal_original_name = "MicroBatchUploadManager$JobRanReceiver$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C98994js c98994js = this;
                    Context context2 = context;
                    Intent intent2 = intent;
                    BroadcastReceiver.PendingResult pendingResult = pendingResultGoAsync;
                    C98994js.A00(context2, intent2, c98994js);
                    if (pendingResult != null) {
                        pendingResult.finish();
                        AsyncBroadcastReceiverObserver.finish(pendingResult);
                    }
                }
            });
        } else {
            A00(context, intent, this);
        }
        C0DX.A0D(759936915, iA01, intent);
    }
}
