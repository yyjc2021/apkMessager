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
public final class B5T extends C62082rd implements C0LR {
    public static final C26250CaL A06 = new C26250CaL();
    public static final String __redex_internal_original_name = "UgcConversationSelectionFragment";
    public C34820Gfu A00;
    public LithoView A01;
    public AbstractC27651CzM A02;
    public final C0K4 A04 = C22424AlO.A00(C0RG.A0C, this, 48);
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = AbstractC22352AkD.A0C(new C22424AlO(this, 49), C29693Dwm.A02(this, 0), new C22532AnB(37, null, this), AbstractC22355AkG.A10());

    private final void A01() {
        Bundle bundle = this.mArguments;
        String string = bundle != null ? bundle.getString("UgcConversationSelectionFragment.persona_id") : null;
        Bundle bundle2 = this.mArguments;
        String string2 = bundle2 != null ? bundle2.getString("UgcConversationSelectionFragment.fragment_type") : null;
        Bundle bundle3 = this.mArguments;
        AbstractC42681u7.A02(null, null, new C29027Dlp(this, string, string2, (InterfaceC09350Kg) null, 1, bundle3 != null ? bundle3.getBoolean("UgcConversationSelectionFragment.should_focus_cursor") : false), AbstractC22355AkG.A0E(this), 3);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A01();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1522954471);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(470454086, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(208238774);
        this.A01 = null;
        super.onDestroyView();
        C0DX.A08(-1744278330, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A04);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A05);
        EnumC25885CIf enumC25885CIf = EnumC25885CIf.A03;
        Bundle bundle2 = this.mArguments;
        this.A02 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcConversationSelectionFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, enumC25885CIf, aiBotCreationViewModelA0Z, "UgcConversationSelectionFragment.listener_key", __redex_internal_original_name);
        A01();
    }
}
