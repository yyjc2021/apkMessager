package p000X;

import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* loaded from: classes9.dex */
public abstract class N6L {
    public static final QuickPromotionDefinition.ImageParameters A00(QuickPromotionDefinition.Creative creative, Integer num) {
        String str;
        String str2;
        C24750yX.A0I(creative, num);
        QuickPromotionDefinition.ImageParameters imageParameters = creative.animatedImageParams;
        QuickPromotionDefinition.ImageParameters imageParameters2 = creative.imageParams;
        if (imageParameters != null && (str2 = imageParameters.uri) != null && str2.length() != 0) {
            return imageParameters;
        }
        if (imageParameters2 == null || (str = imageParameters2.uri) == null || str.length() == 0) {
            return null;
        }
        return imageParameters2;
    }

    public static final void A01(FbDraweeView fbDraweeView, QuickPromotionDefinition.Creative creative) {
        String str;
        C24750yX.A0I(creative, fbDraweeView);
        QuickPromotionDefinition.ImageParameters imageParameters = creative.imageParams;
        if (imageParameters == null || (str = imageParameters.name) == null || str.length() == 0) {
            return;
        }
        fbDraweeView.setContentDescription(str);
    }
}
