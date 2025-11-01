package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.jsi.module.JsiHeapInfo;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.NEl */
/* loaded from: classes9.dex */
public final class C48649NEl {
    public final Set A00 = C272118f.A02(386);
    public final Context A01 = FbInjector.A00();

    public static final C48649NEl A00() {
        return new C48649NEl();
    }

    public JsiHeapInfo A01() throws InterruptedException {
        JsiHeapInfo jsiHeapInfo = new JsiHeapInfo();
        C1BN.A0B();
        Set set = this.A00;
        CountDownLatch countDownLatch = new CountDownLatch(set.size());
        Iterator it = set.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("provideJsiInstrumentation");
        }
        try {
            countDownLatch.await();
            return jsiHeapInfo;
        } catch (InterruptedException e) {
            AbstractC19000nL.A04("JsiInstrumentationHelpers", "Thread interrupted while waiting for JSI instrumentation access", e);
            return jsiHeapInfo;
        }
    }
}
