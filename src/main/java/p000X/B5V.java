package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5V extends C62082rd implements C0LR {
    public static final C26260CaV A07 = new C26260CaV();
    public static final String __redex_internal_original_name = "UgcKnowledgeItemEditFlowFragment";
    public C34820Gfu A00;
    public LithoView A01;
    public AbstractC27651CzM A02;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = C29683Dwc.A00(C0RG.A0C, this, 16);
    public final C273418w A03 = AbstractC22354AkF.A0G();
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 17), C29683Dwc.A01(this, 18), C29676DwV.A00(this, null, 6), AbstractC22355AkG.A10());

    public static final void A01(B5V b5v, String str, String str2, boolean z) {
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        Context context = b5v.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
        c23061AwOA04.A0J(str2);
        c23061AwOA04.A0P(str);
        c23061AwOA04.A04();
        c23061AwOA04.A0F(new DBU(1, b5v, z), b5v.requireContext().getString(2132018346));
        AbstractC22355AkG.A17(c23061AwOA04);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        Bundle bundle = this.mArguments;
        C22550AnU.A0D(this, bundle != null ? bundle.getString("UgcKnowledgeItemEditFlowFragment.persona_id") : null, AbstractC22355AkG.A0E(this), 17);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1298943711);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(288611529, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1702372295);
        this.A01 = null;
        super.onDestroyView();
        C0DX.A08(1132681416, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A05);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A06);
        EnumC25885CIf enumC25885CIf = EnumC25885CIf.A03;
        Bundle bundle2 = this.mArguments;
        this.A02 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcKnowledgeItemEditFlowFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, enumC25885CIf, aiBotCreationViewModelA0Z, "UgcKnowledgeItemEditFlowFragment.listener_key", __redex_internal_original_name);
        Bundle bundle3 = this.mArguments;
        C22550AnU.A0D(this, bundle3 != null ? bundle3.getString("UgcKnowledgeItemEditFlowFragment.persona_id") : null, AbstractC22355AkG.A0E(this), 17);
    }
}
