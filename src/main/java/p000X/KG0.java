package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes8.dex */
public final class KG0 implements InterfaceC90334Jk {
    public static final KG0 A00 = new KG0();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C37392HpU c37392HpU = new C37392HpU(context, null);
        if (c37392HpU.A0N) {
            c37392HpU.A0N = false;
            c37392HpU.requestLayout();
        }
        c37392HpU.A0K = false;
        c37392HpU.invalidate();
        c37392HpU.A04 = C0CS.A00(context, 52.0f);
        c37392HpU.requestLayout();
        Drawable drawable = context.getDrawable(C01903.switch_track);
        Drawable drawable2 = c37392HpU.A0E;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        c37392HpU.A0E = drawable;
        if (drawable != null) {
            drawable.setCallback(c37392HpU);
        }
        c37392HpU.requestLayout();
        Drawable drawable3 = context.getDrawable(C01903.switch_thumb);
        Drawable drawable4 = c37392HpU.A0D;
        if (drawable4 != null) {
            drawable4.setCallback(null);
        }
        c37392HpU.A0D = drawable3;
        if (drawable3 != null) {
            drawable3.setCallback(c37392HpU);
        }
        c37392HpU.requestLayout();
        return c37392HpU;
    }
}
