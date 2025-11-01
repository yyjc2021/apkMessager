package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class C0D extends DKB {
    public final /* synthetic */ B6C A00;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0D(View view, B6C b6c) {
        this.A00 = b6c;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b6c.fbUserSession$delegate);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b6c.colorScheme$delegate);
        super(view, b6c.getParentFragmentManager(), (C2ON) b6c.entryPoint$delegate.getValue(), fbUserSessionA0C, migColorSchemeA0o, true);
    }
}
