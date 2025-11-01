package com.facebook.oxygen.preloads.integration.install.fb4a.silverstone;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import p000X.AbstractC36435HSq;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2J0;
import p000X.C50202Iy;

/* loaded from: classes8.dex */
public final class MetaAiLogoImageView extends AppCompatImageView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiLogoImageView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(context);
    }

    private final void A00(Context context) throws Resources.NotFoundException {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setShape(1);
        gradientDrawableA0c.setOrientation(GradientDrawable.Orientation.BL_TR);
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = -15461356;
        iArrA1Z[1] = -14474461;
        gradientDrawableA0c.setColors(iArrA1Z);
        setBackground(gradientDrawableA0c);
        C50202Iy c50202Iy = C50202Iy.A01;
        C24750yX.A0C(c50202Iy);
        C24750yX.A0G(fbUserSessionA0K, 0);
        setImageDrawable(c50202Iy.A04(context, fbUserSessionA0K, C2J0.A0C));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiLogoImageView(Context context) throws Resources.NotFoundException {
        super(context, null);
        C24750yX.A0G(context, 1);
        A00(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiLogoImageView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00(context);
    }
}
