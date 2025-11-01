package p000X;

import androidx.work.multiprocess.IWorkManagerImpl;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.NdX, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48928NdX implements InterfaceC50430OSj {
    public final /* synthetic */ C48402N2u A00;
    public final /* synthetic */ RemoteWorkManagerClient A01;
    public final /* synthetic */ String A02;

    public C48928NdX(C48402N2u c48402N2u, RemoteWorkManagerClient remoteWorkManagerClient, String str) {
        this.A01 = remoteWorkManagerClient;
        this.A02 = str;
        this.A00 = c48402N2u;
    }

    @Override // p000X.InterfaceC50430OSj
    public /* bridge */ /* synthetic */ void ASa(IWorkManagerImplCallback iWorkManagerImplCallback, Object obj) {
        String str = this.A02;
        C48402N2u c48402N2u = this.A00;
        ParcelableForegroundRequestInfo parcelableForegroundRequestInfo = new ParcelableForegroundRequestInfo();
        parcelableForegroundRequestInfo.A01 = str;
        parcelableForegroundRequestInfo.A00 = c48402N2u;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((IWorkManagerImpl) obj).CzH(iWorkManagerImplCallback, N4E.A01(parcelableForegroundRequestInfo));
    }
}
