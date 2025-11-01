package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.NBo */
/* loaded from: classes9.dex */
public abstract class AbstractC48598NBo {
    public static final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, OOY.A00);
    public static final C273418w A00 = C273518x.A00(115617);

    public static LD7 A00(Context context) {
        C47653Mly c47653Mly = (C47653Mly) AbstractC272018e.A05(66311);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(C273318u.A01(context, 66203));
        if (!(context instanceof FragmentActivity)) {
            throw AnonymousClass001.A0P("Activity is not a FragmentActivity");
        }
        Fragment fragment = (Fragment) AbstractC22353AkE.A11(((FragmentActivity) context).BH4()).get(0);
        C24750yX.A0F(fragment);
        return LGQ.A00(fragment, c47653Mly, migColorSchemeA0o, null, null, 24);
    }
}
