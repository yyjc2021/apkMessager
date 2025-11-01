package p000X;

import android.os.Handler;
import java.util.concurrent.Callable;

/* renamed from: X.RKf */
/* loaded from: classes10.dex */
public final class RunnableC54722RKf implements Runnable {
    public static final String __redex_internal_original_name = "RequestExecutor$ReplyRunnable";
    public Handler A00;
    public C0U1 A01;
    public Callable A02;

    @Override // java.lang.Runnable
    public void run() throws Exception {
        Object objCall;
        try {
            objCall = this.A02.call();
        } catch (Exception unused) {
            objCall = null;
        }
        this.A00.post(new RunnableC54906RSl(this, this.A01, objCall));
    }
}
