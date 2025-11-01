package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.login.p006ui.LogoutFragment;
import com.facebook.auth.login.p006ui.OxygenTosAcceptanceFragment;
import com.facebook.messaging.auth.LaunchScreenActivity;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1Pp */
/* loaded from: classes2.dex */
public final class C30781Pp {
    public final C06I A00;

    public C30781Pp(C06I c06i) {
        this.A00 = c06i;
    }

    @NeverInline
    public void A00(Activity activity) {
        Intent intentA0E = C18N.A0E(activity, LaunchScreenActivity.class);
        intentA0E.putExtra("orca:loginparam:LoginFragmentState", OxygenTosAcceptanceFragment.class.getName());
        AbstractC10200Or.A09(activity, intentA0E);
    }

    public void A01(Context context) {
        C1BN.A0D(context);
        Intent intentA0E = C18N.A0E(context, LaunchScreenActivity.class);
        intentA0E.putExtra("orca:loginparam:LoginFragmentState", LogoutFragment.class.getName());
        AbstractC10200Or.A09(context, intentA0E);
    }

    public void A02(Context context, Bundle bundle) {
        C1BN.A0D(context);
        Intent intentA0E = C18N.A0E(context, LaunchScreenActivity.class);
        intentA0E.putExtra("orca:loginparam:LoginFragmentState", LogoutFragment.class.getName());
        intentA0E.putExtras(bundle);
        AbstractC10200Or.A09(context, intentA0E);
    }
}
