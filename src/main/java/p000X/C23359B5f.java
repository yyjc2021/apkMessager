package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5f, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23359B5f extends C62082rd implements E7Q, E7S {
    public static final String __redex_internal_original_name = "ExternalLinkLocationFragment";
    public FbUserSession A00;
    public D9H A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public C34921ew A05;
    public LithoView A06;
    public E9J A07;
    public final C273418w A08 = AbstractC22354AkF.A0V(this);
    public final C26804Cjp A09 = new C26804Cjp(this);

    public static final void A01(C23359B5f c23359B5f) {
        String str;
        LithoView lithoView = c23359B5f.A06;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            FbUserSession fbUserSession = c23359B5f.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23359B5f.A08);
                boolean z = c23359B5f.A04;
                C26804Cjp c26804Cjp = c23359B5f.A09;
                boolean z2 = c23359B5f.A03;
                String str2 = c23359B5f.A02;
                if (str2 != null) {
                    C18O.A1M(migColorSchemeA0o, 2, c26804Cjp);
                    C24589BiE c24589BiE = new C24589BiE();
                    c24589BiE.A00 = fbUserSession;
                    c24589BiE.A02 = migColorSchemeA0o;
                    c24589BiE.A05 = z;
                    c24589BiE.A01 = c26804Cjp;
                    c24589BiE.A04 = z2;
                    c24589BiE.A03 = str2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24589BiE);
                    return;
                }
                str = "inputUrl";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = requireArguments().getBoolean("arg_use_elevation_background_color", false);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.E7Q
    public void Cwq(E9J e9j) {
        C24750yX.A0G(e9j, 0);
        this.A07 = e9j;
    }

    @Override // p000X.E7S
    public void CzL(C34921ew c34921ew) {
        C24750yX.A0G(c34921ew, 0);
        this.A05 = c34921ew;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(811789864);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A06 = lithoViewA0Q;
        C0DX.A08(-409984355, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A02;
        if (str == null) {
            C24750yX.A0O("inputUrl");
            throw C0RU.createAndThrow();
        }
        bundle.putString("arg_input_url", str);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        String string;
        C34921ew c34921ew = this.A05;
        if (c34921ew == null) {
            str = "fragmentSurface";
        } else {
            D9H d9h = (D9H) c34921ew.A00(82491);
            this.A01 = d9h;
            if (d9h == null) {
                str = "eventsCreationLocationViewData";
            } else {
                String str2 = d9h.A02().A04;
                if (str2 == null) {
                    str2 = "";
                }
                if (bundle != null && (string = bundle.getString("arg_input_url")) != null) {
                    str2 = string;
                }
                this.A02 = str2;
                E9J e9j = this.A07;
                if (e9j != null) {
                    e9j.D5a(getString(2132022448));
                    A01(this);
                    return;
                }
                str = "eventCreationContentCallback";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
