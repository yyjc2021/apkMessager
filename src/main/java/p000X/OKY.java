package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.analytics2.logger.legacy.uploader.HighPriUploadRetryReceiver;

/* loaded from: classes9.dex */
public final class OKY extends Thread {
    public static final String __redex_internal_original_name = "HighPriUploadRetryReceiver$1";
    public final /* synthetic */ BroadcastReceiver.PendingResult A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Intent A02;
    public final /* synthetic */ HighPriUploadRetryReceiver A03;

    public OKY(BroadcastReceiver.PendingResult pendingResult, Context context, Intent intent, HighPriUploadRetryReceiver highPriUploadRetryReceiver) {
        this.A03 = highPriUploadRetryReceiver;
        this.A02 = intent;
        this.A01 = context;
        this.A00 = pendingResult;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Bundle extras = this.A02.getExtras();
            Context context = this.A01;
            C99194kG c99194kGA00 = C99194kG.A00(context, extras);
            C80383oE c80383oEA00 = C80383oE.A00(context);
            String strA00 = AbstractC76793hO.A00(143);
            c80383oEA00.A06(new C99194kG(context, null, null, c99194kGA00.A06, new C99184kF(0L, 0L, strA00), strA00, c99194kGA00.A02), strA00);
            BroadcastReceiver.PendingResult pendingResult = this.A00;
            pendingResult.finish();
            AsyncBroadcastReceiverObserver.finish(pendingResult);
        } catch (MLR e) {
            C18960nH.A0J("HighPriUploadRetryReceiver", "Exception when scheduling high pri upload via alarm", e);
        }
    }
}
