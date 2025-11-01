package p000X;

import android.content.Context;
import android.widget.ImageView;

/* renamed from: X.Sti, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57708Sti {
    public static final void A00(Context context, ImageView imageView, SXA sxa) {
        int i;
        if (sxa != null) {
            int i2 = sxa.iconType;
            int i3 = sxa.tintColor;
            C40984JaE c40984JaEA04 = C95914eP.A04();
            if (context == null) {
                context = imageView.getContext();
            }
            C24750yX.A0F(context);
            imageView.setImageDrawable(c40984JaEA04.A03(context, i2, i3));
            i = 0;
        } else {
            imageView.setImageDrawable(null);
            i = 8;
        }
        imageView.setVisibility(i);
    }
}
