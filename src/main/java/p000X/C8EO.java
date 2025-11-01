package p000X;

import android.view.Surface;
import redex.C$StoreFenceHelper;

/* renamed from: X.8EO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8EO extends AbstractC51170OlU {
    @Override // p000X.AbstractC51170OlU
    public /* bridge */ /* synthetic */ Object A00(Surface surface, InterfaceC22202Aha interfaceC22202Aha, int i, int i2, int i3) {
        C9CE c9ce = new C9CE(surface, i3 != 0 ? C8DT.A02 : C8DT.A06, i, i2);
        c9ce.A01 = false;
        c9ce.A00 = interfaceC22202Aha;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9ce;
    }

    @Override // p000X.AbstractC51170OlU
    public /* bridge */ /* synthetic */ void A01(Object obj, boolean z) {
        InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
        if (interfaceC22252AiY != null) {
            interfaceC22252AiY.setEnabled(z);
        }
    }

    @Override // p000X.AbstractC51170OlU
    public /* bridge */ /* synthetic */ boolean A02(Object obj) {
        InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
        if (interfaceC22252AiY == null || !(interfaceC22252AiY instanceof C9CE)) {
            return false;
        }
        return ((C9CE) interfaceC22252AiY).A01;
    }
}
