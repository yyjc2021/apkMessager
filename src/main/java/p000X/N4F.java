package p000X;

import android.content.Context;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class N4F {
    public static final void A00(LEK lek, CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins, NH1 nh1) {
        C24750yX.A0G(nh1, 1);
        Context context = lek.getContext();
        C24750yX.A0C(context);
        if (cdsOpenScreenConfig$BottomSheetMargins != null) {
            lek.A04.setPadding(cdsOpenScreenConfig$BottomSheetMargins.A01, cdsOpenScreenConfig$BottomSheetMargins.A03, cdsOpenScreenConfig$BottomSheetMargins.A02, cdsOpenScreenConfig$BottomSheetMargins.A00);
            return;
        }
        if (nh1.A0D == LEA.A04) {
            OWA owa = HY6.A00;
            if (owa.DE9()) {
                EnumC36988Hgc enumC36988HgcBIl = owa.BIl();
                Integer num = C0RG.A0O;
                boolean zA1X = AbstractC165627oS.A1X(1, enumC36988HgcBIl, num);
                lek.A04.setPadding(zA1X ? 1 : 0, (int) AbstractC36836He5.A00(context, S27.A00(enumC36988HgcBIl).DBZ(num)), zA1X ? 1 : 0, zA1X ? 1 : 0);
                return;
            }
        }
        int iA00 = (int) AbstractC36836He5.A00(context, 4.0f);
        lek.A04.setPadding(iA00, iA00, iA00, iA00);
    }

    public static final void A01(LEK lek, InterfaceC50854OfQ interfaceC50854OfQ, NH1 nh1) {
        C36888Hex c36888Hex;
        C24750yX.A0G(interfaceC50854OfQ, 2);
        Context context = lek.getContext();
        C24750yX.A0C(context);
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = nh1.A0A;
        float fArP = interfaceC50854OfQ.ArP();
        Float fBFA = interfaceC50854OfQ.BFA();
        InterfaceC50439OSs c48947Ndr = fBFA != null ? new C48947Ndr(fBFA, 0) : null;
        if (interfaceC50854OfQ.BP5()) {
            K3K k3k = new K3K(cdsBottomSheetTopSpan, fArP);
            if (c48947Ndr == null) {
                c48947Ndr = k3k;
            }
            lek.A06(c48947Ndr);
            c36888Hex = null;
        } else {
            c36888Hex = new C36888Hex(context, cdsBottomSheetTopSpan, fArP);
            if (c48947Ndr == null) {
                c48947Ndr = c36888Hex;
            }
            lek.A06(c48947Ndr);
        }
        lek.A08 = c36888Hex;
        LEH leh = lek.A0A;
        leh.A03(LEK.A03(lek.A09, c36888Hex), lek.isShowing());
        if (interfaceC50854OfQ.BAf()) {
            leh.A06 = C48949Ndt.A00;
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(lek.A08, Collections.singletonList(LEK.A0N));
            leh.A08 = mapA0w;
        }
    }
}
