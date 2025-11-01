package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.View;

/* loaded from: classes10.dex */
public final class Oqu extends BroadcastReceiver {

    /* renamed from: $t */
    public final int f3095$t;
    public final Object A00;

    public Oqu(Object obj, int i) {
        this.f3095$t = i;
        this.A00 = obj;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int iA01;
        int i;
        if (this.f3095$t != 0) {
            iA01 = C0DX.A01(405269596);
            if (isInitialStickyBroadcast()) {
                i = -1681080229;
            } else {
                ((C51717Oym) this.A00).A08.execute(new RunnableC54811ROd(this));
                i = -1153565486;
            }
        } else {
            iA01 = C0DX.A01(2097541487);
            if (intent == null || !intent.getBooleanExtra("noConnectivity", false)) {
                ((View) this.A00).invalidate();
            }
            i = 549044634;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
