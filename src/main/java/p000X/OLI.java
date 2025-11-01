package p000X;

import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* loaded from: classes9.dex */
public final class OLI extends FutureTask {
    public final /* synthetic */ OGJ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLI(OGJ ogj, Callable callable) {
        super(callable);
        this.A00 = ogj;
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        try {
            Object obj = get();
            OGJ ogj = this.A00;
            if (ogj.A02.get()) {
                return;
            }
            ogj.A00(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            OGJ ogj2 = this.A00;
            if (ogj2.A02.get()) {
                return;
            }
            ogj2.A00(null);
        } catch (ExecutionException e2) {
            throw C18N.A0r("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            throw C18N.A0r("An error occurred while executing doInBackground()", th);
        }
    }
}
