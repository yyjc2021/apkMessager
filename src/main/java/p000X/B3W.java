package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3W extends C62082rd {
    public static final String __redex_internal_original_name = "EmployeeDisclosureNuxFragment";
    public InterfaceC875145m A00;
    public final C0K4 A01 = AnonymousClass016.A00(C0RG.A0C, new C50888OgQ(this, 12));

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(513233144);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e01ca, false);
        C0DX.A08(1718427385, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoViewA0D = AbstractC22362AkN.A0D(this.A01);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        ViewOnClickListenerC27913DEm viewOnClickListenerC27913DEm = new ViewOnClickListenerC27913DEm(this, 10);
        C28260DSg c28260DSgA00 = C28260DSg.A00(this, 70);
        C24750yX.A0G(migColorSchemeA0V, 1);
        C24303Bdc c24303Bdc = new C24303Bdc();
        c24303Bdc.A01 = migColorSchemeA0V;
        c24303Bdc.A00 = viewOnClickListenerC27913DEm;
        c24303Bdc.A02 = c28260DSgA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0D.A10(c24303Bdc);
        AbstractC22354AkF.A17(this);
        this.A00 = AbstractC44921yC.A00(view);
    }
}
