package p000X;

import androidx.work.multiprocess.IWorkManagerImpl;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.parcelable.ParcelableWorkRequests;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.NdW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48927NdW implements InterfaceC50430OSj {
    public final /* synthetic */ RemoteWorkManagerClient A00;
    public final /* synthetic */ List A01;

    public C48927NdW(RemoteWorkManagerClient remoteWorkManagerClient, List list) {
        this.A00 = remoteWorkManagerClient;
        this.A01 = list;
    }

    @Override // p000X.InterfaceC50430OSj
    public /* bridge */ /* synthetic */ void ASa(IWorkManagerImplCallback iWorkManagerImplCallback, Object obj) {
        List list = this.A01;
        ParcelableWorkRequests parcelableWorkRequests = new ParcelableWorkRequests();
        parcelableWorkRequests.A00 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((IWorkManagerImpl) obj).ARi(iWorkManagerImplCallback, N4E.A01(parcelableWorkRequests));
    }
}
