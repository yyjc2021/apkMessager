package p000X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.MgR */
/* loaded from: classes9.dex */
public abstract class AbstractC47338MgR {
    public static final void A00(Fragment fragment, String str) {
        String str2;
        String str3 = (String) NMy.A03.A0S();
        if (str3 == null || (str2 = (String) AbstractC12100Xa.A0U(AbstractC18130li.A0M(str3, new char[]{'$'}, 0))) == null) {
            str2 = StrictModeDI.empty;
        }
        NMy.A01(null, str2, AnonymousClass001.A0T(AbstractC10760Rg.A12("Prompt display parameter for ", str, " of ", str2, " is not available")));
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
