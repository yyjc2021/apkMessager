package p000X;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HUD implements Observer, InterfaceC09210Jk {

    /* renamed from: $t */
    public final int f2121$t;
    public final Object A00;

    public HUD(Function1 function1, int i) {
        this.f2121$t = i;
        this.A00 = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, this.A00);
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return (C0RO) this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        AbstractC22352AkD.A1V(this.A00, obj);
    }
}
