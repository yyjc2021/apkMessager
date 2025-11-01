package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B40 extends C62082rd {
    public static final String __redex_internal_original_name = "ThreadNotificationSoundFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public C40311pR A03;
    public final InterfaceC36401HRb A04 = C28260DSg.A00(this, 11);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        ThreadKey threadKey = (ThreadKey) AbstractC22359AkK.A0B(this);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        this.A03 = ((C61612qq) AbstractC272018e.A05(16934)).A02(getContext(), fbUserSessionA0L, threadKey);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(949750391);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(getContext());
        this.A02 = lithoViewA0N;
        C0DX.A08(1627468418, iA02);
        return lithoViewA0N;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1097053090);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(447407921, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        FbUserSession fbUserSession;
        int iA02 = C0DX.A02(1600898542);
        super.onStart();
        if (this.A02 != null && (fbUserSession = this.A00) != null) {
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
            LithoView lithoView = this.A02;
            C41681s6 c41681s6 = lithoView != null ? lithoView.A0A : null;
            C40311pR c40311pR = this.A03;
            ImmutableList immutableListA0y = AbstractC93734aB.A0y(c40311pR != null ? c40311pR.A0q() : null);
            LithoView lithoView2 = this.A02;
            if (lithoView2 != null) {
                InterfaceC36401HRb interfaceC36401HRb = this.A04;
                AbstractC22360AkL.A1O(interfaceC36401HRb, migColorSchemeA0V);
                C24393Bf4 c24393Bf4 = new C24393Bf4();
                c24393Bf4.A00 = fbUserSession;
                c24393Bf4.A03 = immutableListA0y;
                c24393Bf4.A02 = interfaceC36401HRb;
                c24393Bf4.A01 = migColorSchemeA0V;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22354AkF.A1L(ComponentTree.A01(c24393Bf4, c41681s6), lithoView2);
            }
        }
        C0DX.A08(141027089, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
