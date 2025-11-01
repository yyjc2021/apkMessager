package p000X;

import android.os.SystemClock;
import android.util.Base64;
import com.google.common.base.Supplier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: X.OhP */
/* loaded from: classes10.dex */
public final class C50943OhP implements Supplier {

    /* renamed from: $t */
    public final int f3071$t;

    public C50943OhP(int i) {
        this.f3071$t = i;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        switch (this.f3071$t) {
            case 0:
                byte[] bArr = new byte[12];
                C6N9.A09.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 1:
                return Long.valueOf(SystemClock.elapsedRealtime());
            case 2:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC51037Oiw("SingleSampleMediaPeriod", 2));
                C24750yX.A0C(executorServiceNewSingleThreadExecutor);
                return executorServiceNewSingleThreadExecutor;
            case 3:
                ExecutorService executorServiceNewSingleThreadExecutor2 = Executors.newSingleThreadExecutor(new ThreadFactoryC51037Oiw("Loader:ProgressiveMediaPeriod", 2));
                C24750yX.A0C(executorServiceNewSingleThreadExecutor2);
                return new C133156Nq(new C50939OhL(2), executorServiceNewSingleThreadExecutor2);
            default:
                return null;
        }
    }
}
