package p000X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DGB implements LifecycleEventObserver {
    public final /* synthetic */ Lifecycle.Event A00;
    public final /* synthetic */ Lifecycle.Event A01;
    public final /* synthetic */ Function2 A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ InterfaceC89104Dm A04;
    public final /* synthetic */ C4D0 A05;

    public DGB(Lifecycle.Event event, Lifecycle.Event event2, Function2 function2, C03G c03g, InterfaceC89104Dm interfaceC89104Dm, C4D0 c4d0) {
        this.A01 = event;
        this.A03 = c03g;
        this.A05 = c4d0;
        this.A00 = event2;
        this.A04 = interfaceC89104Dm;
        this.A02 = function2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C24750yX.A0G(event, 1);
        if (event == this.A01) {
            C03G c03g = this.A03;
            if (c03g.element != null) {
                throw AnonymousClass001.A0P("job should only be launched once");
            }
            c03g.element = AbstractC42681u7.A02(null, null, new C43328KdV(this.A02, null, 22), this.A05, 3);
            return;
        }
        if (event == this.A00) {
            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A03.element;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            this.A04.resumeWith(C0Es.A00);
        }
    }
}
