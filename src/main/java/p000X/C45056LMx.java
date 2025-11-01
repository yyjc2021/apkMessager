package p000X;

import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteWorkManagerImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.LMx */
/* loaded from: classes9.dex */
public final class C45056LMx extends MX6 {

    /* renamed from: $t */
    public final int f2719$t;
    public final Object A00;

    public C45056LMx(IWorkManagerImplCallback iWorkManagerImplCallback, RemoteWorkManagerImpl remoteWorkManagerImpl, ListenableFuture listenableFuture, Executor executor, int i) {
        this.f2719$t = i;
        this.A00 = remoteWorkManagerImpl;
        this.A02 = executor;
        super.A00 = iWorkManagerImplCallback;
        this.A01 = listenableFuture;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
