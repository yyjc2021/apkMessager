package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: X.L7l */
/* loaded from: classes9.dex */
public abstract class AbstractC44829L7l extends AbstractC44830L7m {
    public final BroadcastReceiver A00;

    public AbstractC44829L7l(Context context, InterfaceC161337gx interfaceC161337gx) {
        super(context, interfaceC161337gx);
        this.A00 = new BroadcastReceiver() { // from class: X.4qi
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                int iA01 = C0DX.A01(-1028952253);
                C24750yX.A0I(context2, intent);
                this.A00.A05(intent);
                C0DX.A0D(218625777, iA01, intent);
            }
        };
    }

    public abstract IntentFilter A04();

    public abstract void A05(Intent intent);
}
