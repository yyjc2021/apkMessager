package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3h extends C62082rd {
    public static final String __redex_internal_original_name = "PublicTestDisclosureNuxFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, new C50888OgQ(this, 14));

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(91024214);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0685, false);
        C0DX.A08(-626920627, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoViewA0D = AbstractC22362AkN.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        ViewOnClickListenerC27913DEm viewOnClickListenerC27913DEm = new ViewOnClickListenerC27913DEm(this, 14);
        C28260DSg c28260DSgA00 = C28260DSg.A00(this, 72);
        C24750yX.A0G(migColorSchemeA0V, 2);
        C24443Bfs c24443Bfs = new C24443Bfs();
        c24443Bfs.A01 = fbUserSession;
        c24443Bfs.A02 = migColorSchemeA0V;
        c24443Bfs.A00 = viewOnClickListenerC27913DEm;
        c24443Bfs.A03 = c28260DSgA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0D.A10(c24443Bfs);
        AbstractC22354AkF.A17(this);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
