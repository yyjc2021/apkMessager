package p000X;

import androidx.work.multiprocess.IWorkManagerImpl;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.parcelable.ParcelableData;
import androidx.work.multiprocess.parcelable.ParcelableUpdateRequest;
import java.util.UUID;
import redex.C$StoreFenceHelper;

/* renamed from: X.NdY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48929NdY implements InterfaceC50430OSj {
    public final /* synthetic */ C101854pJ A00;
    public final /* synthetic */ RemoteWorkManagerClient A01;
    public final /* synthetic */ UUID A02;

    public C48929NdY(C101854pJ c101854pJ, RemoteWorkManagerClient remoteWorkManagerClient, UUID uuid) {
        this.A01 = remoteWorkManagerClient;
        this.A02 = uuid;
        this.A00 = c101854pJ;
    }

    @Override // p000X.InterfaceC50430OSj
    public /* bridge */ /* synthetic */ void ASa(IWorkManagerImplCallback iWorkManagerImplCallback, Object obj) {
        UUID uuid = this.A02;
        C101854pJ c101854pJ = this.A00;
        ParcelableUpdateRequest parcelableUpdateRequest = new ParcelableUpdateRequest();
        parcelableUpdateRequest.A01 = uuid.toString();
        parcelableUpdateRequest.A00 = new ParcelableData(c101854pJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((IWorkManagerImpl) obj).D3c(iWorkManagerImplCallback, N4E.A01(parcelableUpdateRequest));
    }
}
