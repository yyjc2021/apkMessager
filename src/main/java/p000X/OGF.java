package p000X;

import android.content.Intent;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class OGF implements Runnable {
    public static final String __redex_internal_original_name = "SystemAlarmDispatcher$AddRunnable";
    public final int A00;
    public final Intent A01;
    public final C48920NdM A02;

    public OGF(Intent dispatcher, C48920NdM intent, int startId) {
        this.A02 = intent;
        this.A01 = dispatcher;
        this.A00 = startId;
    }

    public static void A00(Intent intent, C48920NdM c48920NdM, Executor executor, int i) {
        executor.execute(new OGF(intent, c48920NdM, i));
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A02.A02(this.A01, this.A00);
    }
}
