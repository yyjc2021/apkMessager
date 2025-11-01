package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.firebase.iid.FirebaseInstanceId;

/* renamed from: X.2yW */
/* loaded from: classes2.dex */
public final class C65832yW extends BroadcastReceiver {
    public RunnableC64132vQ A00;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-98332995);
        RunnableC64132vQ runnableC64132vQ = this.A00;
        if (runnableC64132vQ == null) {
            i = -767938924;
        } else if (runnableC64132vQ.A00()) {
            FirebaseInstanceId.A04(this.A00, 0L);
            C32301Zf c32301Zf = this.A00.A00.A02;
            C32301Zf.A01(c32301Zf);
            c32301Zf.A00.unregisterReceiver(this);
            this.A00 = null;
            i = -400368065;
        } else {
            i = -446118876;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
