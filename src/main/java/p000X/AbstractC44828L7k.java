package p000X;

import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.L7k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44828L7k {
    @Deprecated(message = "Use createMetaAiThemedBottomSheetConfig instead to get MetaAI Theming")
    public static final MU6 A00(EnumC36980HgU enumC36980HgU, ColorData colorData, ColorData colorData2, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, CdsBottomSheetTopSpan cdsBottomSheetTopSpan, MJA mja, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, LEA lea, MJ6 mj6, LFq lFq, OYW oyw, InterfaceC50495OVi interfaceC50495OVi, EnumC39955Ixc enumC39955Ixc, InterfaceC44163Ks7 interfaceC44163Ks7, C48627NDb c48627NDb, Float f, Float f2, Integer num, Integer num2, boolean z, boolean z2, boolean z3) {
        Integer numA00 = num2;
        C24750yX.A0G(oyw, 0);
        C18Q.A0W(enumC39955Ixc, lFq, mja);
        C24750yX.A0G(mj6, 4);
        CdsOpenScreenCallerDismissCallback cdsOpenScreenCallerDismissCallback = interfaceC50495OVi != null ? new CdsOpenScreenCallerDismissCallback(new C49950O5l(interfaceC50495OVi, 4)) : null;
        if (num2 == null) {
            numA00 = num != null ? AbstractC47455MiP.A00(num.intValue()) : C0RG.A00;
        }
        NH1 nh1 = new NH1(null, enumC36980HgU, null, null, colorData, colorData2, oyw.Aq3() ? MI1.A05 : z3 ? MI1.A03 : MI1.A02, cdsBottomSheetDimmingBehaviour, cdsBottomSheetTopSpan, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, cdsOpenScreenCallerDismissCallback, oyw, enumC39955Ixc, f, f2, numA00, null, null, false, false, false, false, false, false, z, z2, z3, false);
        MU6 mu6 = new MU6();
        mu6.A00 = nh1;
        mu6.A03 = "FoaGenericContainer";
        mu6.A02 = c48627NDb;
        mu6.A01 = interfaceC44163Ks7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mu6;
    }

    public static final MU6 A01(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, MJA mja, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, LEA lea, MJ6 mj6, LFq lFq, OYW oyw, EnumC39955Ixc enumC39955Ixc, Integer num, Integer num2, boolean z, boolean z2) {
        return A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, oyw, null, enumC39955Ixc, null, null, null, null, num, num2, z, z2, false);
    }

    public static final MU6 A02(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, MJA mja, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, LEA lea, MJ6 mj6, LFq lFq, OYW oyw, EnumC39955Ixc enumC39955Ixc, Integer num, boolean z) {
        return A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, oyw, null, enumC39955Ixc, null, null, null, null, null, num, true, true, z);
    }

    public static final MU6 A03(ColorData colorData, CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour, MJA mja, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, MJ6 mj6, LFq lFq, OYW oyw) {
        return A00(null, colorData, null, cdsBottomSheetDimmingBehaviour, null, mja, cdsOpenScreenConfig$BottomSheetMargins, LEA.A04, mj6, lFq, oyw, null, EnumC39955Ixc.A02, null, null, null, null, null, null, true, true, false);
    }
}
