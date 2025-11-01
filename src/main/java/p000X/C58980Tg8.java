package p000X;

import android.os.Bundle;

/* renamed from: X.Tg8 */
/* loaded from: classes11.dex */
public final class C58980Tg8 implements InterfaceC30126E9m {
    public final /* synthetic */ C56481S9t A00;

    public C58980Tg8(C56481S9t c56481S9t) {
        this.A00 = c56481S9t;
    }

    @Override // p000X.InterfaceC30126E9m
    public void CZX(int i) {
        C56481S9t c56481S9t = this.A00;
        int i2 = C56481S9t.A0I;
        InterfaceC30126E9m interfaceC30126E9m = c56481S9t.A00;
        if (interfaceC30126E9m == null) {
            C24750yX.A0O("threadActionHandler");
            throw C0RU.createAndThrow();
        }
        interfaceC30126E9m.CZX(i);
    }

    @Override // p000X.InterfaceC30126E9m
    public void CZY(int i, Bundle bundle) {
        C56481S9t c56481S9t = this.A00;
        int i2 = C56481S9t.A0I;
        InterfaceC30126E9m interfaceC30126E9m = c56481S9t.A00;
        if (interfaceC30126E9m == null) {
            C24750yX.A0O("threadActionHandler");
            throw C0RU.createAndThrow();
        }
        interfaceC30126E9m.CZY(i, bundle);
    }
}
