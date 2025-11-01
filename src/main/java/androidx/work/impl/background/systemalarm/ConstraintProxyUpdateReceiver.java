package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import p000X.C0DX;
import p000X.C101804pE;
import p000X.C101914pP;
import p000X.C102044pc;
import p000X.OEN;

/* loaded from: classes9.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    static {
        C101804pE.A00("ConstrntProxyUpdtRecvr");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, final Intent intent) {
        int iA01 = C0DX.A01(-1517976881);
        if ("androidx.work.impl.background.systemalarm.UpdateProxies".equals(intent != null ? intent.getAction() : null)) {
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            AsyncBroadcastReceiverObserver.goAsync(this, pendingResultGoAsync);
            ((C102044pc) C101914pP.A00(context).A06).A01.execute(new OEN(pendingResultGoAsync, context, intent, this));
        } else {
            C101804pE.A01();
        }
        C0DX.A0D(-942510254, iA01, intent);
    }
}
