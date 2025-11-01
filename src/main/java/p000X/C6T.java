package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* loaded from: classes6.dex */
public final class C6T extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "AvatarPreferenceFragment";
    public FbUserSession A00;
    public C2CD A02;
    public CVE A03;
    public boolean A04;
    public boolean A05;
    public final C0K4 A0B = C22445All.A00(this, 21);
    public final C0K4 A0C = AnonymousClass016.A01(C29259Dpk.A00);
    public final C0K4 A0A = AnonymousClass016.A01(C29258Dpj.A00);
    public final C0K4 A09 = C22445All.A00(this, 19);
    public final C0K4 A07 = C22445All.A00(this, 18);
    public final C0K4 A08 = AnonymousClass016.A01(C29257Dpi.A00);
    public final C0K4 A06 = AnonymousClass016.A01(C29256Dph.A00);
    public final C0K4 A0D = C22445All.A00(this, 22);
    public TriState A01 = TriState.UNSET;

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1713449498);
        this.A00 = C18P.A0L(this);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(121786314, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1847450655);
        super.onDestroy();
        CVE cve = this.A03;
        if (cve != null) {
            AbstractC22357AkI.A1V(cve.A03);
        }
        this.A03 = null;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C0M4 c0m4 = ((D3B) C1C7.A02(requireContext(), fbUserSession, 82869)).A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28061Ce c28061Ce = D3B.A03;
        int iA05 = C18N.A05(fbSharedPreferencesA0R, c28061Ce);
        C48c c48cA0U = C18P.A0U(c0m4);
        c48cA0U.Ck8(c28061Ce, (iA05 + 1) % SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        c48cA0U.commitImmediately();
        C0DX.A08(-571136937, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2113126397);
        super.onResume();
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A05(Property.ICON_TEXT_FIT_WIDTH, Integer.valueOf(AbstractC93744aC.A05(this).getDisplayMetrics().widthPixels / 2));
        C1E6.A0E(C28534DcO.A00(this, 7), ((C1OB) this.A0B.getValue()).A06(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BAB.class, null, "FbAvatarSettingsQuery", null, "fbandroid", null, -298915296, 0, 1124669L, 1124669L, false, true))), (Executor) this.A0C.getValue());
        if (this.A01 == TriState.UNSET) {
            this.A08.getValue();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36320043046748090L)) {
                ((C141316jM) ((C26076CQt) this.A0D.getValue()).A00.getValue()).A00(C22557Anc.A01(C22557Anc.A01(this, 18), 21));
            }
        }
        CVE cve = this.A03;
        if (cve != null) {
            C273418w c273418wA02 = AbstractC29061Hl.A02(cve.A01, 66868);
            if (cve.A05 && C18N.A1X(C273418w.A09(c273418wA02), 36320498312823228L)) {
                cve.A05 = false;
                cve.A06 = true;
            }
            if (cve.A06 && cve.A04) {
                cve.A06 = false;
                cve.A04 = false;
                cve.A02.invoke();
            }
        }
        C0DX.A08(-1437807631, iA02);
    }
}
