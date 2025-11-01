package p000X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;

/* renamed from: X.6Xg */
/* loaded from: classes4.dex */
public final class C135586Xg {
    public ViewOnLayoutChangeListenerC135596Xh A00;
    public final C6Xc A01;
    public final InterfaceC17960lN A02;

    public C135586Xg(InterfaceC17960lN interfaceC17960lN, C6Xc c6Xc) {
        C24750yX.A0G(c6Xc, 1);
        this.A01 = c6Xc;
        this.A02 = interfaceC17960lN;
    }

    public final void A00(Fragment fragment, String str) {
        ViewOnLayoutChangeListenerC135596Xh viewOnLayoutChangeListenerC135596Xh = this.A00;
        if (viewOnLayoutChangeListenerC135596Xh != null) {
            viewOnLayoutChangeListenerC135596Xh.A00();
        }
        ViewOnLayoutChangeListenerC135596Xh viewOnLayoutChangeListenerC135596Xh2 = new ViewOnLayoutChangeListenerC135596Xh();
        viewOnLayoutChangeListenerC135596Xh2.A02 = fragment;
        Lifecycle lifecycle = fragment.getLifecycle();
        if (lifecycle != null) {
            lifecycle.addObserver(viewOnLayoutChangeListenerC135596Xh2);
        }
        viewOnLayoutChangeListenerC135596Xh2.A03 = this;
        this.A00 = viewOnLayoutChangeListenerC135596Xh2;
        this.A01.A06(str);
    }
}
