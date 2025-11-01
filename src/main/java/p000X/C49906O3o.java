package p000X;

import java.util.Iterator;
import java.util.Set;

/* renamed from: X.O3o */
/* loaded from: classes9.dex */
public final class C49906O3o implements InterfaceC163287kC {

    /* renamed from: $t */
    public final int f2983$t;
    public final Object A00;

    public C49906O3o(Object obj, int i) {
        this.f2983$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC163287kC
    public final /* synthetic */ void onSuccess(Object obj) {
        if (6 - this.f2983$t != 0) {
            AbstractC22352AkD.A1V(this.A00, obj);
            return;
        }
        Set set = ((MVR) this.A00).A05;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
    }
}
