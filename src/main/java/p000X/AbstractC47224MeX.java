package p000X;

import android.view.View;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import redex.C$StoreFenceHelper;

/* renamed from: X.MeX */
/* loaded from: classes9.dex */
public abstract class AbstractC47224MeX {
    /* JADX WARN: Removed duplicated region for block: B:80:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MVj A00(View.OnClickListener onClickListener, InterstitialTriggerContext interstitialTriggerContext, QuickPromotionDefinition quickPromotionDefinition, NM5 nm5) {
        String strA00;
        String strA002;
        boolean z;
        QuickPromotionDefinition.Action action;
        String str;
        if (nm5 == null) {
            throw AnonymousClass001.A0L("QuickPromotionViewHelper is a mandatory param.");
        }
        if (quickPromotionDefinition == null) {
            throw AnonymousClass001.A0L("QuickPromotionDefinition is a mandatory param.");
        }
        MVj mVj = new MVj();
        QuickPromotionDefinition.Creative creativeA05 = quickPromotionDefinition.A05();
        mVj.A06 = AbstractC157667aQ.A00(interstitialTriggerContext, creativeA05 != null ? creativeA05.title : null);
        mVj.A02 = AbstractC157667aQ.A00(interstitialTriggerContext, creativeA05 != null ? creativeA05.content : null);
        strA00 = "";
        if ((creativeA05 != null ? creativeA05.primaryAction : null) != null) {
            QuickPromotionDefinition.Action action2 = creativeA05.primaryAction;
            if (action2 == null || (str = action2.title) == null) {
                str = "";
            }
            strA002 = AbstractC157667aQ.A00(interstitialTriggerContext, str);
        } else {
            strA002 = "";
        }
        mVj.A04 = strA002;
        if (creativeA05 != null && (action = creativeA05.secondaryAction) != null) {
            String str2 = action.title;
            strA00 = AbstractC157667aQ.A00(interstitialTriggerContext, str2 != null ? str2 : "");
        }
        mVj.A05 = strA00;
        if (creativeA05 != null) {
            z = creativeA05.dismissAction != null;
        }
        mVj.A07 = z;
        QuickPromotionDefinition.ImageParameters imageParameters = quickPromotionDefinition.imageParams;
        mVj.A03 = imageParameters != null ? imageParameters.uri : null;
        mVj.A00 = onClickListener;
        mVj.A01 = nm5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mVj;
    }
}
