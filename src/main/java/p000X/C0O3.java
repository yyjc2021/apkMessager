package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

/* renamed from: X.0O3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0O3 implements InterfaceC13200bS {
    public BroadcastReceiver A00;
    public Context A01;
    public Handler A02;
    public boolean A03;
    public volatile boolean A04;

    @Override // p000X.InterfaceC13200bS
    public void BpL() {
        if (this.A04) {
            return;
        }
        C03Z.A01(this.A00, this.A01, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), this.A02, null, true);
        this.A04 = true;
    }

    @Override // p000X.InterfaceC13200bS
    public void BpQ() {
        try {
            if (this.A04) {
                this.A04 = false;
                this.A01.unregisterReceiver(this.A00);
            }
        } catch (IllegalArgumentException e) {
            AbstractC23000uN.A00().C3q("HomeTaskSwitchUnregister", e, null);
        }
    }
}
