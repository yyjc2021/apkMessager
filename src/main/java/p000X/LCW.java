package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LCW {
    public InterstitialTriggerContext A00;
    public MVj A01;
    public QuickPromotionDefinition A02;
    public final C273418w A03;
    public final C1Ae A04;

    public LCW(C1Ae c1Ae) {
        this.A04 = c1Ae;
        this.A03 = AbstractC165647oU.A0L(c1Ae, 448);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, LCW lcw, LC1 lc1, QuickPromotionDefinition quickPromotionDefinition) {
        QuickPromotionDefinition.TemplateType templateType;
        ImmutableMap<String, String> immutableMap;
        C6Y8 c6y8;
        if (quickPromotionDefinition.equals(lcw.A02) && C24750yX.areEqual(interstitialTrigger.A01, lcw.A00)) {
            return;
        }
        InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
        lcw.A02 = quickPromotionDefinition;
        lcw.A00 = interstitialTriggerContext;
        MVj mVjA00 = AbstractC47224MeX.A00(ViewOnClickListenerC48818NbV.A00(lc1, 101), interstitialTriggerContext, quickPromotionDefinition, ((HTL) C273418w.A0D(lcw.A03)).A1H((Context) AbstractC93744aC.A0f(lcw.A04, 66026), fbUserSession, interstitialTrigger, quickPromotionDefinition.A05(), quickPromotionDefinition, "3545"));
        lcw.A01 = mVjA00;
        QuickPromotionDefinition quickPromotionDefinition2 = lcw.A02;
        if (quickPromotionDefinition2 == null || quickPromotionDefinition2.A01() == null || !C18N.A1X(C1CO.A08(), 36310521103909292L)) {
            C27294Cs9 c27294Cs9 = null;
            C27294Cs9 c27294Cs92 = null;
            Object obj = null;
            String strA10 = ECH.A10(null, mVjA00.A06);
            String strA102 = ECH.A10(null, mVjA00.A02);
            String strA103 = ECH.A10(null, mVjA00.A03);
            QuickPromotionDefinition quickPromotionDefinition3 = lcw.A02;
            if (quickPromotionDefinition3 != null && (immutableMap = quickPromotionDefinition3.templateParameters) != null) {
                obj = immutableMap.get("should_crop_image_with_radius");
            }
            Boolean boolValueOf = Boolean.valueOf(C24750yX.areEqual(obj, "true"));
            CharSequence charSequence = mVjA00.A04;
            if (charSequence != null && charSequence.length() != 0) {
                QuickPromotionDefinition quickPromotionDefinition4 = lcw.A02;
                c27294Cs92 = new C27294Cs9(ViewOnClickListenerC48818NbV.A00(mVjA00, 102), (quickPromotionDefinition4 == null || (templateType = quickPromotionDefinition4.template) == null || templateType != QuickPromotionDefinition.TemplateType.A0g) ? MFO.PRIMARY : MFO.SECONDARY, charSequence);
            }
            CharSequence charSequence2 = mVjA00.A05;
            if (charSequence2 != null && charSequence2.length() != 0) {
                c27294Cs9 = new C27294Cs9(ViewOnClickListenerC48818NbV.A00(mVjA00, 103), MFO.SECONDARY, charSequence2);
            }
            c6y8 = new C6Y8(new C49618NrX(mVjA00, 2), lc1, c27294Cs9, c27294Cs92, boolValueOf, null, strA102, strA103, strA10);
        } else {
            QuickPromotionDefinition quickPromotionDefinition5 = lcw.A02;
            C6Y6 c6y6 = new C6Y6();
            c6y6.A00 = interstitialTrigger;
            c6y6.A03 = "3545";
            c6y6.A02 = quickPromotionDefinition5;
            c6y6.A01 = lc1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6y8 = c6y6;
        }
        lc1.A01(c6y8);
    }
}
