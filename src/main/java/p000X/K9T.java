package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes8.dex */
public final class K9T implements L0J {
    public static final String __redex_internal_original_name = "TapToLoadOnClickHandler$1";
    public final /* synthetic */ C40264J7f A00;
    public final /* synthetic */ C28991He A01;

    public K9T(C40264J7f c40264J7f, C28991He c28991He) {
        this.A00 = c40264J7f;
        this.A01 = c28991He;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        String str;
        C40264J7f c40264J7f = this.A00;
        C0M4 c0m4 = c40264J7f.A03;
        FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
        C28991He c28991He = this.A01;
        C0K4 c0k4 = c28991He.A0U;
        if (!fbSharedPreferencesA0Q.Ac7(C18N.A0T(c0k4), false) && !AbstractC93734aB.A0t(((C41801sJ) AbstractC93734aB.A0S(c40264J7f.A02)).A0B).A06("semi_free_messenger_received_interstitial")) {
            FbSharedPreferences fbSharedPreferencesA0Q2 = C18N.A0Q(c0m4);
            C0K4 c0k42 = c28991He.A0V;
            C18O.A1H(C18P.A0V(c0m4), C18N.A0T(c0k42), fbSharedPreferencesA0Q2.Atr(C18N.A0T(c0k42), 0));
        }
        AbstractC93734aB.A0S(c40264J7f.A02).A0O(c40264J7f.A07);
        if (!C18N.A0Q(c0m4).Ac7(C18N.A0T(c0k4), false) && (str = c40264J7f.A06) != null) {
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.CkF(C18N.A0T(c28991He.A0Z), str);
            c48cA0V.commit();
        }
        c40264J7f.A01.Buc();
    }
}
