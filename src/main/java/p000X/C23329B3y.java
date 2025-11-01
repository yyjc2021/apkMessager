package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B3y */
/* loaded from: classes6.dex */
public final class C23329B3y extends C62082rd {
    public static final String __redex_internal_original_name = "AudioMessageStatusBarFragment";
    public FbUserSession A00;
    public LithoView A01;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C273418w A03 = C273518x.A00(148438);
    public final Handler A02 = AbstractC22358AkJ.A0H();
    public final C122035or A05 = (C122035or) C272118f.A01(98402);
    public final InterfaceC78153k7 A06 = new C1071651o(C0RG.A00);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -94405011);
        C02M.A05("AudioMessageStatusBarFragment.onCreateView", -1791314866);
        try {
            super.onCreateView(layoutInflater, viewGroup, bundle);
            LithoView lithoViewA00 = LithoView.A00(requireContext(), null, null, this.A06);
            AbstractC22359AkK.A19(lithoViewA00);
            this.A01 = lithoViewA00;
            C02M.A00(1393089258);
            C0DX.A08(1578287465, iA05);
            return lithoViewA00;
        } catch (Throwable th) {
            C02M.A00(-260165114);
            C0DX.A08(-1188098869, iA05);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(18101691);
        super.onDestroyView();
        this.A06.Bki(C0RG.A0C);
        this.A01 = null;
        C0DX.A08(854809544, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LithoView lithoView;
        C24750yX.A0G(view, 0);
        C02M.A05("AudioMessageStatusBarFragment.onViewCreated", 1011408386);
        try {
            super.onViewCreated(view, bundle);
            C0M4 c0m4 = this.A03.A00;
            if (((C82503sC) c0m4.get()).A01() != null && (lithoView = this.A01) != null) {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A04);
                C82503sC c82503sC = (C82503sC) c0m4.get();
                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 74);
                C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(this, 75);
                C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(this, 76);
                Handler handler = this.A02;
                C24750yX.A0J(migColorSchemeA0o, c82503sC);
                C24750yX.A0G(handler, 7);
                C25042BpX c25042BpX = new C25042BpX();
                c25042BpX.A01 = fbUserSession;
                c25042BpX.A03 = migColorSchemeA0o;
                c25042BpX.A02 = c82503sC;
                c25042BpX.A06 = c22615AoZA0w;
                c25042BpX.A05 = c22615AoZA0w2;
                c25042BpX.A04 = c22615AoZA0w3;
                c25042BpX.A00 = handler;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c25042BpX);
            }
            C02M.A00(-46601709);
        } catch (Throwable th) {
            C02M.A00(1416111670);
            throw th;
        }
    }
}
