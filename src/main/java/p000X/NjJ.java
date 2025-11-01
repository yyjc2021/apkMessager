package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes9.dex */
public final class NjJ implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A08(NjJ.class, "quick_promotion_interstitial");
    public static final String __redex_internal_original_name = "QuickPromotionImageFetcher";
    public final Context A00 = FbInjector.A00();
    public final C273418w A01 = C273518x.A00(32785);

    public static final C2CD A00(QuickPromotionDefinition.Creative creative, Integer num) {
        String str;
        String str2;
        C2F8 c2f8A01;
        String str3;
        String str4;
        C24750yX.A0I(creative, num);
        QuickPromotionDefinition.ImageParameters imageParametersA00 = N6L.A00(creative, num);
        C112745Qc c112745Qc = new C112745Qc();
        c112745Qc.A00 = -1;
        C82713sZ c82713sZ = new C82713sZ(c112745Qc);
        QuickPromotionDefinition.ImageParameters imageParameters = creative.animatedImageParams;
        QuickPromotionDefinition.ImageParameters imageParameters2 = creative.imageParams;
        if (imageParameters != null && (str3 = imageParameters.uri) != null && str3.length() != 0 && imageParametersA00 != null && (str4 = imageParametersA00.uri) != null) {
            c2f8A01 = C2F8.A01(C0C4.A04(str4));
            c2f8A01.A04 = c82713sZ;
        } else {
            if (imageParameters2 == null || (str = imageParameters2.uri) == null || str.length() == 0 || imageParametersA00 == null || (str2 = imageParametersA00.uri) == null) {
                return null;
            }
            c2f8A01 = C2F8.A01(C0C4.A04(str2));
        }
        return c2f8A01.A04();
    }

    public final int A01(QuickPromotionDefinition.Creative creative, QuickPromotionDefinition.ImageParameters imageParameters) throws Resources.NotFoundException {
        Resources resources;
        int i;
        C24750yX.A0I(imageParameters, creative);
        int i2 = imageParameters.width;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = imageParameters.scale;
        if (f2 > 0.0f && f < f2) {
            i2 = (int) ((imageParameters.width * (f / f2)) + 0.5d);
        }
        QuickPromotionDefinition.TemplateType templateType = creative.template;
        if (templateType != null && templateType != QuickPromotionDefinition.TemplateType.A0w) {
            int iOrdinal = templateType.ordinal();
            if (iOrdinal == 13) {
                resources = this.A00.getResources();
                i = 2132344937;
            } else if (iOrdinal == 14) {
                resources = this.A00.getResources();
                i = C01882._name_removed__res_0x7f1900e8;
            } else if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) {
                resources = this.A00.getResources();
                i = C01882._name_removed__res_0x7f1900b7;
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(i);
            if (dimensionPixelSize != -1) {
                return Math.min(i2, dimensionPixelSize);
            }
        }
        return i2;
    }

    public final ImmutableMap A02(QuickPromotionDefinition quickPromotionDefinition) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        ImmutableList immutableListA06 = quickPromotionDefinition.A06();
        int size = immutableListA06.size();
        for (int i = 0; i < size; i++) {
            C2CD c2cdA00 = A00((QuickPromotionDefinition.Creative) AbstractC93744aC.A0g(immutableListA06, i), C0RG.A00);
            if (c2cdA00 != null) {
                AbstractC44814L6t.A1O(builderA0O, c2cdA00, i);
            }
        }
        return AbstractC93744aC.A0R(builderA0O);
    }
}
