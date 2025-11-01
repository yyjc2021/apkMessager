package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JX3 {
    public int A00;
    public ColorStateList A01;
    public ColorStateList A02;
    public ColorStateList A03;
    public Rect A04;
    public C5Z5 A05;

    public static JX3 A00(Context context, int i) throws Resources.NotFoundException {
        C06D.A05(AnonymousClass001.A1N(i), "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, C5Z3.A0C);
        Rect rectA0Z = AbstractC36435HSq.A0Z(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListA00 = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListA002 = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListA003 = AbstractC41822JoF.A00(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        C5Z5 c5z5 = new C5Z5(C5Z5.A03(context, new C5Z6(0.0f), typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0)));
        typedArrayObtainStyledAttributes.recycle();
        JX3 jx3 = new JX3();
        C06D.A00(rectA0Z.left);
        C06D.A00(rectA0Z.top);
        C06D.A00(rectA0Z.right);
        C06D.A00(rectA0Z.bottom);
        jx3.A04 = rectA0Z;
        jx3.A03 = colorStateListA002;
        jx3.A01 = colorStateListA00;
        jx3.A02 = colorStateListA003;
        jx3.A00 = dimensionPixelSize;
        jx3.A05 = c5z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jx3;
    }

    public void A01(TextView textView) {
        C125895wF c125895wF = new C125895wF();
        C125895wF c125895wF2 = new C125895wF();
        C5Z5 c5z5 = this.A05;
        c125895wF.D4a(c5z5);
        c125895wF2.D4a(c5z5);
        c125895wF.A0A(this.A01);
        float f = this.A00;
        ColorStateList colorStateList = this.A02;
        c125895wF.A00.A04 = f;
        c125895wF.invalidateSelf();
        c125895wF.A0B(colorStateList);
        ColorStateList colorStateList2 = this.A03;
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateList2.withAlpha(30), c125895wF, c125895wF2);
        Rect rect = this.A04;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
