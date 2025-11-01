package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.LDg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44938LDg implements DefaultLifecycleObserver, InterfaceC50440OSt, InterfaceC50492OVf {
    public Fragment A00;
    public C44944LDo A01;
    public InterfaceC50440OSt A02;
    public LDL A03;
    public C273418w A04;
    public MigColorScheme A05;
    public C1071251k A06;
    public InterfaceC50568OZd A07;
    public InterfaceC50496OVj A08;
    public Integer A09;
    public boolean A0A;

    @Override // p000X.InterfaceC50492OVf
    public MZN AYr() {
        return null;
    }

    @Override // p000X.InterfaceC50440OSt
    public void CPG(int i) {
        InterfaceC50440OSt interfaceC50440OSt = this.A02;
        if (interfaceC50440OSt != null) {
            interfaceC50440OSt.CPG(i);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        if (this.A0A) {
            this.A06.A05(this.A00.mView, this.A03);
            InterfaceC50568OZd interfaceC50568OZd = this.A07;
            if (interfaceC50568OZd != null) {
                this.A01.A01(interfaceC50568OZd, AbstractC44942LDm.A00(new LE7(this.A08, this.A09, 32)));
                this.A07 = null;
            }
            this.A0A = false;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
