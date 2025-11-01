package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Njg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49202Njg implements C4FJ {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0NH A01;
    public final /* synthetic */ C119205jg A02;
    public final /* synthetic */ C124825uC A03;
    public final /* synthetic */ QuickPromotionDefinition A04;
    public final /* synthetic */ InterfaceC50471OUi A05;

    public C49202Njg(FbUserSession fbUserSession, C0NH c0nh, C119205jg c119205jg, C124825uC c124825uC, QuickPromotionDefinition quickPromotionDefinition, InterfaceC50471OUi interfaceC50471OUi) {
        this.A04 = quickPromotionDefinition;
        this.A03 = c124825uC;
        this.A05 = interfaceC50471OUi;
        this.A02 = c119205jg;
        this.A00 = fbUserSession;
        this.A01 = c0nh;
    }

    @Override // p000X.C4FJ
    public /* bridge */ /* synthetic */ void ADG(Object obj, Object obj2) throws JSONException {
        String str = (String) obj;
        boolean zA0V = C24750yX.A0V(str, obj2);
        try {
            QuickPromotionDefinition quickPromotionDefinition = this.A04;
            if (quickPromotionDefinition == null) {
                throw AnonymousClass001.A0T("Unexpected action, QP is null");
            }
            JSONObject jSONObjectA18 = C18N.A18(str);
            if (C24750yX.areEqual(jSONObjectA18.getString("promotionID"), quickPromotionDefinition._promotionId)) {
                String string = jSONObjectA18.getString("action");
                EnumC46617MHz enumC46617MHzA00 = AbstractC47342MgW.A00(string);
                if (enumC46617MHzA00 == null) {
                    throw new JSONException(AbstractC10760Rg.A0Z("Invalid action: ", string));
                }
                C124825uC c124825uC = this.A03;
                EnumC124815uB enumC124815uB = enumC46617MHzA00.qpActionEventEnum;
                C24750yX.A0G(enumC124815uB, zA0V ? 1 : 0);
                c124825uC.A04(enumC124815uB, quickPromotionDefinition._promotionId);
                InterfaceC50471OUi interfaceC50471OUi = this.A05;
                if (interfaceC50471OUi != null) {
                    interfaceC50471OUi.BnQ(enumC46617MHzA00);
                }
            }
        } catch (Exception e) {
            this.A01.DBS("QP_invalid_nt_action", StringFormatUtil.formatStrLocaleSafe("Invalid NT action %s data: %s", obj2, str), e);
        }
    }
}
