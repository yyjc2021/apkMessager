package p000X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.xiaomi.market.IMarketDownloadService;

/* loaded from: classes11.dex */
public final class TWZ implements ServiceConnection {

    /* renamed from: $t */
    public final int f3336$t;
    public final Object A00;

    public TWZ(Object obj, int i) {
        this.f3336$t = i;
        this.A00 = obj;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        if (1 - this.f3336$t != 0) {
            super.onBindingDied(componentName);
        } else {
            ((AbstractC58451TGp) this.A00).A05.A02(EnumC46654MKg.ERROR_BINDING_DIED);
        }
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        if (1 - this.f3336$t != 0) {
            super.onNullBinding(componentName);
        } else {
            ((AbstractC58451TGp) this.A00).A05.A02(EnumC46654MKg.ERROR_NULL_BINDING);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        switch (this.f3336$t) {
            case 0:
                if (iBinder == null) {
                    SKH.A00((SKH) this.A00);
                    break;
                } else {
                    try {
                        SKH skh = (SKH) this.A00;
                        skh.A06.set(skh.A05.AC5(iBinder));
                        skh.A03();
                        break;
                    } catch (C25040zi unused) {
                        SKH.A00((SKH) this.A00);
                        return;
                    }
                }
            case 1:
                SKJ skj = (SKJ) this.A00;
                NNP nnp = ((AbstractC58451TGp) skj).A05;
                NNP.A01(nnp, "IPC_SERVICE_CONNECTED");
                IMarketDownloadService iMarketDownloadService = (IMarketDownloadService) skj.A02.AC5(iBinder);
                skj.A06 = iMarketDownloadService;
                try {
                    iMarketDownloadService.CmG(skj.A04);
                    skj.A06.BW7();
                    if (!skj.A0A) {
                        ((AbstractC58451TGp) skj).A04.A01(SUS.A0D);
                        NNP.A01(nnp, "DOWNLOAD_WAITING");
                    }
                    if (skj.A09) {
                        skj.A03();
                        break;
                    }
                } catch (RemoteException e) {
                    nnp.A02(EnumC46654MKg.ERROR_FAILED_DOWNLOAD_CALLBACK_REGISTER);
                    e.getMessage();
                    return;
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        switch (this.f3336$t) {
            case 0:
                SKH skh = (SKH) this.A00;
                NNP.A01(((AbstractC58451TGp) skh).A05, "IPC_SERVICE_DISCONNECTED");
                SKH.A00(skh);
                break;
            case 1:
                SKJ skj = (SKJ) this.A00;
                NNP nnp = ((AbstractC58451TGp) skj).A05;
                NNP.A01(nnp, "IPC_SERVICE_DISCONNECTED");
                if (skj.A00 >= skj.A03.Ay4()) {
                    skj.A04(SUG.A04, SUS.A06, "FAILED_INSTALL", EnumC46654MKg.ERROR_UNEXEPECTED_SERVICE_DISCONNECTION.toString());
                    break;
                } else {
                    skj.A00++;
                    NNP.A01(nnp, "RECONNECT_ON_SERVICE_DISCONNECTED");
                    skj.A02();
                    skj.A0A = true;
                    SKJ.A01(skj);
                    break;
                }
        }
    }
}
