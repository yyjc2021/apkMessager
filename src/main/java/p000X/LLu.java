package p000X;

import android.os.AsyncTask;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* loaded from: classes9.dex */
public final class LLu extends C0YU implements OSK {
    public Set A00;
    public Semaphore A01;
    public Executor A02;
    public volatile OGJ A03;
    public volatile OGJ A04;

    @Override // p000X.C0YU
    public void A01() {
        if (this.A04 != null) {
            if (!this.A05) {
                super.A03 = true;
            }
            if (this.A03 == null) {
                OGJ ogj = this.A04;
                ogj.A01.set(true);
                if (ogj.A00.cancel(false)) {
                    this.A03 = this.A04;
                }
            }
            this.A04 = null;
        }
    }

    @Override // p000X.C0YU
    public final void A02() {
        this.A01.drainPermits();
        A00();
        this.A04 = new OGJ(this);
        A04();
    }

    @Override // p000X.C0YU
    @Deprecated
    public void A03(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.A03(str, fileDescriptor, printWriter, strArr);
        if (this.A04 != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.A04);
            printWriter.print(" waiting=");
            printWriter.println(false);
        }
        if (this.A03 != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.A03);
            printWriter.print(" waiting=");
            printWriter.println(false);
        }
    }

    public void A04() {
        if (this.A03 != null || this.A04 == null) {
            return;
        }
        if (this.A02 == null) {
            this.A02 = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        OGJ ogj = this.A04;
        Executor executor = this.A02;
        if (ogj.A03 == C0RG.A00) {
            ogj.A03 = C0RG.A01;
            executor.execute(ogj.A00);
            return;
        }
        int iIntValue = ogj.A03.intValue();
        if (iIntValue == 1) {
            throw AnonymousClass001.A0P("Cannot execute task: the task is already running.");
        }
        if (iIntValue == 2) {
            throw AnonymousClass001.A0P("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw AnonymousClass001.A0P("We should never reach this state");
    }
}
