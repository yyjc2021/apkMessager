package p000X;

import androidx.work.multiprocess.IWorkManagerImplCallback;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MX6 {
    public IWorkManagerImplCallback A00;
    public ListenableFuture A01;
    public Executor A02;

    public void A00() {
        ListenableFuture listenableFuture = this.A01;
        OGK ogk = new OGK();
        ogk.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        listenableFuture.addListener(ogk, this.A02);
    }
}
