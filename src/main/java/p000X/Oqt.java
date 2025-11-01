package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes10.dex */
public final class Oqt extends BroadcastReceiver {
    public final /* synthetic */ C52783PtJ A00;

    public Oqt(C52783PtJ c52783PtJ) {
        this.A00 = c52783PtJ;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01 = C0DX.A01(1096517738);
        this.A00.A03.post(new RT5(context, intent, this));
        C0DX.A0D(-2043462104, iA01, intent);
    }
}
