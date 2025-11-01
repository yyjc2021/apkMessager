package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IZG extends AbstractC41979JtA {
    public Drawable A00;
    public Drawable A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public J8Q A05;
    public C40638JMg A06;
    public boolean A07;
    public boolean A08;

    public static Drawable A00(Drawable drawable, IZG izg) {
        View viewA04 = izg.A04();
        if (viewA04 != null) {
            Context context = viewA04.getContext();
            C24750yX.A0G(context, 0);
            if ((context.getApplicationInfo().flags & 4194304) != 0 && AbstractC165617oR.A0A(context).getLayoutDirection() == 1) {
                return HV4.A00(drawable);
            }
        }
        return drawable;
    }

    @Override // p000X.AbstractC41979JtA
    public void A0H(C6HZ c6hz, JZM jzm) {
        if (!super.A05.A00().A01) {
            super.A0H(c6hz, jzm);
        }
    }
}
