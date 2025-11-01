package androidx.work.multiprocess;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.IListenableWorkerImpl;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.AbstractC44838L7w;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C101914pP;
import p000X.C102044pc;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C44832L7p;
import p000X.D2R;
import p000X.InterfaceC50430OSj;
import p000X.N0P;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class RemoteListenableDelegatingWorker extends AbstractC44838L7w {
    public ComponentName A00;
    public final WorkerParameters A01;
    public final N0P A02;
    public final Context A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteListenableDelegatingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        C18P.A1I(context, workerParameters);
        this.A03 = context;
        this.A01 = workerParameters;
        Executor executor = workerParameters.A0A;
        N0P n0p = new N0P();
        n0p.A00 = context;
        n0p.A03 = executor;
        n0p.A02 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = n0p;
    }

    @Override // p000X.AbstractC44838L7w
    public void onStopped() {
        ComponentName componentName = this.A00;
        if (componentName != null) {
            this.A02.A00(componentName, new InterfaceC50430OSj() { // from class: X.NdU
                @Override // p000X.InterfaceC50430OSj
                public final void ASa(IWorkManagerImplCallback iWorkManagerImplCallback, Object obj) {
                    RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = this.A00;
                    IListenableWorkerImpl iListenableWorkerImpl = (IListenableWorkerImpl) obj;
                    C24750yX.A0G(iListenableWorkerImpl, 1);
                    String strA03 = C24750yX.A03(remoteListenableDelegatingWorker.A01.A09);
                    int stopReason = remoteListenableDelegatingWorker.getStopReason();
                    ParcelableInterruptRequest parcelableInterruptRequest = new ParcelableInterruptRequest();
                    parcelableInterruptRequest.A01 = strA03;
                    parcelableInterruptRequest.A00 = stopReason;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    byte[] bArrA01 = N4E.A01(parcelableInterruptRequest);
                    C24750yX.A0C(bArrA01);
                    iListenableWorkerImpl.BUT(iWorkManagerImplCallback, bArrA01);
                }
            });
        }
    }

    @Override // p000X.AbstractC44838L7w
    public ListenableFuture startWork() {
        C101914pP c101914pPA00 = C101914pP.A00(this.A03.getApplicationContext());
        C24750yX.A0C(c101914pPA00);
        AbstractC63382tr abstractC63382tr = ((C102044pc) c101914pPA00.A06).A03;
        C24750yX.A0C(abstractC63382tr);
        AbstractC63382tr abstractC63382tr2 = D2R.A00;
        return D2R.A00(abstractC63382tr, new C44832L7p(this, null, 32), true);
    }
}
