package p000X;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KPF implements InterfaceC44634Kzt {
    public C54037Qmk A00;
    public Function1 A01 = C43885Kmv.A00;
    public C4D0 A02;
    public InterfaceC880948m A03;

    @Override // p000X.InterfaceC44634Kzt
    public void ChI() {
        Lifecycle lifecycle;
        C54037Qmk c54037Qmk = this.A00;
        if (c54037Qmk != null) {
            c54037Qmk.A0D[c54037Qmk.A00 % 2].A08.A0J();
        }
        InterfaceC880948m interfaceC880948m = this.A03;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        C54037Qmk c54037Qmk2 = this.A00;
        if (c54037Qmk2 != null) {
            FrameLayout frameLayout = c54037Qmk2.A09;
            if (frameLayout.isAttachedToWindow()) {
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(frameLayout);
                LifecycleCoroutineScope lifecycleScope = lifecycleOwner != null ? LifecycleOwnerKt.getLifecycleScope(lifecycleOwner) : null;
                this.A02 = lifecycleScope;
                this.A03 = lifecycleScope != null ? AbstractC42681u7.A02(null, null, new C43334Kdb(this, null, 23), lifecycleScope, 3) : null;
                LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(frameLayout);
                if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
                    lifecycle.addObserver(new C54192Qy0(this));
                }
            } else {
                frameLayout.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC36671HbK(frameLayout, this, 3));
            }
        }
        C54037Qmk c54037Qmk3 = this.A00;
        if (c54037Qmk3 != null) {
            FrameLayout frameLayout2 = c54037Qmk3.A09;
            if (frameLayout2.isAttachedToWindow()) {
                frameLayout2.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC36671HbK(frameLayout2, this, 4));
            } else {
                this.A02 = null;
            }
        }
    }

    @Override // p000X.InterfaceC44634Kzt
    public void pause() {
        C54037Qmk c54037Qmk = this.A00;
        if (c54037Qmk != null) {
            c54037Qmk.A0D[c54037Qmk.A00 % 2].A08.A0U(null);
        }
        InterfaceC880948m interfaceC880948m = this.A03;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
    }
}
