package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import redex.C$StoreFenceHelper;

/* renamed from: X.QAy */
/* loaded from: classes10.dex */
public abstract class AbstractC53297QAy {
    public static final C47R A00(C47R c47r) {
        C24750yX.A0G(c47r, 0);
        if (c47r.getDescriptor().BZd()) {
            return c47r;
        }
        C55069RZi c55069RZi = new C55069RZi();
        c55069RZi.A00 = c47r;
        SerialDescriptor descriptor = c47r.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        C55098RaF c55098RaF = new C55098RaF();
        c55098RaF.A02 = descriptor;
        c55098RaF.A00 = AbstractC10760Rg.A0M(descriptor.BD6(), '?');
        c55098RaF.A01 = AbstractC51140Oko.A00(descriptor);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c55069RZi.A01 = c55098RaF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55069RZi;
    }
}
