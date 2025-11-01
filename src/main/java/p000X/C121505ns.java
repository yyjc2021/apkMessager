package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.5ns */
/* loaded from: classes4.dex */
public final class C121505ns implements InterfaceC163827l7 {
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00af, code lost:
    
        if (r1 >= r2) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0040  */
    @Override // p000X.InterfaceC163827l7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        int i;
        EnumC124815uB enumC124815uB;
        int i2;
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
        String str = quickPromotionDefinition._promotionId;
        C121225nQ c121225nQ = c121415nj.A0E;
        C124805uA c124805uA = new C124805uA();
        if (quickPromotionDefinition.maxImpressions > 0) {
            enumC124815uB = EnumC124815uB.A04;
            int iA01 = c121225nQ.A01(enumC124815uB, str);
            int i3 = quickPromotionDefinition.maxImpressions;
            c124805uA.A01 = new C124855uF(iA01, i3);
            if (iA01 < i3) {
                C124865uH c124865uH = (C124865uH) c119195jf.A03.getValue();
                if (c124865uH != null) {
                    InterfaceC136636aq interfaceC136636aq = (InterfaceC136636aq) c124865uH.A02.getValue();
                    if (interfaceC136636aq != null) {
                        QuickPromotionDefinition.Action action = ((C124875uI) interfaceC136636aq).A00;
                        if (action.limit > 0) {
                            enumC124815uB = EnumC124815uB.A05;
                            int iA012 = c121225nQ.A01(enumC124815uB, str);
                            int i4 = action.limit;
                            c124805uA.A02 = new C124855uF(iA012, i4);
                            if (iA012 < i4) {
                            }
                        }
                    }
                    InterfaceC136636aq interfaceC136636aq2 = (InterfaceC136636aq) c124865uH.A03.getValue();
                    if (interfaceC136636aq2 != null && (i2 = ((C124875uI) interfaceC136636aq2).A00.limit) > 0) {
                        enumC124815uB = EnumC124815uB.A06;
                        int iA013 = c121225nQ.A01(enumC124815uB, str);
                        c124805uA.A03 = new C124855uF(iA013, i2);
                        if (iA013 < i2) {
                        }
                    }
                    InterfaceC136636aq interfaceC136636aq3 = (InterfaceC136636aq) c124865uH.A01.getValue();
                    if (interfaceC136636aq3 != null && (i = ((C124875uI) interfaceC136636aq3).A00.limit) > 0) {
                        enumC124815uB = EnumC124815uB.A03;
                        int iA014 = c121225nQ.A01(enumC124815uB, str);
                        c124805uA.A00 = new C124855uF(iA014, i);
                    }
                }
                return AbstractC124735u2.A01(c124805uA);
            }
        }
        return new C124745u3(c124805uA, enumC124815uB, null, null, AbstractC10760Rg.A0Z("Limit reached for counter: ", enumC124815uB.readableName), null, false, false, false);
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_action_limit";
    }
}
