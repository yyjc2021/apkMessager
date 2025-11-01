package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;

/* renamed from: X.Iom, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39422Iom extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "TaskLongPressFragment";
    public final C0K4 A00;

    public C39422Iom() {
        C43745KkT c43745KkTA00 = C43745KkT.A00(this, 12);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C43745KkT.A00(C43745KkT.A00(this, 6), 7));
        this.A00 = AbstractC22352AkD.A0C(C43745KkT.A00(c0k4A00, 8), c43745KkTA00, C43763Kkl.A00(null, c0k4A00, 20), AbstractC93734aB.A1G(TaskViewModel.class));
    }

    public static final KL5 A01(C39422Iom c39422Iom) {
        if (c39422Iom.A08() instanceof KL5) {
            InterfaceC44164Ks8 interfaceC44164Ks8A08 = c39422Iom.A08();
            C24750yX.A0K(interfaceC44164Ks8A08, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.bottomsheet.MetaAiContainer");
            return (KL5) interfaceC44164Ks8A08;
        }
        InterfaceC44164Ks8 interfaceC44164Ks8A082 = c39422Iom.A08();
        if (interfaceC44164Ks8A082 != null) {
            return new KL5(interfaceC44164Ks8A082);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1016832318);
        Context contextRequireContext = requireContext();
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(requireContext(), enumC39955Ixc, A01(this), KL3.A00(this).A00, C43745KkT.A00(this, 5)), enumC39955Ixc);
        C0DX.A08(-2142387709, iA02);
        return lithoViewA01;
    }

    @Override // p000X.AbstractC37438Hqe, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1321616619);
        InterfaceC44496Kxd interfaceC44496Kxd = KL3.A00(this).A01;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.C07("TaskLongPressLauncher");
        }
        super.onDestroy();
        C0DX.A08(416478222, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        InterfaceC44496Kxd interfaceC44496Kxd = KL3.A00(this).A01;
        if (interfaceC44496Kxd != null) {
            interfaceC44496Kxd.CeE("TaskLongPressLauncher");
        }
    }
}
