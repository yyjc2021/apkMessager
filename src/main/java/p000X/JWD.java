package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.widget.ImageView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes8.dex */
public final class JWD {
    public C0M4 A00;
    public C1Ae A01;

    public static Drawable A00(Resources resources, MigColorScheme migColorScheme, int i) throws Resources.NotFoundException {
        Drawable drawable = resources.getDrawable(i);
        if (drawable == null) {
            return null;
        }
        Drawable drawableMutate = drawable.mutate();
        C24750yX.A0C(drawableMutate);
        drawableMutate.setColorFilter(migColorScheme.AeB(), PorterDuff.Mode.MULTIPLY);
        return drawableMutate;
    }

    public final I04 A01(Context context) {
        String str;
        C24750yX.A0G(context, 0);
        I04 i04 = new I04(context, C01942._name_removed__res_0x7f1f0502, C01932._name_removed__res_0x7f1e021c);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC93744aC.A0f(this.A01, 66203);
        C0M4 c0m4 = this.A00;
        i04.A0N(new InsetDrawable(A00(ECK.A0C(c0m4), migColorScheme, C01892.m4_tooltip_background), 0, -ECK.A0C(c0m4).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), 0, ECK.A0C(c0m4).getDimensionPixelSize(C01882._name_removed__res_0x7f19002f)));
        Drawable drawableA00 = A00(ECK.A0C(c0m4), migColorScheme, C01892.m4_tooltip_above_nub);
        ImageView imageView = i04.A06;
        if (imageView == null) {
            str = "nubAbove";
        } else {
            imageView.setImageDrawable(drawableA00);
            Drawable drawableA002 = A00(ECK.A0C(c0m4), migColorScheme, C01892.m4_tooltip_below_nub);
            ImageView imageView2 = i04.A07;
            if (imageView2 == null) {
                str = "nubBelow";
            } else {
                imageView2.setImageDrawable(drawableA002);
                int iB7S = migColorScheme.B7S();
                FbTextView fbTextView = i04.A0A;
                if (fbTextView == null) {
                    str = "title";
                } else {
                    fbTextView.setTextColor(iB7S);
                    int iB7S2 = migColorScheme.B7S();
                    FbTextView fbTextView2 = i04.A09;
                    if (fbTextView2 != null) {
                        fbTextView2.setTextColor(iB7S2);
                        return i04;
                    }
                    str = "description";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
