package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DS0 implements S2B {

    /* renamed from: $t */
    public final int f1299$t;
    public final Object A00;

    @NeverInline
    public DS0(Object obj, int i) {
        this.f1299$t = i;
        this.A00 = obj;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        InterfaceC36401HRb interfaceC36401HRb;
        switch (this.f1299$t) {
            case 0:
                interfaceC36401HRb = ((C146276sI) this.A00).A00;
                if (interfaceC36401HRb == null) {
                    return;
                }
                break;
            case 1:
            case 2:
            default:
                interfaceC36401HRb = (InterfaceC36401HRb) this.A00;
                break;
            case 3:
                C24750yX.A0G(view, 0);
                ((EA0) this.A00).CDQ(10);
                return;
        }
        interfaceC36401HRb.CcD();
    }
}
