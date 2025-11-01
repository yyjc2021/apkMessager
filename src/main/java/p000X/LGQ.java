package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes9.dex */
public abstract /* synthetic */ class LGQ {
    public static /* synthetic */ LD7 A00(Fragment fragment, C47653Mly c47653Mly, MigColorScheme migColorScheme, MZB mzb, C1071251k c1071251k, int i) {
        MZB mzb2 = mzb;
        if ((i & 8) != 0) {
            mzb2 = null;
        }
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(fragment.requireContext());
        AbstractC22360AkL.A1N(migColorScheme, fbUserSessionA08);
        HXU.A00(fragment.requireContext());
        C273418w.A0G(c47653Mly.A00);
        return new LD7(fragment, fbUserSessionA08, migColorScheme, mzb2, c1071251k);
    }
}
