package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* renamed from: X.TiX, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59120TiX implements UAI {
    @Override // p000X.UAI
    public boolean ABv(Context context, Intent intent, ServiceConnection serviceConnection) {
        AbstractC93754aD.A1K(context, serviceConnection);
        return context.bindService(intent, serviceConnection, 513);
    }

    @Override // p000X.UAI
    public void DGT(Context context, ServiceConnection serviceConnection) {
        C24750yX.A0I(context, serviceConnection);
        context.unbindService(serviceConnection);
    }
}
