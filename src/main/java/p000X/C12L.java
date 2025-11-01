package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.12L */
/* loaded from: classes.dex */
public abstract class C12L extends C12K {
    public Handler A00;

    @Override // p000X.C12K, java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        if (Looper.myLooper() != this.A00.getLooper() || isDone()) {
            return super.get(j, timeUnit);
        }
        throw AnonymousClass001.A0P("Must not call get() function from this Handler thread. Will deadlock!");
    }

    @Override // p000X.C12K, java.util.concurrent.Future
    public Object get() {
        if (Looper.myLooper() == this.A00.getLooper() && !isDone()) {
            throw AnonymousClass001.A0P("Must not call get() function from this Handler thread. Will deadlock!");
        }
        return super.get();
    }
}
