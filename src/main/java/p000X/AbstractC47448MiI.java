package p000X;

import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import redex.C$StoreFenceHelper;

/* renamed from: X.MiI */
/* loaded from: classes9.dex */
public abstract class AbstractC47448MiI {
    public static final MU6 A00(CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, MJA mja, LEA lea, MJ6 mj6, LFq lFq, EnumC44982LFw enumC44982LFw, InterfaceC50495OVi interfaceC50495OVi, EnumC39955Ixc enumC39955Ixc) {
        LEA lea2 = lea;
        AbstractC93764aE.A0k(2, lFq, mja, mj6);
        CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback = interfaceC50495OVi != null ? new CdsOpenScreenCallerDismissCallback(new C49950O5l(interfaceC50495OVi, 3)) : null;
        EnumC44982LFw enumC44982LFw2 = LG4.A0c;
        if (HY6.A00.DE9()) {
            lea2 = LEA.A04;
        }
        NH1 nh1A00 = new LG4(null, null, null, null, null, cdsBottomSheetDimmingBehaviour, null, mja, null, lea2, mj6, lFq, enumC44982LFw, cdsOpenScreenCallerDismissCallback, enumC39955Ixc, null, null, null, null, null, -1, false, false, false, false, false, false, false, false, false, false, false, false, false).A00();
        MU6 mu6 = new MU6();
        mu6.A00 = nh1A00;
        mu6.A03 = "FoaCdsContainer";
        mu6.A02 = null;
        mu6.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mu6;
    }
}
