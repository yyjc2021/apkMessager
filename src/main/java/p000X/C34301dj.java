package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.orca.R;

/* renamed from: X.1dj */
/* loaded from: classes2.dex */
public final class C34301dj {
    public static final void A00(final Fragment fragment, C4CP c4cp) {
        C34491e2 c34491e2;
        C24750yX.A0G(c4cp, 1);
        int i = fragment.mFragmentId;
        if ((i == R.id._name_removed__res_0x7f0b13f1 || i == R.id._name_removed__res_0x7f0b08f6) && (fragment instanceof C34491e2) && (c34491e2 = (C34491e2) fragment) != null) {
            c34491e2.A0Q = c4cp;
            c34491e2.A0a = new Runnable() { // from class: X.3Wf
                public static final String __redex_internal_original_name = "SecondaryFolderContentBinder$onAttach$1";

                @Override // java.lang.Runnable
                public final void run() {
                    new C0A7(fragment.getParentFragmentManager());
                }
            };
        }
    }
}
