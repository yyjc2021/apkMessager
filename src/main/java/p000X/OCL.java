package p000X;

import android.os.AsyncTask;

/* loaded from: classes9.dex */
public final class OCL implements Runnable {
    public static final String __redex_internal_original_name = "UIQRReportGenerator$1";
    public final /* synthetic */ LHZ A00;
    public final /* synthetic */ NDZ A01;

    public OCL(LHZ lhz, NDZ ndz) {
        this.A01 = ndz;
        this.A00 = lhz;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }
}
