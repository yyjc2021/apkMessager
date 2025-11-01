package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Mer, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47244Mer {
    public static final Drawable A00(Context context, MigColorScheme migColorScheme) {
        boolean zA0Q = C24750yX.A0Q(0, context, migColorScheme);
        C33291be c33291be = new C33291be();
        c33291be.A01 = false;
        c33291be.A00 = Boolean.valueOf(zA0Q);
        boolean zA1U = AnonymousClass001.A1U(migColorScheme.CsK(c33291be.A00()));
        int i = C01892.messenger_logo_light;
        if (zA1U) {
            i = C01892.messenger_logo_dark;
        }
        Drawable drawable = context.getDrawable(i);
        if (drawable != null) {
            return drawable;
        }
        throw AnonymousClass001.A0O();
    }
}
