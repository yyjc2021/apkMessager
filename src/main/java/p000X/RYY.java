package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RYY implements InterfaceC12750aj {
    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        RYE rye = new RYE();
        rye.A00 = executorServiceNewSingleThreadExecutor;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rye;
    }
}
