package p000X;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KPq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42891KPq implements InterfaceC44399Kw2 {
    public final AtomicBoolean A00 = AbstractC93744aC.A10();
    public final Function0 A01;

    public C42891KPq(Function0 function0) {
        this.A01 = function0;
    }

    public static C194999Ho A00(UUID uuid, Function0 function0, int i) {
        return new C194999Ho(new C42891KPq(function0), uuid, i);
    }

    @Override // p000X.InterfaceC44399Kw2
    public boolean AP5() {
        if (!this.A00.compareAndSet(false, true)) {
            return false;
        }
        C39705ItX.A00.mo3i("ConcreteSubscription", "Disposing of subscription");
        this.A01.invoke();
        return true;
    }

    public final void finalize() {
        int iA03 = C0DX.A03(-185286713);
        C39705ItX.A00.mo3i("ConcreteSubscription", "Subscription is garbage collected since there is no-longer a strong reference to it");
        AP5();
        C0DX.A09(43036285, iA03);
    }
}
