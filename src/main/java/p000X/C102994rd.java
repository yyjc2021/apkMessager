package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.4rd */
/* loaded from: classes4.dex */
public final class C102994rd implements ListenableFuture {
    public final C0St A00 = new C0St() { // from class: X.4re
        @Override // p000X.C0St
        public String A05() {
            C102984rc c102984rc = (C102984rc) this.A00.A01.get();
            if (c102984rc == null) {
                return "Completer object has been garbage collected, future will fail soon";
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("tag=[");
            sbA0k.append(c102984rc.A02);
            return AnonymousClass001.A0e("]", sbA0k);
        }
    };
    public final WeakReference A01;

    public C102994rd(C102984rc c102984rc) {
        this.A01 = new WeakReference(c102984rc);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.A00.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        C102984rc c102984rc = (C102984rc) this.A01.get();
        boolean zCancel = this.A00.cancel(z);
        if (zCancel && c102984rc != null) {
            c102984rc.A02 = null;
            c102984rc.A00 = null;
            c102984rc.A01.A06(null);
        }
        return zCancel;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.A00.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.A00.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.A00.isDone();
    }

    public String toString() {
        return this.A00.toString();
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.A00.get();
    }
}
