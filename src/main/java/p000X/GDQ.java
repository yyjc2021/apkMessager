package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GDQ {
    public HTL A00;
    public C1Ae A01;

    public static final void A00(C34820Gfu c34820Gfu, GDQ gdq, boolean z) {
        c34820Gfu.A01 = Integer.valueOf(((MigColorScheme) AbstractC93744aC.A0f(gdq.A01, 66203)).Ajy());
        c34820Gfu.A02 = z;
    }

    public final C34820Gfu A01(Context context, int i) {
        C24750yX.A0G(context, 0);
        return A02(context, i, false);
    }

    public final C34820Gfu A02(Context context, int i, boolean z) {
        C34820Gfu c34820Gfu = new C34820Gfu(context, C18N.A0t(context, i));
        A00(c34820Gfu, this, z);
        return c34820Gfu;
    }

    public final C34820Gfu A03(Context context, String str) {
        C34820Gfu c34820GfuA0A = this.A00.A0A(context, str);
        C24750yX.A0F(c34820GfuA0A);
        A00(c34820GfuA0A, this, false);
        return c34820GfuA0A;
    }
}
