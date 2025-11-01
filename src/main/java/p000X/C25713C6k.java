package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.C6k, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25713C6k extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MemoriesAppSettingsFragment";
    public Context A00;
    public FbUserSession A01;
    public LithoView A02;
    public UBW A03;
    public UBW A04;
    public C6FA A05;
    public final C273418w A06 = C273318u.A00(82365);
    public final C273418w A07 = C273318u.A00(101363);
    public final C273418w A08 = AbstractC165607oQ.A0K();
    public final UBW A09 = DRS.A00(this, 115);

    public static final void A01(C25713C6k c25713C6k, boolean z) {
        C27407CuU c27407CuU = (C27407CuU) C273418w.A0D(c25713C6k.A07);
        FbUserSession fbUserSession = c25713C6k.A01;
        if (fbUserSession != null) {
            c27407CuU.A00(fbUserSession, z);
            C27141CpX c27141CpX = (C27141CpX) C273418w.A0D(c25713C6k.A06);
            if (c25713C6k.A01 != null) {
                C18N.A1I(C273418w.A0A(c27141CpX.A01), C1DM.A3G, z);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A01 = C18P.A0L(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-295179235);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        this.A02 = lithoViewA0Q;
        C0DX.A08(1118873242, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(244412636);
        super.onDestroyView();
        this.A02 = null;
        C6FA c6fa = this.A05;
        if (c6fa != null) {
            c6fa.DGk();
        }
        this.A05 = null;
        C0DX.A08(382051339, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(654282162);
        super.onPause();
        C0DX.A08(1048496920, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        int iA02 = C0DX.A02(217550647);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            AbstractC43401vU.A03(window, A1a().BHB());
            C43411vV.A03(window, A1a() instanceof DarkColorScheme);
            C43411vV.A02(window, A1a().BHB());
        }
        C0DX.A08(646116314, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = view.getContext();
        this.A04 = DRS.A00(this, 116);
        this.A03 = DRS.A00(this, 117);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        new C113215Ss((C4GJ) C1C7.A05(fbUserSession, 16585)).A00().addResultCallback(C273418w.A0E(this.A08), new C22388Ako((Function1) C29965E3g.A00(this, 0), 84));
        A1d();
    }
}
