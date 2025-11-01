package p000X;

import android.content.Context;
import androidx.work.multiprocess.RemoteExecuteKt;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import java.util.concurrent.Executor;

/* renamed from: X.NdL */
/* loaded from: classes9.dex */
public final class C48919NdL implements InterfaceC50427OSf {
    @Override // p000X.InterfaceC50427OSf
    public ListenableFuture DIt(Context context, C101854pJ c101854pJ, UUID uuid) {
        RemoteWorkManagerClient remoteWorkManagerClientA01 = RemoteWorkManagerClient.A01(context);
        C48929NdY c48929NdY = new C48929NdY(c101854pJ, remoteWorkManagerClientA01, uuid);
        C45055LMw c45055LMwA00 = RemoteWorkManagerClient.A00(remoteWorkManagerClientA01);
        O9v o9v = new O9v(remoteWorkManagerClientA01, c45055LMwA00);
        Executor executor = remoteWorkManagerClientA01.A07;
        c45055LMwA00.addListener(o9v, executor);
        C28929Dj5 c28929Dj5A00 = RemoteExecuteKt.A00(c48929NdY, c45055LMwA00, executor);
        c28929Dj5A00.addListener(new RunnableC49977O6x(remoteWorkManagerClientA01), executor);
        return Ma6.A00(RemoteWorkManagerClient.A09, c28929Dj5A00, executor);
    }
}
