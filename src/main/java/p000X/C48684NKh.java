package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.NKh */
/* loaded from: classes9.dex */
public final class C48684NKh {
    public final C0M4 A01 = AbstractC36436HSr.A0Y();
    public final C0M4 A00 = AbstractC93744aC.A0F();

    public static void A00(C48684NKh c48684NKh, String str, String str2, String str3, boolean z) {
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(z ? C1OD.A03 : C1OD.A04, AbstractC93734aB.A0J(c48684NKh.A01), "initial_app_launch_uid_experiment_exposure");
        if (c62112rgA0K.isSampled()) {
            C0M4 c0m4 = c48684NKh.A00;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28051Cd c28051Cd = LEY.A00;
            if (C18N.A1W(fbSharedPreferencesA0Q, C18N.A0S(c28051Cd.A06(AbstractC10760Rg.A0Z(str, "/")), str2))) {
                return;
            }
            c62112rgA0K.A7f(C18M.A00(1266), str3);
            c62112rgA0K.A7f(AbstractC50862Ofx.A00(6), str);
            c62112rgA0K.A7f("exposed_userid", str2);
            c62112rgA0K.Beo();
            AbstractC22359AkK.A1Q(C18P.A0V(c0m4), C18N.A0S(c28051Cd.A06(AbstractC10760Rg.A0Z(str, "/")), str2));
        }
    }

    public static void A01(C48684NKh c48684NKh, String str, String str2, boolean z) {
        C62112rg c62112rgA0K = AbstractC93734aB.A0K(z ? C1OD.A03 : C1OD.A04, AbstractC93734aB.A0J(c48684NKh.A01), "initial_app_launch_experiment_exposure");
        if (c62112rgA0K.isSampled()) {
            C0M4 c0m4 = c48684NKh.A00;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28051Cd c28051Cd = LEY.A00;
            if (C18N.A1W(fbSharedPreferencesA0Q, C18N.A0S(c28051Cd, str))) {
                return;
            }
            c62112rgA0K.A7f("exp_name", str);
            c62112rgA0K.A7f("exp_group", str2);
            c62112rgA0K.Beo();
            AbstractC22359AkK.A1Q(C18P.A0V(c0m4), C18N.A0S(c28051Cd, str));
        }
    }
}
