package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.B4o, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23343B4o extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "BroadcastFlowSeeMoreFragment";
    public LithoView A00;
    public MigColorScheme A01;
    public InterfaceC875145m A02;
    public final InterfaceC36401HRb A03 = C28260DSg.A00(this, 44);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC22361AkM.A0V(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        InterfaceC875145m interfaceC875145m = this.A02;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        interfaceC875145m.Coh(__redex_internal_original_name);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2142870120);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A00 = lithoViewA0G;
        C0DX.A08(-1774330479, iA02);
        return lithoViewA0G;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1652882014);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(678868910, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
        LithoView lithoView = this.A00;
        if (lithoView != null) {
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
            C26u c26uA01 = C26D.A01(c41681s6A0O, null, 0);
            MigColorScheme migColorScheme = this.A01;
            if (migColorScheme != null) {
                AbstractC22353AkE.A1G(c26uA01, migColorScheme);
                MigColorScheme migColorScheme2 = this.A01;
                if (migColorScheme2 != null) {
                    lithoView.A10(AbstractC165607oQ.A0X(c26uA01, new C25126Bqt(null, migColorScheme2, EnumC93924aW.A02, EnumC34121dP.A02, this.A03, null, c41681s6A0O.A0E.A0C(2132019941), null, 0, true, true, false, true)));
                    return;
                }
            }
            AbstractC22352AkD.A15();
            throw C0RU.createAndThrow();
        }
    }
}
