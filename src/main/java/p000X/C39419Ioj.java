package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.LithoView;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;

/* renamed from: X.Ioj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39419Ioj extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "FeedbackFragment";
    public InterfaceC44585Kz5 A00;

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        InterfaceC44585Kz5 interfaceC44585Kz5;
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        LifecycleOwner lifecycleOwner = this.mParentFragment;
        InterfaceC44585Kz5 interfaceC44585Kz52 = null;
        if (!(lifecycleOwner instanceof InterfaceC44585Kz5) || (interfaceC44585Kz5 = (InterfaceC44585Kz5) lifecycleOwner) == null) {
            LayoutInflater.Factory activity = getActivity();
            if (activity instanceof InterfaceC44585Kz5) {
                interfaceC44585Kz52 = (InterfaceC44585Kz5) activity;
            }
        } else {
            interfaceC44585Kz52 = interfaceC44585Kz5;
        }
        this.A00 = interfaceC44585Kz52;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        InterfaceC44164Ks8 kl5;
        int iA02 = C0DX.A02(-816192039);
        FeedbackFragmentArgs feedbackFragmentArgs = (FeedbackFragmentArgs) A07();
        KPS kpsA00 = AbstractC40516JHj.A00(requireContext());
        Context contextRequireContext = requireContext();
        EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
        Context contextRequireContext2 = requireContext();
        AnonymousClass473 anonymousClass473 = feedbackFragmentArgs.A00;
        if (A08() instanceof KL5) {
            kl5 = A08();
            C24750yX.A0K(kl5, "null cannot be cast to non-null type com.meta.metaai.shared.litho.ui.bottomsheet.MetaAiContainer");
        } else {
            InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
            if (interfaceC44164Ks8A08 == null) {
                throw AnonymousClass001.A0O();
            }
            kl5 = new KL5(interfaceC44164Ks8A08);
        }
        LithoView lithoViewA01 = AbstractC41938Js5.A01(contextRequireContext, this, AbstractC41938Js5.A03(contextRequireContext2, enumC39955Ixc, kl5, anonymousClass473, C43764Kkm.A00(kpsA00, feedbackFragmentArgs, this, 42)), enumC39955Ixc);
        C0DX.A08(-1055855213, iA02);
        return lithoViewA01;
    }
}
