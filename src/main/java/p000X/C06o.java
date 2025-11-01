package p000X;

import android.os.ConditionVariable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.06o, reason: invalid class name */
/* loaded from: classes.dex */
public final class C06o {
    public final ExecutorService A01;
    public final ConditionVariable A00 = new ConditionVariable(true);
    public final AtomicBoolean A02 = new AtomicBoolean(false);
    public final AtomicLong A03 = new AtomicLong(-1);

    public C06o() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C24750yX.A0C(executorServiceNewSingleThreadExecutor);
        this.A01 = executorServiceNewSingleThreadExecutor;
    }
}
