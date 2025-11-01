package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.widget.CustomFrameLayout;

/* loaded from: classes9.dex */
public final class M28 extends CustomFrameLayout {
    public C273418w A00;
    public C273418w A01;
    public LithoView A02;
    public InterfaceC161457h9 A03;
    public MigColorScheme A04;

    public static final void A00(FbUserSession fbUserSession, M28 m28) {
        LithoView lithoView = m28.A02;
        Resources resources = lithoView.A0A.A0C.getResources();
        lithoView.A10(new C25084BqD(new ViewOnClickListenerC48816NbT(fbUserSession, m28, 16), fbUserSession, null, m28.A04, null, resources.getString(2132019129), resources.getString(2132019126), resources.getString(2132019127), false));
    }
}
