package p000X;

import android.view.View;
import com.facebook.orca.R;
import com.facebook.widget.OverlayLayout;
import com.google.common.base.Preconditions;

/* renamed from: X.6cQ */
/* loaded from: classes4.dex */
public final class C137526cQ {
    public final /* synthetic */ C136646ar A00;

    public C137526cQ(C136646ar c136646ar) {
        this.A00 = c136646ar;
    }

    public C137916d8 A00() {
        C136646ar c136646ar = this.A00;
        C137916d8 c137916d8 = c136646ar.A0H;
        if (c137916d8 != null) {
            return c137916d8;
        }
        if (c136646ar.A0U == null) {
            View viewRequireView = c136646ar.mView;
            if (viewRequireView == null) {
                viewRequireView = c136646ar.requireView();
            }
            View rootView = viewRequireView.getRootView();
            if (rootView != null) {
                c136646ar.A0U = (OverlayLayout) rootView.findViewById(R.id._name_removed__res_0x7f0b020c);
            }
        }
        if (c136646ar.A0U == null) {
            return null;
        }
        C137906d6 c137906d6 = (C137906d6) c136646ar.A0z.get();
        OverlayLayout overlayLayout = c136646ar.A0U;
        EBB ebb = c136646ar.A1a;
        AbstractC90674Kz abstractC90674Kz = c136646ar.A0y;
        C0X0 childFragmentManager = c136646ar.mHost != null ? c136646ar.mChildFragmentManager : c136646ar.getChildFragmentManager();
        InterfaceC161457h9 interfaceC161457h9 = c136646ar.A1Z;
        C24750yX.A0G(overlayLayout, 0);
        C24750yX.A0G(ebb, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        C24750yX.A0G(childFragmentManager, 3);
        C24750yX.A0G(interfaceC161457h9, 4);
        c137906d6.A00.A00.get();
        c136646ar.A0H = new C137916d8(childFragmentManager, abstractC90674Kz, interfaceC161457h9, ebb, overlayLayout);
        if ("montageComposer".equals(c136646ar.A0U.getTag())) {
            c136646ar.A0H.A0H = true;
        }
        C137916d8 c137916d82 = c136646ar.A0H;
        c137916d82.A03 = new C137936dA(c136646ar);
        return c137916d82;
    }

    public void A01() {
        C136646ar c136646ar = this.A00;
        C152497Bi c152497Bi = (C152497Bi) c136646ar.A13.get();
        C180208df c180208df = c136646ar.A0I;
        c152497Bi.A00(c180208df != null ? c180208df.A01 : null, C0RG.A00);
        if (c136646ar.A0G != null) {
            C0M4 c0m4 = c136646ar.A04;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            c0m4.get();
            int i = c136646ar.getContext().getResources().getConfiguration().orientation;
            C180208df c180208df2 = c136646ar.A0I;
            C95N.A01(C72M.A07, c180208df2 != null ? c180208df2.A01 : null, i, 2);
            c136646ar.A0A.A06();
            c136646ar.A0G.CB7();
        }
    }
}
