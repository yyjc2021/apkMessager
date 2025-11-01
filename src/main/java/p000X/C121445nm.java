package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.5nm */
/* loaded from: classes4.dex */
public final class C121445nm implements InterfaceC163827l7 {
    /* JADX WARN: Removed duplicated region for block: B:120:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x009b  */
    @Override // p000X.InterfaceC163827l7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        boolean z;
        String str;
        QuickPromotionDefinition.TemplateType templateType;
        String str2;
        String str3;
        C24750yX.A0G(c119195jf, 0);
        C24750yX.A0G(c121415nj, 1);
        QuickPromotionDefinition quickPromotionDefinition = c119195jf.A00;
        if (!quickPromotionDefinition.isExposureHoldout && !quickPromotionDefinition.A08() && quickPromotionDefinition.A03() == null && quickPromotionDefinition.A01() == null && quickPromotionDefinition.A00() == null && !quickPromotionDefinition.A07()) {
            HashSet hashSet = new HashSet();
            C124865uH c124865uH = (C124865uH) c119195jf.A03.getValue();
            if (c124865uH == null) {
                str = "No creatives";
            } else {
                C0K4 c0k4 = c124865uH.A02;
                InterfaceC136636aq interfaceC136636aq = (InterfaceC136636aq) c0k4.getValue();
                QuickPromotionDefinition.TemplateType templateType2 = QuickPromotionDefinition.TemplateType.A09;
                QuickPromotionDefinition.TemplateType templateType3 = quickPromotionDefinition.template;
                if (templateType2 == templateType3 || QuickPromotionDefinition.TemplateType.A0D == templateType3 || QuickPromotionDefinition.TemplateType.A0B == templateType3 || QuickPromotionDefinition.TemplateType.A0p == templateType3 || QuickPromotionDefinition.TemplateType.A0L == templateType3 || QuickPromotionDefinition.TemplateType.A0x == templateType3 || QuickPromotionDefinition.TemplateType.A0P == templateType3) {
                    z = true;
                    if (z) {
                        QuickPromotionDefinition.TemplateType templateType4 = QuickPromotionDefinition.TemplateType.A0p;
                        if (templateType4 != templateType3 && QuickPromotionDefinition.TemplateType.A0L != templateType3 && QuickPromotionDefinition.TemplateType.A0x != templateType3 && QuickPromotionDefinition.TemplateType.A0J != templateType3 && QuickPromotionDefinition.TemplateType.A0O != templateType3 && QuickPromotionDefinition.TemplateType.A0C != templateType3 && ((str2 = c124865uH.A00.title) == null || str2.length() == 0)) {
                            hashSet.add("Title is null/empty");
                        }
                        if (!c119195jf.A00()) {
                            List<InterfaceC136636aq> listA1H = AbstractC16250gj.A1H((InterfaceC136636aq) c0k4.getValue(), (InterfaceC136636aq) c124865uH.A03.getValue(), (InterfaceC136636aq) c124865uH.A01.getValue());
                            if ((listA1H instanceof Collection) && listA1H.isEmpty()) {
                                templateType = quickPromotionDefinition.template;
                                if (templateType4 != templateType) {
                                    hashSet.add("No button dismisses promotion");
                                }
                            } else {
                                for (InterfaceC136636aq interfaceC136636aq2 : listA1H) {
                                    if (interfaceC136636aq2 != null && ((C124875uI) interfaceC136636aq2).A00.dismissPromotion) {
                                        break;
                                    }
                                }
                                templateType = quickPromotionDefinition.template;
                                if (templateType4 != templateType && QuickPromotionDefinition.TemplateType.A0J != templateType) {
                                    hashSet.add("No button dismisses promotion");
                                }
                            }
                        }
                        if (interfaceC136636aq == null) {
                            str = "Primary Action is null";
                        } else {
                            String str4 = ((C124875uI) interfaceC136636aq).A00.title;
                            if (str4 == null || str4.length() == 0) {
                                hashSet.add("Primary Action title is null/empty");
                            }
                        }
                    } else {
                        if (interfaceC136636aq != null) {
                        }
                        if (!hashSet.isEmpty()) {
                            return AbstractC124735u2.A02(new C159147d9(hashSet), "invalidContent");
                        }
                    }
                    QuickPromotionDefinition.Action action = ((C124875uI) interfaceC136636aq).A00;
                    str3 = action.url;
                    if ((str3 != null || str3.length() == 0) && !action.dismissPromotion) {
                        hashSet.add("Primary Action url is null/empty");
                    }
                    if (!hashSet.isEmpty()) {
                    }
                } else {
                    z = false;
                    if (QuickPromotionDefinition.TemplateType.A0O == templateType3) {
                    }
                    if (z) {
                    }
                    QuickPromotionDefinition.Action action2 = ((C124875uI) interfaceC136636aq).A00;
                    str3 = action2.url;
                    if (str3 != null) {
                        hashSet.add("Primary Action url is null/empty");
                        if (!hashSet.isEmpty()) {
                        }
                    } else {
                        hashSet.add("Primary Action url is null/empty");
                        if (!hashSet.isEmpty()) {
                        }
                    }
                }
            }
            hashSet.add(str);
            if (!hashSet.isEmpty()) {
            }
        }
        return AbstractC124735u2.A00();
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_definition_validator_content";
    }
}
