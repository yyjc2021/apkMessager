package p000X;

import android.util.Log;
import androidx.work.multiprocess.RemoteListenableWorker;

/* renamed from: X.NcO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48867NcO implements InterfaceC161667hU {

    /* renamed from: $t */
    public final int f2853$t;

    public C48867NcO(int i) {
        this.f2853$t = i;
    }

    @Override // p000X.InterfaceC161667hU
    public final Object AAT(C102984rc c102984rc) {
        switch (this.f2853$t) {
            case 0:
                return AbstractC44838L7w.lambda$getForegroundInfoAsync$0(c102984rc);
            case 1:
                C101804pE.A01();
                Log.e(RemoteListenableWorker.A00, "startWork() shouldn't never be called on RemoteListenableWorker");
                c102984rc.A01(AnonymousClass001.A0L("startWork() shouldn't never be called on RemoteListenableWorker"));
                return "RemoteListenableWorker Failed Future";
            default:
                return null;
        }
    }
}
