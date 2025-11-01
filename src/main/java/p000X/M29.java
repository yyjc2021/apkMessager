package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class M29 extends CustomFrameLayout {
    public LithoView A00;
    public MigColorScheme A01;
    public Function0 A02;

    public static final void A00(FbUserSession fbUserSession, M29 m29) throws Resources.NotFoundException {
        D9f d9f = (D9f) C272118f.A01(69450);
        LithoView lithoView = m29.A00;
        Resources resources = lithoView.A0A.A0C.getResources();
        ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbVA00 = ViewOnClickListenerC48818NbV.A00(m29, 83);
        MigColorScheme migColorScheme = m29.A01;
        lithoView.A10(new C25084BqD(viewOnClickListenerC48818NbVA00, fbUserSession, null, migColorScheme, Integer.valueOf(d9f.A03(COA.A06, migColorScheme)), resources.getString(2132019184), resources.getString(2132019181), resources.getString(2132019182), true));
    }

    public final void A0U(FbUserSession fbUserSession, MigColorScheme migColorScheme) throws Resources.NotFoundException {
        C24750yX.A0I(fbUserSession, migColorScheme);
        if (migColorScheme.equals(this.A01)) {
            return;
        }
        A0U(fbUserSession, migColorScheme);
        A00(fbUserSession, this);
    }
}
