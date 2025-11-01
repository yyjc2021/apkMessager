package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.login.p006ui.LogoutFragment;
import com.facebook.messaging.auth.LaunchScreenActivity;

/* renamed from: X.1Po */
/* loaded from: classes2.dex */
public final class C30771Po {
    public final Context A00;
    public final C30781Pp A01;
    public final C0M4 A02;
    public final C06I A03;

    public C30771Po() {
        Context context = (Context) AbstractC272018e.A08(null, null, 66026);
        C06I c06i = (C06I) C272118f.A01(3);
        C30781Pp c30781Pp = (C30781Pp) AbstractC272018e.A08(null, null, 65792);
        this.A02 = new C271818c(65663);
        this.A00 = context;
        this.A03 = c06i;
        this.A01 = c30781Pp;
    }

    public void A00() {
        if (C18N.A1X(C1CO.A03(), 72342629542536156L)) {
            C18N.A1I(C18P.A0V(this.A02), C1YC.A0t, true);
        }
        C070909i c070909iA06 = this.A03.A06();
        Context context = this.A00;
        Intent intentA0E = C18N.A0E(context, LaunchScreenActivity.class);
        intentA0E.putExtra("orca:loginparam:LoginFragmentState", LogoutFragment.class.getName());
        intentA0E.setFlags(268435456);
        c070909iA06.A0B(context, intentA0E);
    }
}
