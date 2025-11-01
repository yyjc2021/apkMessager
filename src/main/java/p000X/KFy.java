package p000X;

import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KFy implements InterfaceC90334Jk {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Drawable A02;
    public final /* synthetic */ Drawable A03;
    public final /* synthetic */ Drawable A04;

    public KFy(Drawable drawable, Drawable drawable2, Drawable drawable3, int i, int i2) {
        this.A03 = drawable;
        this.A02 = drawable2;
        this.A04 = drawable3;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        Drawable drawable = this.A03;
        Drawable drawable2 = this.A02;
        Drawable drawable3 = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        AbstractC93764aE.A0k(2, drawable, drawable2, drawable3);
        C37300Hmo c37300Hmo = new C37300Hmo(context);
        c37300Hmo.A08 = drawable;
        c37300Hmo.A07 = drawable2;
        c37300Hmo.A09 = drawable3;
        Context context2 = c37300Hmo.getContext();
        float f = i;
        int iApplyDimension = (int) TypedValue.applyDimension(1, f, C18O.A08(context2));
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, i2, C18O.A08(context2));
        float f2 = f * 0.48f;
        c37300Hmo.A00 = AbstractC36435HSq.A0Q();
        float fA01 = AbstractC36435HSq.A01(iApplyDimension);
        float f3 = (-fA01) - f2;
        float f4 = fA01 + f2;
        c37300Hmo.A0A = new PathInterpolator(0.0f, 0.0f, 0.55f, 1.0f);
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.moveTo(0.0f, 0.0f);
        float f5 = f3 - 25.0f;
        pathA0W.cubicTo(f5, 20.0f, f5, 25.0f, f3, 0.0f);
        c37300Hmo.A01 = pathA0W;
        c37300Hmo.A04 = new PathMeasure(pathA0W, false);
        Path pathA0W2 = AbstractC36435HSq.A0W();
        pathA0W2.moveTo(f3, 0.0f);
        pathA0W2.lineTo(f4, 0.0f);
        c37300Hmo.A02 = pathA0W2;
        c37300Hmo.A05 = new PathMeasure(pathA0W2, false);
        Path pathA0W3 = AbstractC36435HSq.A0W();
        pathA0W3.moveTo(f4, 0.0f);
        float f6 = f4 + 25.0f;
        pathA0W3.cubicTo(f6, 20.0f, f6, 20.0f, 0.0f, 0.0f);
        c37300Hmo.A03 = pathA0W3;
        c37300Hmo.A06 = new PathMeasure(pathA0W3, false);
        ImageView imageView = new ImageView(context);
        c37300Hmo.A0D = imageView;
        imageView.setImageDrawable(drawable3);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension2, 17));
        imageView.setTranslationX(f3);
        imageView.setTranslationZ(-1.0f);
        imageView.setRotation(-20.0f);
        imageView.setScaleX(0.67f);
        imageView.setScaleY(0.67f);
        c37300Hmo.addView(imageView);
        ImageView imageView2 = new ImageView(context);
        c37300Hmo.A0B = imageView2;
        imageView2.setImageDrawable(drawable2);
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension2, 17));
        imageView2.setTranslationX(f4);
        imageView2.setTranslationZ(-1.0f);
        imageView2.setRotation(20.0f);
        imageView2.setScaleX(0.67f);
        imageView2.setScaleY(0.67f);
        c37300Hmo.addView(imageView2);
        ImageView imageView3 = new ImageView(context);
        c37300Hmo.A0C = imageView3;
        imageView3.setImageDrawable(drawable);
        imageView3.setLayoutParams(new FrameLayout.LayoutParams(iApplyDimension, iApplyDimension2, 17));
        c37300Hmo.addView(imageView3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37300Hmo;
    }
}
