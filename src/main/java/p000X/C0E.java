package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class C0E extends DKB {
    public final /* synthetic */ B4l A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0E(View view, B4l b4l) {
        this.A00 = b4l;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b4l.A06);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4l.A03);
        super(view, b4l.getParentFragmentManager(), (C2ON) b4l.A05.getValue(), fbUserSessionA0C, migColorSchemeA0o, false);
    }
}
