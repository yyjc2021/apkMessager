package p000X;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* renamed from: X.6bL */
/* loaded from: classes4.dex */
public final class C136936bL {
    public static final IntentFilter A04 = new IntentFilter("com.facebook.orca.ACTION_AVATAR_STICKER_TRAY");
    public C136766b4 A00;
    public boolean A01;
    public final C273418w A03 = C273518x.A00(131200);
    public final BroadcastReceiver A02 = new C136946bM(this);

    public final void A00() {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        C28291Dn c28291Dn = (C28291Dn) this.A03.A00.get();
        c28291Dn.A01.A01(this.A02, A04);
    }
}
