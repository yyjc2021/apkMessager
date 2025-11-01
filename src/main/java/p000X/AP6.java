package p000X;

import java.util.Collections;
import java.util.List;

/* loaded from: classes5.dex */
public final class AP6 implements Runnable {
    public static final String __redex_internal_original_name = "CaptureCoordinator$13";
    public final /* synthetic */ C8D2 A00;

    public AP6(C8D2 c8d2) {
        this.A00 = c8d2;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC22253AiZ interfaceC22253AiZAdV;
        List listApD;
        C8D2 c8d2 = this.A00;
        if (C8D2.A09(c8d2)) {
            PeZ peZ = PeZ.A03;
            InterfaceC22263Aij interfaceC22263Aij = c8d2.A06.A07;
            if (interfaceC22263Aij == null || !interfaceC22263Aij.isOpen() || (interfaceC22253AiZAdV = interfaceC22263Aij.AdV()) == null || (listApD = interfaceC22253AiZAdV.ApD()) == null || !listApD.contains(peZ)) {
                return;
            }
            c8d2.A06.A09(new C53568QOk(null, null, null, peZ, null, null, null, null, null, null, null, Collections.emptyMap(), 0.0f, false, false));
        }
    }
}
