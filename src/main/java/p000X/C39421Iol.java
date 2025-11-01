package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;

/* renamed from: X.Iol, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39421Iol extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "ArtifactFragment";

    public static final KL5 A01(C39421Iol c39421Iol) {
        if (c39421Iol.A08() instanceof KL5) {
            InterfaceC44164Ks8 interfaceC44164Ks8A08 = c39421Iol.A08();
            C24750yX.A0K(interfaceC44164Ks8A08, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.bottomsheet.MetaAiContainer");
            return (KL5) interfaceC44164Ks8A08;
        }
        InterfaceC44164Ks8 interfaceC44164Ks8A082 = c39421Iol.A08();
        if (interfaceC44164Ks8A082 != null) {
            return new KL5(interfaceC44164Ks8A082);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1701893726);
        Context contextRequireContext = requireContext();
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(requireContext(), enumC39955Ixc, A01(this), ((C42769KKq) A07()).A00.A00, C43757Kkf.A01(this, 46)), enumC39955Ixc);
        C0DX.A08(2039359475, iA02);
        return lithoViewA01;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(723616659);
        InterfaceC44496Kxd interfaceC44496Kxd = ((C42769KKq) A07()).A00.A02;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.C07("ArtifactLauncher");
        }
        super.onDestroy();
        C0DX.A08(1256617987, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        InterfaceC44496Kxd interfaceC44496Kxd = ((C42769KKq) A07()).A00.A02;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.CeE("ArtifactLauncher");
        }
    }
}
