package androidx.work.multiprocess;

import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC102974rb;
import p000X.AbstractC44838L7w;
import p000X.C101804pE;
import p000X.C48867NcO;

/* loaded from: classes9.dex */
public abstract class RemoteListenableWorker extends AbstractC44838L7w {
    public static final String A00 = C101804pE.A00("RemoteListenableWorker");

    @Override // p000X.AbstractC44838L7w
    public final ListenableFuture startWork() {
        return AbstractC102974rb.A00(new C48867NcO(1));
    }
}
