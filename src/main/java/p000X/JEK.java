package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes8.dex */
public abstract class JEK {
    public static final I04 A00(Context context, CharSequence charSequence, int i) {
        String str;
        I04 i04 = new I04(context, 1, i);
        i04.A0N(context.getDrawable(C01903.tappable_sticker_tooltip_background));
        Drawable drawableA0D = AbstractC36439HSu.A0D(context, i04);
        ImageView imageView = i04.A06;
        if (imageView == null) {
            str = "nubAbove";
        } else {
            imageView.setImageDrawable(drawableA0D);
            Drawable drawable = context.getDrawable(C01903.tappable_sticker_tooltip_below_triangle);
            ImageView imageView2 = i04.A07;
            if (imageView2 == null) {
                str = "nubBelow";
            } else {
                imageView2.setImageDrawable(drawable);
                i04.A0F(charSequence);
                float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f190017);
                FbTextView fbTextView = i04.A0A;
                if (fbTextView != null) {
                    fbTextView.setTextSize(0, dimension);
                    fbTextView.setTextColor(-16777216);
                    Typeface typefaceA00 = C43911wQ.A00(context, null, C0RG.A00, C0RG.A0C);
                    if (typefaceA00 != null) {
                        fbTextView.setTypeface(typefaceA00);
                    }
                    i04.A03 = -1;
                    i04.A0I(true);
                    return i04;
                }
                str = "title";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
