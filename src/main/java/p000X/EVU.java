package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public abstract class EVU extends C62082rd {
    public static final String __redex_internal_original_name = "LocationPickerFragment";
    public View A00;
    public FbUserSession A01;
    public AbstractC51642Owp A02;
    public final C0M4 A03 = ECF.A0V(this, 66203);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof AbstractC51642Owp) {
            AbstractC51642Owp abstractC51642Owp = (AbstractC51642Owp) fragment;
            this.A02 = abstractC51642Owp;
            abstractC51642Owp.A04 = this instanceof F0l ? ((F0l) this).A00 : ((F0m) this).A02;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(899072685);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0413);
        C0DX.A08(-2000459271, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AbstractC51642Owp f0i;
        int iA02 = C0DX.A02(785176477);
        ReqContext reqContextA04 = C03H.A04(__redex_internal_original_name, ReqContextTypeResolver.resolveName("ui_components"));
        try {
            super.onResume();
            if (getChildFragmentManager().A0a("search_results_fragment_tag") == null) {
                if (this.A02 == null) {
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
                    if (!(this instanceof F0l)) {
                        boolean z = ((F0m) this).A03;
                        f0i = new F0i();
                        AbstractC22362AkN.A19(f0i, AbstractC22351AkC.A00(10), Boolean.valueOf(z));
                    } else if (((F0l) this).A01) {
                        f0i = new F0n();
                    } else {
                        f0i = new F0o();
                        f0i.A00 = 10;
                        f0i.A09 = true;
                    }
                    c0a7A0L.A0S(f0i, "search_results_fragment_tag", R.id._name_removed__res_0x7f0b0d2b);
                    c0a7A0L.A06();
                    getChildFragmentManager().A0s();
                }
                if (this.A02 != null) {
                    C0A7 c0a7A0L2 = AbstractC22358AkJ.A0L(this);
                    c0a7A0L2.A0N(this.A02);
                    c0a7A0L2.A06();
                }
            }
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
            C0DX.A08(-2066047867, iA02);
        } catch (Throwable th) {
            if (reqContextA04 != null) {
                try {
                    reqContextA04.close();
                } catch (Throwable th2) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                }
            }
            C0DX.A08(1517973365, iA02);
            throw th;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d11);
        this.A00 = viewA07;
        LithoView lithoView = (LithoView) viewA07;
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        C35287GpU c35287GpU = new C35287GpU(this, 3);
        C35292GpZ c35292GpZ = new C35292GpZ(this, 3);
        C480129k c480129kA05 = C29h.A05(c41681s6A0I);
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        c480129kA05.A2P(fbUserSession);
        C0M4 c0m4 = this.A03;
        MigColorScheme migColorSchemeA0v = ECF.A0v(c0m4);
        C24750yX.A0G(migColorSchemeA0v, 0);
        AbstractC22356AkH.A1I(c480129kA05, migColorSchemeA0v);
        c480129kA05.A2Q(c35287GpU);
        c480129kA05.A01.A05 = c35292GpZ;
        lithoView.A10(c480129kA05.A2N());
        this.A00 = lithoView;
        AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b13c7).setVisibility(8);
        AbstractC165617oR.A11(view, ECF.A0v(c0m4).AlR());
    }
}
