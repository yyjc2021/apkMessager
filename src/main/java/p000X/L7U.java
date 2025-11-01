package p000X;

import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;

/* loaded from: classes9.dex */
public abstract class L7U {
    public static LG4 A00(MJA mja, MJ6 mj6, LFq lFq, EnumC44982LFw enumC44982LFw, CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback, EnumC39955Ixc enumC39955Ixc, Integer num, boolean z, boolean z2, boolean z3) {
        EnumC44982LFw enumC44982LFw2 = LG4.A0c;
        LEA lea = LEA.A03;
        if (HY6.A00.DE9()) {
            lea = LEA.A04;
        }
        return new LG4(null, EnumC36980HgU.A02, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, null, mja, null, lea, mj6, lFq, enumC44982LFw, cdsOpenScreenDismissCallback, enumC39955Ixc, null, null, num, null, null, 16542, false, false, z3, z2, false, false, false, AbstractC44978LFp.A05(enumC44982LFw, false), false, false, z, false, false);
    }

    public static LG4 A01(MJA mja, MJ6 mj6, LFq lFq, EnumC44982LFw enumC44982LFw, Integer num) {
        return A00(mja, mj6, lFq, enumC44982LFw, null, EnumC39955Ixc.A02, num, false, false, false);
    }

    public static LG4 A02(MJA mja, MJ6 mj6, EnumC44982LFw enumC44982LFw, CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback, Integer num) {
        return A00(mja, mj6, LFq.A04, enumC44982LFw, cdsOpenScreenDismissCallback, EnumC39955Ixc.A02, num, false, false, false);
    }

    public static LG4 A03(MJA mja, MJ6 mj6, Integer num) {
        return A00(mja, mj6, LFq.A04, EnumC44982LFw.A06, null, EnumC39955Ixc.A02, num, false, false, false);
    }
}
