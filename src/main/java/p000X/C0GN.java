package p000X;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.os.AsyncTask;
import android.util.Log;

/* renamed from: X.0GN */
/* loaded from: classes.dex */
public final class C0GN extends JobServiceEngine implements C0T5 {
    public JobParameters A00;
    public final C0T3 A01;
    public final Object A02;

    @Override // android.app.job.JobServiceEngine
    public boolean onStartJob(JobParameters jobParameters) {
        this.A00 = jobParameters;
        C0T3 c0t3 = this.A01;
        if (c0t3.A00 != null) {
            return true;
        }
        C0JG c0jg = new AsyncTask() { // from class: X.0JG
            public C0JG() {
            }

            @Override // android.os.AsyncTask
            public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
                while (true) {
                    C0T3 c0t32 = c0t3;
                    C0T2 c0t2A04 = c0t32.A04();
                    if (c0t2A04 == null) {
                        return null;
                    }
                    c0t32.A05(c0t2A04.getIntent());
                    try {
                        c0t2A04.AH6();
                    } catch (SecurityException e) {
                        String message = e.getMessage();
                        if (message == null || !message.contains("Caller no longer running")) {
                            throw e;
                        }
                        Log.e("JobIntentService", "Captured a \"Caller no longer running\"", e);
                    }
                }
                throw e;
            }

            @Override // android.os.AsyncTask
            public /* bridge */ /* synthetic */ void onCancelled(Object obj) {
            }

            @Override // android.os.AsyncTask
            public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
            }
        };
        c0t3.A00 = c0jg;
        c0jg.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public boolean onStopJob(JobParameters jobParameters) {
        C0JG c0jg = this.A01.A00;
        if (c0jg != null) {
            c0jg.cancel(false);
        }
        synchronized (this.A02) {
            this.A00 = null;
        }
        return true;
    }

    public C0GN(C0T3 c0t3) {
        super(c0t3);
        this.A02 = new Object();
        this.A01 = c0t3;
    }
}
