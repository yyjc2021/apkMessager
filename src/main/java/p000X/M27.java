package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class M27 extends CustomFrameLayout {
    public FbUserSession A00;
    public LithoView A01;
    public MigColorScheme A02;
    public Function0 A03;

    public static final void A00(FbUserSession fbUserSession, M27 m27) {
        LithoView lithoView = m27.A01;
        Resources resources = lithoView.A0A.A0C.getResources();
        lithoView.A10(new C25084BqD(ViewOnClickListenerC48818NbV.A00(m27, 82), fbUserSession, null, m27.A02, null, resources.getString(2132019173), resources.getString(2132019168), resources.getString(2132019169), false));
    }
}
