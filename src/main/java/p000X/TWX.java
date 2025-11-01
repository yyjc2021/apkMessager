package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class TWX implements ServiceConnection {
    public final /* synthetic */ SKI A00;
    public final /* synthetic */ AtomicReference A01;
    public final /* synthetic */ boolean A02;

    public TWX(SKI ski, AtomicReference atomicReference, boolean z) {
        this.A01 = atomicReference;
        this.A00 = ski;
        this.A02 = z;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C24750yX.A0G(iBinder, 1);
        AtomicReference atomicReference = this.A01;
        SKI ski = this.A00;
        atomicReference.set(ski.A03.AC5(iBinder));
        NNP nnp = ((AbstractC58451TGp) ski).A05;
        NNP.A01(nnp, "IPC_SERVICE_CONNECTED");
        if (this.A02) {
            ski.A03();
            return;
        }
        ((IGalaxyStoreDownloadService) atomicReference.get()).BSv(SKI.A00(ski, false));
        NNP.A01(nnp, "IPC_SERVICE_UNBIND_REQUESTED");
        UAI uai = ski.A03;
        Context context = ((AbstractC58451TGp) ski).A01;
        C24750yX.A0B(context);
        uai.DGT(context, this);
        ski.A06.set(null);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        SKI ski = this.A00;
        NNP.A01(((AbstractC58451TGp) ski).A05, "IPC_SERVICE_DISCONNECTED");
        ski.A04(SUG.A04, SUS.A06, "FAILED_INSTALL", EnumC46654MKg.ERROR_SERVICE_UNAVAILABLE.toString());
        this.A01.set(null);
    }
}
