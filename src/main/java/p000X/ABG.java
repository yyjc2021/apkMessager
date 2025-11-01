package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class ABG implements InterfaceC51822Ri {
    public FbUserSession A00;
    public InterfaceC183898l1 A01;

    @Override // p000X.InterfaceC51822Ri
    public /* bridge */ /* synthetic */ View AMD(Context context) {
        C1932799z c1932799z = new C1932799z(context);
        View viewAMC = this.A01.AMC(c1932799z);
        boolean z = false;
        if (c1932799z.A01 == c1932799z.A02) {
            z = true;
            c1932799z.removeAllViews();
        }
        c1932799z.A01 = viewAMC;
        if (z) {
            c1932799z.addView(viewAMC, new ViewGroup.LayoutParams(-2, -2));
            c1932799z.A02 = viewAMC;
        }
        return c1932799z;
    }
}
