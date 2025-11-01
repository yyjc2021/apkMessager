package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* renamed from: X.B3x, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23328B3x extends C62082rd {
    public static final String __redex_internal_original_name = "TimelineViewFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C27001CnD A02;
    public BQU A03;
    public InterfaceC875145m A04;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-240611111);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07b2, viewGroup, false);
        this.A01 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b1701);
        C0DX.A08(909977365, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1627538243);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(-1118708185, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        this.A04 = interfaceC875145mA00;
        if (interfaceC875145mA00 == null) {
            str = "contentViewManager";
        } else {
            C27001CnD c27001CnD = new C27001CnD();
            c27001CnD.A00 = interfaceC875145mA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c27001CnD;
            LithoView lithoView = this.A01;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A05);
                C27001CnD c27001CnD2 = this.A02;
                if (c27001CnD2 == null) {
                    str = "viewListener";
                } else {
                    BQU bqu = this.A03;
                    if (bqu != null) {
                        C24750yX.A0G(migColorSchemeA0o, 2);
                        C24425Bfa c24425Bfa = new C24425Bfa();
                        c24425Bfa.A00 = fbUserSession;
                        c24425Bfa.A03 = migColorSchemeA0o;
                        c24425Bfa.A01 = c27001CnD2;
                        c24425Bfa.A02 = bqu;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24425Bfa);
                        return;
                    }
                    str = "viewState";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
