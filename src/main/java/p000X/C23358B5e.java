package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* renamed from: X.B5e, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23358B5e extends C62082rd implements E7Q, E7S {
    public static final int A08 = View.generateViewId();
    public static final String[] A09 = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static final String __redex_internal_original_name = "EventCreationLocationFragment";
    public C41886Jr7 A00;
    public E9J A01;
    public D9H A02;
    public boolean A03;
    public C34921ew A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C26803Cjo A06 = new C26803Cjo(this);
    public final InterfaceC55677Rme A07 = new C42543KBp(this, 0);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = requireArguments().getBoolean("arg_use_elevation_background_color", false);
    }

    @Override // p000X.E7Q
    public void Cwq(E9J e9j) {
        C24750yX.A0G(e9j, 0);
        this.A01 = e9j;
    }

    @Override // p000X.E7S
    public void CzL(C34921ew c34921ew) {
        C24750yX.A0G(c34921ew, 0);
        this.A04 = c34921ew;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        F0m f0m;
        C24750yX.A0G(fragment, 0);
        if (!(fragment instanceof F0m) || (f0m = (F0m) fragment) == null) {
            return;
        }
        C26803Cjo c26803Cjo = this.A06;
        C24750yX.A0G(c26803Cjo, 0);
        f0m.A01 = c26803Cjo;
        f0m.A02 = this.A07;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2120978034);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A08);
        C0DX.A08(105766155, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C18P.A11(view, AbstractC165627oS.A0o(this.A05));
        E9J e9j = this.A01;
        if (e9j == null) {
            str = "eventCreationContentCallback";
        } else {
            e9j.D5a(getString(2132024850));
            C34921ew c34921ew = this.A04;
            if (c34921ew == null) {
                str = "fragmentSurface";
            } else {
                this.A02 = (D9H) c34921ew.A00(82491);
                if (bundle != null) {
                    return;
                }
                this.A00 = new C41886Jr7(requireContext(), this);
                C6F3 c6f3 = new C6F3();
                c6f3.A00 = AbstractC165607oQ.A11();
                c6f3.A05 = true;
                RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
                M0l m0l = new M0l(this, 2);
                C41886Jr7 c41886Jr7 = this.A00;
                if (c41886Jr7 != null) {
                    c41886Jr7.A01(requestPermissionsConfig, m0l, "event_creation_location_fragment", MJh.A0L, A09);
                    return;
                }
                str = "locationSettingsOptInCore";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
