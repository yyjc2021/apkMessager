package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0L5 */
/* loaded from: classes.dex */
public abstract class C0L5 extends AbstractC09270Ju {
    public final ArrayList A00;
    public final C0SJ A01;

    public C0L5(InterfaceC09600Lq... interfaceC09600LqArr) {
        int i;
        C24750yX.A0G(interfaceC09600LqArr, 1);
        this.A01 = new C0SJ(0);
        this.A00 = new ArrayList();
        for (InterfaceC09600Lq interfaceC09600Lq : interfaceC09600LqArr) {
            Iterator it = interfaceC09600Lq.Aty().iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                Object next = it.next();
                C24750yX.A0C(next);
                IntentFilter intentFilter = (IntentFilter) next;
                this.A00.add(intentFilter);
                int iCountActions = intentFilter.countActions() - 1;
                if (iCountActions >= 0) {
                    while (true) {
                        String action = intentFilter.getAction(i);
                        C24750yX.A0C(action);
                        this.A01.put(action, interfaceC09600Lq);
                        i = i != iCountActions ? i + 1 : 0;
                    }
                }
            }
        }
    }

    public abstract Integer A05();

    @Override // p000X.AbstractC09270Ju
    public Object A03(String str) {
        Object obj = this.A01.get(str);
        if (obj != null) {
            return obj;
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Any");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC09270Ju, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(1837733310);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        String action = intent.getAction();
        if (action == null) {
            i = -1748760256;
        } else {
            InterfaceC09600Lq interfaceC09600Lq = (InterfaceC09600Lq) A03(action);
            if (interfaceC09600Lq != null) {
                try {
                    super.onReceive(context, intent);
                    interfaceC09600Lq.CO9(context, intent, this);
                    C0D7 c0d7 = C0D6.A00;
                    C24750yX.A0D(c0d7);
                    c0d7.A00(intent, AbstractC09270Ju.A00(context), null, "allow");
                    i = -1799836981;
                } catch (SecurityException e) {
                    C0D7 c0d72 = C0D6.A00;
                    C24750yX.A0D(c0d72);
                    c0d72.A00(intent, AbstractC09270Ju.A00(context), null, "deny");
                    i = -559286012;
                    if (e instanceof C0OR) {
                        C0DX.A0D(-880590552, iA01, intent);
                        throw e;
                    }
                }
            } else {
                i = -1799836981;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }
}
