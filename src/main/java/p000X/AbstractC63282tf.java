package p000X;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import java.util.List;
import java.util.Set;

@Deprecated
/* renamed from: X.2tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC63282tf {
    public boolean A00;
    public final BroadcastReceiver A01 = new BroadcastReceiver() { // from class: X.1rv
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i;
            int iA01 = C0DX.A01(-2030859356);
            AbstractC63282tf abstractC63282tf = this.A00;
            if (abstractC63282tf.A00) {
                abstractC63282tf.A01(intent);
                i = -465189111;
            } else {
                C18960nH.A02(AbstractC63282tf.class, "Called onReceive after it was unregistered.");
                i = 2000886822;
            }
            C0DX.A0D(i, iA01, intent);
        }
    };
    public final IntentFilter A02;
    public final C28291Dn A03;

    public AbstractC63282tf(Context context, IntentFilter intentFilter) {
        this.A03 = C28291Dn.A00(context);
        this.A02 = intentFilter;
    }

    public void A00() {
        if (this.A00) {
            C18960nH.A02(AbstractC63282tf.class, "Called registerNotificationReceiver twice.");
            return;
        }
        C28291Dn c28291Dn = this.A03;
        c28291Dn.A01.A01(this.A01, this.A02);
        this.A00 = true;
    }

    public void A01(Intent intent) {
        C41581ru c41581ru = (C41581ru) this;
        C24750yX.A0G(intent, 1);
        C33641cN c33641cN = c41581ru.A01;
        Set set = C33641cN.A0P;
        if (c33641cN.A0N.get()) {
            C205189oN c205189oN = (C205189oN) C273418w.A0D(c33641cN.A0C);
            Activity activity = c41581ru.A00;
            if (intent.getBooleanExtra("retain_activity_on_logout", false)) {
                return;
            }
            if ((activity instanceof FragmentActivity) && (!((C4MQ) C273418w.A0D(c205189oN.A00)).Ac4(18309759118234961L))) {
                List<LifecycleOwner> listA0B = ((FragmentActivity) activity).BH4().A0U.A0B();
                C24750yX.A0C(listA0B);
                for (LifecycleOwner lifecycleOwner : listA0B) {
                    if (lifecycleOwner instanceof InterfaceC75543dE) {
                        ((InterfaceC75543dE) lifecycleOwner).CDK();
                        return;
                    }
                }
            }
            activity.finish();
        }
    }
}
