package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.widget.TextView;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class J7V {
    public Context A00;
    public View A01;
    public TextView A02;
    public TextView A03;
    public FbDraweeView A04;

    public void A00(Integer num, String str, String str2, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        Preconditions.checkNotNull(str);
        this.A03.setText(str);
        TextView textView = this.A02;
        if (str2 == null) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(str2);
        }
        View view = this.A01;
        Context context = this.A00;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 0:
                i2 = C01872._name_removed__res_0x7f180028;
                break;
            case 1:
                i2 = C01872._name_removed__res_0x7f180027;
                break;
            case 2:
                i2 = C01872._name_removed__res_0x7f180330;
                break;
            case 3:
                i2 = C01872._name_removed__res_0x7f18035f;
                break;
            case 4:
                i2 = C01872._name_removed__res_0x7f180302;
                break;
            default:
                i2 = C01872._name_removed__res_0x7f18002a;
                break;
        }
        C18Q.A0L(context, view, i2);
        TextView textView2 = this.A03;
        switch (iIntValue) {
            case 5:
                i3 = C01872._name_removed__res_0x7f18002b;
                break;
            case 6:
                i3 = C01872._name_removed__res_0x7f180302;
                break;
            default:
                i3 = C01872._name_removed__res_0x7f18002a;
                break;
        }
        AbstractC36439HSu.A0z(context, textView2, i3);
        TextView textView3 = this.A02;
        switch (iIntValue) {
            case 5:
            case 6:
                i4 = C01872._name_removed__res_0x7f180029;
                break;
            default:
                i4 = C01872._name_removed__res_0x7f18002a;
                break;
        }
        AbstractC36439HSu.A0z(context, textView3, i4);
        LayerDrawable layerDrawable = (LayerDrawable) context.getResources().getDrawable(i);
        Preconditions.checkNotNull(layerDrawable);
        Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b0a79);
        Preconditions.checkNotNull(drawableFindDrawableByLayerId);
        Drawable drawableMutate = drawableFindDrawableByLayerId.mutate();
        Preconditions.checkNotNull(drawableMutate);
        Resources resources = context.getResources();
        switch (iIntValue) {
            case 5:
            case 6:
                i5 = C01872._name_removed__res_0x7f18002b;
                break;
            default:
                i5 = C01872._name_removed__res_0x7f18002a;
                break;
        }
        Preconditions.checkArgument(layerDrawable.setDrawableByLayerId(R.id._name_removed__res_0x7f0b0a79, C45801zo.A00(resources, drawableMutate, context.getColor(i5))));
        Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b1031);
        Preconditions.checkNotNull(drawableFindDrawableByLayerId2);
        GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId2.mutate();
        Preconditions.checkNotNull(gradientDrawable);
        gradientDrawable.setStroke(AbstractC36438HSt.A09(context), context.getColor(i5));
        gradientDrawable.invalidateSelf();
        this.A04.setBackground(layerDrawable);
    }
}
