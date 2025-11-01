package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.9kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203189kL {
    public static final GradientDrawable A00(Context context, MigColorScheme migColorScheme) {
        if (migColorScheme == null) {
            migColorScheme = LightColorScheme.A00();
        }
        int iA00 = AbstractC53852aZ.A00(migColorScheme, C0BV.A01(migColorScheme.BHB()) ? 872415231 : 167772160);
        Drawable drawable = context.getDrawable(C01903.m4_preview_background);
        C24750yX.A0K(drawable, AbstractC36434HSp.A00(1));
        GradientDrawable gradientDrawable = (GradientDrawable) drawable;
        gradientDrawable.setColor(iA00);
        return gradientDrawable;
    }
}
