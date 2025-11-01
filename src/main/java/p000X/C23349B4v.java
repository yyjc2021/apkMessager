package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4v, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23349B4v extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "MessengerPublicIdentityUsernamesUpsellNuxFragment";
    public int A00;
    public int A01;
    public LithoView A02;
    public FbUserSession A03;
    public C33151bO A04;
    public boolean A05;
    public final C273418w A06 = AbstractC22354AkF.A0C();
    public final C273418w A07 = C273518x.A00(65648);

    public static final void A01(C23349B4v c23349B4v) {
        User userAwz;
        LithoView lithoView;
        String str;
        if (c23349B4v.getContext() == null || !c23349B4v.isAdded() || (userAwz = ((C4BJ) C273418w.A0D(c23349B4v.A07)).Awz()) == null || (lithoView = c23349B4v.A02) == null) {
            return;
        }
        int i = C25108Bqb.A0A;
        FbUserSession fbUserSession = c23349B4v.A03;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c23349B4v);
            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c23349B4v, 100);
            C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(c23349B4v, 101);
            C22615AoZ c22615AoZA0w3 = AbstractC22352AkD.A0w(c23349B4v, 102);
            int i2 = c23349B4v.A01;
            int i3 = c23349B4v.A00;
            boolean z = c23349B4v.A05;
            C33151bO c33151bO = c23349B4v.A04;
            if (c33151bO != null) {
                boolean zA00 = c33151bO.A00();
                C24750yX.A0G(migColorSchemeA0V, 3);
                C25108Bqb c25108Bqb = new C25108Bqb();
                c25108Bqb.A02 = fbUserSession;
                c25108Bqb.A04 = userAwz;
                c25108Bqb.A03 = migColorSchemeA0V;
                c25108Bqb.A07 = c22615AoZA0w;
                c25108Bqb.A06 = c22615AoZA0w2;
                c25108Bqb.A05 = c22615AoZA0w3;
                c25108Bqb.A01 = i2;
                c25108Bqb.A00 = i3;
                c25108Bqb.A09 = z;
                c25108Bqb.A08 = zA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c25108Bqb);
                return;
            }
            str = "darkModeUtils";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23349B4v c23349B4v, boolean z) {
        Window window;
        Activity activityA1Q = c23349B4v.A1Q();
        if (activityA1Q == null || (window = activityA1Q.getWindow()) == null) {
            return;
        }
        c23349B4v.A05 = z;
        C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c23349B4v);
        if (z) {
            int iBHB = migColorSchemeA0V.BHB();
            AbstractC43371vR.A00(window, 9488);
            C43411vV.A02(window, 0);
            AbstractC43401vU.A03(window, iBHB);
        } else {
            c93774aF.A02(window, migColorSchemeA0V);
        }
        C33151bO c33151bO = c23349B4v.A04;
        if (c33151bO == null) {
            C24750yX.A0O("darkModeUtils");
            throw C0RU.createAndThrow();
        }
        C43411vV.A03(window, c33151bO.A00());
        C0Kh.A00(window, !z);
        A01(c23349B4v);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        A02(this, false);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            return true;
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(lithoView);
        if (!interfaceC875145mA00.Baj()) {
            return true;
        }
        interfaceC875145mA00.Coh(__redex_internal_original_name);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(340916987);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A06);
        this.A03 = fbUserSessionA0C;
        if (fbUserSessionA0C == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A04 = (C33151bO) C1C7.A05(fbUserSessionA0C, 68393);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(contextRequireContext);
        this.A02 = lithoViewA0N;
        C0B9.A00(lithoViewA0N, new DG1(this, 4));
        C0DX.A08(-1745102865, iA02);
        return lithoViewA0N;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1243074896);
        super.onDestroyView();
        A02(this, false);
        this.A02 = null;
        C0DX.A08(-2070358016, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1496685405);
        super.onResume();
        A02(this, true);
        A01(this);
        C0DX.A08(133192570, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A01(this);
        requireContext();
        FbUserSession fbUserSession = this.A03;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ((C26193CXv) C1C7.A05(fbUserSession, 81972)).A01();
    }
}
