package p000X;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class ODG implements Runnable {
    public static final String __redex_internal_original_name = "FbNetworkManager$NetworkChangedActionReceiver$onReceive$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ C5Ze A01;
    public final /* synthetic */ C0NL A02;

    public ODG(Intent intent, C5Ze c5Ze, C0NL c0nl) {
        this.A01 = c5Ze;
        this.A00 = intent;
        this.A02 = c0nl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00(this.A00, this.A02);
    }
}
