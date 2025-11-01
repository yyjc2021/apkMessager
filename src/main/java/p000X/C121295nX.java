package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5nX */
/* loaded from: classes4.dex */
public final class C121295nX {
    public final InterfaceC12540aG A00;
    public final Function1 A01;
    public final Function1 A02;
    public final Function1 A03;
    public final Function1 A04;

    public C121295nX(InterfaceC12540aG interfaceC12540aG) {
        C24750yX.A0G(interfaceC12540aG, 1);
        C121305nY c121305nY = C121305nY.A00;
        C121325na c121325na = C121325na.A00;
        C121345nc c121345nc = C121345nc.A00;
        C121365ne c121365ne = C121365ne.A00;
        this.A00 = interfaceC12540aG;
        this.A01 = c121305nY;
        this.A03 = c121325na;
        this.A04 = c121345nc;
        this.A02 = c121365ne;
    }

    public static final void A00(C121295nX c121295nX, C119195jf c119195jf, String str, String str2, Map map) {
        C0Ma c0Ma = (C0Ma) c121295nX.A02.invoke(c121295nX.A00);
        if (C0JZ.A00(c0Ma)) {
            QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
            c0Ma.A0B("promotion_id", C18O.A0c(quickPromotionDefinition._promotionId));
            c0Ma.A0B("context_surface_id", C18O.A0c(str));
            c0Ma.A0C("action_type", str2);
            String str3 = quickPromotionDefinition.A03;
            if (str3 == null) {
                str3 = "";
            }
            c0Ma.A0C("plain_instance_log_data", str3);
            c0Ma.A00.A6Z(AbstractC36434HSp.A00(20), map);
            c0Ma.Beo();
        }
    }

    public void A01(InterfaceC162767jK interfaceC162767jK, String str, String str2, String str3, boolean z) {
        C24750yX.A0G(str, 0);
        String str4 = z ? "Pass" : "Fail";
        C56332fO c56332fO = (C56332fO) this.A01.invoke(this.A00);
        if (c56332fO.A00.isSampled()) {
            c56332fO.A0B("promotion_id", Long.valueOf(Long.parseLong(str)));
            c56332fO.A0C("step", str2);
            c56332fO.A0C("eligibility_result", str4);
            if (interfaceC162767jK != null) {
                ImmutableMap immutableMapACb = interfaceC162767jK.ACb();
                if (!immutableMapACb.isEmpty()) {
                    c56332fO.A0G(immutableMapACb);
                }
            }
            if (str3 != null) {
                c56332fO.A0C("failure_reasons", str3);
            }
            c56332fO.Beo();
        }
    }

    public void A02(String str, String str2, String str3) {
        AbstractC93764aE.A13(str, str2, str3);
        C0Ma c0Ma = (C0Ma) this.A04.invoke(this.A00);
        if (C0JZ.A00(c0Ma)) {
            c0Ma.A0B("promotion_id", C18O.A0c(str));
            c0Ma.A0B("context_surface_id", C18O.A0c(str2));
            c0Ma.A0C("instance_log_data", str3);
            c0Ma.A00.A6Z(AbstractC36434HSp.A00(20), null);
            c0Ma.Beo();
        }
    }
}
