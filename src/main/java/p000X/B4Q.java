package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4Q extends C62082rd {
    public static final int A07 = View.generateViewId();
    public static final String __redex_internal_original_name = "ChatHistoryDeletionNuxFragment";
    public long A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public LithoView A03;
    public final C273418w A05 = C18N.A0L();
    public final C273418w A04 = AbstractC93734aB.A0d();
    public final C273418w A06 = AbstractC22354AkF.A0B();

    public static final void A01(B4Q b4q) {
        InterfaceC875145m interfaceC875145m = b4q.A02;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = b4q.A02;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2049302639);
        Context contextRequireContext = requireContext();
        this.A03 = AbstractC22356AkH.A0N(contextRequireContext);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(contextRequireContext);
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            AbstractC22354AkF.A1L(new AnonymousClass209(c41681s6A0L), lithoView);
        }
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        frameLayoutA08.setId(A07);
        frameLayoutA08.setClickable(true);
        frameLayoutA08.addView(this.A03);
        C0DX.A08(1150180111, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1761708978);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(-282575841, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        C0M4 c0m4 = this.A06.A00;
        this.A00 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(586026148);
        C18O.A1I(AbstractC22355AkG.A0b(c0m4), "bulk_thread_deletion_nux", this.A00, false);
        AbstractC22355AkG.A0b(c0m4).flowMarkPoint(this.A00, "nux_thread_impression");
        super.onViewCreated(view, bundle);
        C271918d c271918dA0K = AbstractC22364AkP.A0K(this);
        C28261DSh c28261DShA00 = C28261DSh.A00(this, 156);
        DFH dfhA01 = DFH.A01(this, 25);
        DFH dfhA012 = DFH.A01(this, 26);
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorSchemeA0j = AbstractC22354AkF.A0j(c271918dA0K);
            C24750yX.A0G(migColorSchemeA0j, 2);
            C24502Bgp c24502Bgp = new C24502Bgp();
            c24502Bgp.A02 = fbUserSession;
            c24502Bgp.A03 = migColorSchemeA0j;
            c24502Bgp.A04 = c28261DShA00;
            c24502Bgp.A00 = dfhA01;
            c24502Bgp.A01 = dfhA012;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24502Bgp);
        }
        this.A02 = AbstractC44921yC.A00(view);
    }
}
