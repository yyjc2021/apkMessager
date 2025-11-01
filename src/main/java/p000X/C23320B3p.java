package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.B3p */
/* loaded from: classes6.dex */
public final class C23320B3p extends C62082rd {
    public static final String __redex_internal_original_name = "DailyTimeLimitBlockingScreenFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C26404Ccv A02;
    public C25A A03;
    public MigColorScheme A04;
    public final C273418w A05 = C18N.A0L();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -103941553);
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(layoutInflater.getContext());
        C0DX.A08(-1119225129, iA05);
        return lithoViewA0N;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(871257914);
        super.onResume();
        if (this.A02 == null) {
            str = "presenter";
        } else {
            if (this.A00 != null) {
                requireContext();
                AbstractC272018e.A05(82355);
                D0W.A00(CNV.IMPRESSION, FOO.A03, EnumC26014CNo.PAGE_LOAD);
                C0DX.A08(-878536046, iA02);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = (LithoView) view;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(C273318u.A01(requireContext(), 66204));
        this.A04 = migColorSchemeA0o;
        LithoView lithoView = this.A01;
        if (lithoView == null) {
            str = "lithoView";
        } else if (migColorSchemeA0o == null) {
            str = "colorScheme";
        } else {
            C18P.A11(lithoView, migColorSchemeA0o);
            this.A02 = (C26404Ccv) AbstractC272018e.A05(67931);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                this.A03 = (C25A) C1C7.A05(fbUserSession, 67934);
                C273418w c273418wA01 = C273318u.A01(requireContext(), 66826);
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A05);
                C25A c25a = this.A03;
                if (c25a == null) {
                    str = "scheduledBreaksUserPrefKeyProvider";
                } else {
                    long jAxM = fbSharedPreferencesA0B.AxM(c25a.A02(), 0L);
                    if (jAxM == 0) {
                        return;
                    }
                    C2BR c2br = (C2BR) C273418w.A0D(c273418wA01);
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        c2br.A00(requireContext(), fbUserSession2, AbstractC93744aC.A0P(jAxM)).A02(new DM3(this, 2));
                        return;
                    }
                    str = "fbUserSession";
                }
            } else {
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
