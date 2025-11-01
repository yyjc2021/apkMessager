package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class JUG {
    public final Paint A00;
    public final JX3 A01;
    public final JX3 A02;
    public final JX3 A03;
    public final JX3 A04;
    public final JX3 A05;
    public final JX3 A06;
    public final JX3 A07;

    public JUG(Context context) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(AbstractC41120JcV.A00(context, C39312Imk.class.getCanonicalName(), R.attr._name_removed__res_0x7f0409b2), C5Z3.A0B);
        this.A01 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.A02 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.A03 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.A05 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListA00 = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 6);
        this.A07 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.A04 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.A06 = JX3.A00(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A00 = paintA0U;
        paintA0U.setColor(colorStateListA00.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
