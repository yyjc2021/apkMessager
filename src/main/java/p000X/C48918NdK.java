package p000X;

import android.content.Context;
import androidx.work.multiprocess.RemoteExecuteKt;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import java.util.concurrent.Executor;

/* renamed from: X.NdK */
/* loaded from: classes9.dex */
public final class C48918NdK implements InterfaceC50426OSe {
    @Override // p000X.InterfaceC50426OSe
    public ListenableFuture CzG(Context context, C48402N2u c48402N2u, UUID uuid) {
        RemoteWorkManagerClient remoteWorkManagerClientA01 = RemoteWorkManagerClient.A01(context);
        C48928NdX c48928NdX = new C48928NdX(c48402N2u, remoteWorkManagerClientA01, uuid.toString());
        C45055LMw c45055LMwA00 = RemoteWorkManagerClient.A00(remoteWorkManagerClientA01);
        O9v o9v = new O9v(remoteWorkManagerClientA01, c45055LMwA00);
        Executor executor = remoteWorkManagerClientA01.A07;
        c45055LMwA00.addListener(o9v, executor);
        C28929Dj5 c28929Dj5A00 = RemoteExecuteKt.A00(c48928NdX, c45055LMwA00, executor);
        c28929Dj5A00.addListener(new RunnableC49977O6x(remoteWorkManagerClientA01), executor);
        return Ma6.A00(RemoteWorkManagerClient.A09, c28929Dj5A00, executor);
    }
}
