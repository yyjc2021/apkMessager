package p000X;

import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor;
import kotlin.jvm.functions.Function2;

/* renamed from: X.JWb */
/* loaded from: classes8.dex */
public final class C40875JWb {
    public InterfaceC43091uq A00;
    public final MDCoreDeltaProcessor A01;
    public final C4D0 A02;

    public C40875JWb(MDCoreDeltaProcessor mDCoreDeltaProcessor, C4D0 c4d0) {
        C24750yX.A0G(c4d0, 1);
        this.A02 = c4d0;
        this.A01 = mDCoreDeltaProcessor;
    }

    public void A00(Function2 function2) {
        InterfaceC43091uq interfaceC43091uqA00 = this.A00;
        if (interfaceC43091uqA00 == null) {
            interfaceC43091uqA00 = AbstractC43111us.A00(C0RG.A00, Integer.MAX_VALUE);
            AbstractC42681u7.A02(null, null, new C43336Kdd(null, interfaceC43091uqA00), this.A02, 3);
            this.A00 = interfaceC43091uqA00;
        }
        interfaceC43091uqA00.DGA(AbstractC42681u7.A02(C0RG.A01, null, function2, this.A02, 1));
    }
}
