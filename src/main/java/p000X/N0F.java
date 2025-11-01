package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public final class N0F {
    public AbstractC120575mF A00;
    public QuickPromotionDefinition.Creative A01;
    public QuickPromotionDefinition A02;
    public boolean A03;

    public final void A00(Context context, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger) {
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(interstitialTrigger);
        C271918d c271918dA00 = C271918d.A00(69398);
        InterfaceC58382jU interfaceC58382jUA0S = ((C58342jQ) C272118f.A01(131098)).A0S(fbUserSession, interstitialTrigger);
        AbstractC120575mF abstractC120575mF = (interfaceC58382jUA0S == null || !(interfaceC58382jUA0S instanceof AnonymousClass356)) ? null : (AbstractC120575mF) interfaceC58382jUA0S;
        this.A00 = abstractC120575mF;
        if (abstractC120575mF != null) {
            c271918dA00.get();
            AbstractC120575mF abstractC120575mF2 = this.A00;
            if (abstractC120575mF2 == null) {
                throw AnonymousClass001.A0O();
            }
            QuickPromotionDefinition quickPromotionDefinitionA00 = N63.A00(context, fbUserSession, abstractC120575mF2);
            this.A02 = quickPromotionDefinitionA00;
            if (quickPromotionDefinitionA00 != null) {
                this.A03 = zA1Z;
                HTL htlA0X = AbstractC44812L6r.A0X();
                QuickPromotionDefinition quickPromotionDefinition = this.A02;
                if (quickPromotionDefinition == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition.A05();
                this.A01 = creativeA05;
                QuickPromotionDefinition quickPromotionDefinition2 = this.A02;
                AbstractC120575mF abstractC120575mF3 = this.A00;
                if (abstractC120575mF3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strAuD = abstractC120575mF3.AuD();
                if (creativeA05 == null) {
                    C24750yX.A0O("creative");
                    throw C0RU.createAndThrow();
                }
                NM5.A02(htlA0X.A1H(context, fbUserSession, interstitialTrigger, creativeA05, quickPromotionDefinition2, strAuD), null, null);
                return;
            }
        }
        this.A03 = false;
    }
}
