package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.graphservice.tree.TreeJNI;

/* loaded from: classes7.dex */
public final class GJQ {
    public static final void A00(ImageView imageView, C58462jc c58462jc, int i, int i2) {
        TreeJNI treeJNIA0L = c58462jc.A0L(-525984962, C58462jc.class, 1291861580);
        if (treeJNIA0L != null) {
            double dA04 = ECF.A04(treeJNIA0L);
            double d = i / dA04;
            double dA00 = ECF.A00(treeJNIA0L);
            double d2 = i2 / dA00;
            double dA02 = ECF.A02(treeJNIA0L);
            double dA03 = ECF.A03(treeJNIA0L);
            imageView.setPadding((int) ((-dA02) * d), (int) ((-dA03) * d2), (int) (((dA02 + dA04) - 1.0d) * d), (int) (((dA03 + dA00) - 1.0d) * d2));
        }
    }

    public final void A01(View view, EKZ ekz) {
        C24750yX.A0G(ekz, 1);
        if (view == null || view.getParent() == null) {
            return;
        }
        Context context = view.getContext();
        C24750yX.A0F(context);
        boolean zA00 = AbstractC49292Ff.A00(context);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        RectF rectF = ekz.A01;
        layoutParams.width = (int) rectF.width();
        view.getLayoutParams().height = (int) rectF.height();
        float fWidth = rectF.left;
        if (zA00) {
            fWidth = (fWidth - C18O.A08(context).widthPixels) + ((int) rectF.width());
        }
        view.setTranslationX(fWidth);
        view.setTranslationY(rectF.top);
        view.setRotation((float) ekz.A00);
        view.getParent().requestLayout();
    }
}
