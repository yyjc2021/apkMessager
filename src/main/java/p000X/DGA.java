package p000X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DGA implements DefaultLifecycleObserver {
    public AbstractC10740Re A00;
    public AbstractC10740Re A01;
    public C0RN A02;
    public String A03;
    public Function0 A04;
    public C4D0 A05;
    public InterfaceC43091uq A06;
    public boolean A07;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        C24750yX.A0G(lifecycleOwner, 0);
        C0RN c0rn = this.A02;
        String str = this.A03;
        String strA0Z = AbstractC10760Rg.A0Z("googleAuthFlow-", str);
        this.A00 = c0rn.A01(new C27937DFk(this, 0), new C069708t(), lifecycleOwner, strA0Z);
        String strA0Z2 = AbstractC10760Rg.A0Z("googleAuthWithNewClientFlow-", str);
        this.A01 = c0rn.A01(new C27937DFk(this, 1), new C0S5(), lifecycleOwner, strA0Z2);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        this.A07 = true;
        this.A00 = null;
        this.A01 = null;
        this.A04.invoke();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
