package p000X;

import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes6.dex */
public final class CEJ extends AbstractC1519779e implements InterfaceC162757jJ, InterfaceC119305js {
    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        C24750yX.A0G(contextualFilter, 1);
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) AbstractC29061Hl.A06(C18P.A0K(), 82339);
        return AbstractC22359AkK.A1b(thirdPartyAppsSettingsRepository.A0F) && !thirdPartyAppsSettingsRepository.A0A.containsKey(Integer.valueOf(Integer.parseInt(contextualFilter._value)));
    }

    @Override // p000X.InterfaceC162757jJ
    public void BTv(C27048Cnz c27048Cnz) {
        AbstractC42681u7.A02(null, null, new C22380Akg(c27048Cnz, (InterfaceC09350Kg) null, 45, 42), AbstractC93754aD.A10(), 3);
    }
}
