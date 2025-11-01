package p000X;

import android.app.Activity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OMb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50319OMb extends C0RQ implements Function0 {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ boolean $bumpImpression = true;
    public final /* synthetic */ String $controllerId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ NGT $loginInterstitialStateManager;
    public final /* synthetic */ QuickPromotionDefinition $promotionDefinition;
    public final /* synthetic */ InterstitialTrigger $trigger;
    public final /* synthetic */ NLf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50319OMb(Activity activity, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, QuickPromotionDefinition quickPromotionDefinition, NLf nLf, NGT ngt, String str) {
        super(0);
        this.this$0 = nLf;
        this.$promotionDefinition = quickPromotionDefinition;
        this.$fbUserSession = fbUserSession;
        this.$controllerId = str;
        this.$trigger = interstitialTrigger;
        this.$activity = activity;
        this.$loginInterstitialStateManager = ngt;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C46418Lzn c46418LznA00 = NLf.A00(this.this$0);
        String str = this.$promotionDefinition._promotionId;
        C24750yX.A0G(str, 0);
        AbstractC48704NLq.A01(c46418LznA00, c46418LznA00.A01, AbstractC10760Rg.A0Z("log_impression_", str));
        if (this.$bumpImpression) {
            FbUserSession fbUserSession = this.$fbUserSession;
            QuickPromotionDefinition quickPromotionDefinition = this.$promotionDefinition;
            String str2 = this.$controllerId;
            InterstitialTrigger interstitialTrigger = this.$trigger;
            NM5.A02(AbstractC44812L6r.A0X().A1H(this.$activity, fbUserSession, interstitialTrigger, quickPromotionDefinition.A05(), quickPromotionDefinition, str2), null, null);
        }
        this.$loginInterstitialStateManager.A03(this.$promotionDefinition);
        return C0Es.A00;
    }
}
