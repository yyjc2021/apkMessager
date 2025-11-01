package p000X;

import android.os.SystemClock;
import com.facebook.workmanager.C0371x42b8ace;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* renamed from: X.OFd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50169OFd implements Runnable {
    public static final String __redex_internal_original_name = "LoggingWorkManagerConfigurationUtil$configuration$4$createWorker$1$startWork$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C0371x42b8ace A02;
    public final /* synthetic */ ListenableFuture A03;
    public final /* synthetic */ String A04;

    public RunnableC50169OFd(C273418w c273418w, C0371x42b8ace c0371x42b8ace, ListenableFuture listenableFuture, String str, long j) {
        this.A03 = listenableFuture;
        this.A00 = j;
        this.A04 = str;
        this.A02 = c0371x42b8ace;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MWH mwh = (MWH) this.A03.get();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.A00;
            String str = this.A04;
            C101854pJ c101854pJA00 = mwh.A00();
            C24750yX.A0C(c101854pJA00);
            String strA01 = (c101854pJA00 == C101854pJ.A01 || c101854pJA00.A01("reason") == null) ? null : c101854pJA00.A01("reason");
            boolean z = mwh instanceof C111405Ki;
            String strA00 = AbstractC93724aA.A00(1714);
            if (z) {
                C273418w.A0C(this.A01).markEventBuilder(4000909, "log_scheduled_work_success").annotate("worker_elapsed_time", jElapsedRealtime).annotate(strA00, str).annotate("worker_result_reason", strA01).setActionId((short) 2).report();
                return;
            }
            if (mwh instanceof C45051LMe) {
                C273418w.A0C(this.A01).markEventBuilder(4000909, "log_scheduled_work_failure").annotate("worker_elapsed_time", jElapsedRealtime).annotate(strA00, str).annotate("worker_result_reason", strA01).setActionId((short) 3).report();
                return;
            }
            if (mwh instanceof C45050LMd) {
                int iHashCode = this.A02.mWorkerParams.A09.hashCode();
                C0M4 c0m4 = this.A01.A00;
                if (!C18N.A0W(c0m4).isMarkerOn(4000909, iHashCode)) {
                    C18N.A0W(c0m4).markEventBuilder(4000909, "log_scheduled_work_retry").annotate("worker_elapsed_time", jElapsedRealtime).annotate(strA00, str).annotate("worker_result_reason", strA01).setActionId((short) 4).report();
                    return;
                }
                C18N.A0W(c0m4).markerAnnotate(4000909, iHashCode, "worker_elapsed_time", jElapsedRealtime);
                C18N.A0W(c0m4).markerAnnotate(4000909, iHashCode, strA00, str);
                C18N.A0W(c0m4).markerEnd(4000909, iHashCode, (short) 4);
            }
        } catch (InterruptedException e) {
            throw AnonymousClass001.A0U(e);
        } catch (ExecutionException e2) {
            throw AnonymousClass001.A0U(e2);
        }
    }
}
