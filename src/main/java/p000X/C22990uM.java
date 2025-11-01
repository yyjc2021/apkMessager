package p000X;

import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Map;

/* renamed from: X.0uM */
/* loaded from: classes.dex */
public final class C22990uM implements LifecycleEventObserver, LifecycleObserver {

    /* renamed from: $t */
    public final int f16$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C22990uM(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f16$t = i;
        this.A00 = obj2;
        this.A03 = str;
        this.A01 = obj;
        this.A02 = obj3;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (this.f16$t != 0) {
            if (event == Lifecycle.Event.ON_START) {
                Map map = ((C0X0) this.A00).A0Y;
                String str = this.A03;
                Bundle bundle = (Bundle) map.get(str);
                if (bundle != null) {
                    ((InterfaceC11980Wo) this.A02).C6n(str, bundle);
                    map.remove(str);
                }
            }
            if (event == Lifecycle.Event.ON_DESTROY) {
                ((Lifecycle) this.A01).removeObserver(this);
                ((C0X0) this.A00).A0X.remove(this.A03);
                return;
            }
            return;
        }
        C0RN c0rn = (C0RN) this.A00;
        String str2 = this.A03;
        C0NP c0np = (C0NP) this.A01;
        AbstractC10790Rk abstractC10790Rk = (AbstractC10790Rk) this.A02;
        C24750yX.A0G(event, 5);
        if (Lifecycle.Event.ON_START != event) {
            if (Lifecycle.Event.ON_STOP == event) {
                c0rn.A06.remove(str2);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY == event) {
                    c0rn.A04(str2);
                    return;
                }
                return;
            }
        }
        c0rn.A06.put(str2, new C069808u(c0np, abstractC10790Rk));
        Map map2 = c0rn.A03;
        if (map2.containsKey(str2)) {
            Object obj = map2.get(str2);
            map2.remove(str2);
            c0np.Bnz(obj);
        }
        Bundle bundle2 = c0rn.A00;
        ActivityResult activityResult = (ActivityResult) AbstractC069908w.A01(bundle2, ActivityResult.class, str2);
        if (activityResult != null) {
            bundle2.remove(str2);
            c0np.Bnz(abstractC10790Rk.A03(activityResult.A01, activityResult.A00));
        }
    }
}
