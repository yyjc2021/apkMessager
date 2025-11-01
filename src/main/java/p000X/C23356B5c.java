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
import java.io.Serializable;

/* renamed from: X.B5c, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23356B5c extends C62082rd implements C0LR, C4AH {
    public static final String __redex_internal_original_name = "UgcProfileCreationFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;

    public C23356B5c() {
        Integer num = C0RG.A0C;
        this.A05 = C29683Dwc.A00(num, this, 23);
        this.A03 = AbstractC22354AkF.A0R();
        this.A04 = C29683Dwc.A00(num, this, 22);
        this.A06 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 24), C29683Dwc.A01(this, 26), C29676DwV.A00(this, null, 8), AbstractC22355AkG.A10());
        this.A02 = AbstractC22354AkF.A0V(this);
    }

    public static final C2ON A01(C23356B5c c23356B5c) {
        Bundle bundle = c23356B5c.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("UgcProfileCreationFragment.entry_point") : null;
        if (serializable instanceof C2ON) {
            return (C2ON) serializable;
        }
        return null;
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A03);
        String string = requireArguments().getString("UgcProfileCreationFragment.persona_id");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        C2ON c2onA01 = A01(this);
        C56332fO c56332fOA01 = DA3.A01(da3A0X);
        if (!C0JZ.A00(c56332fOA01)) {
            return false;
        }
        AbstractC22359AkK.A1E(c2onA01, c56332fOA01, "profile_upgrade_nux_cancel_button_clicked");
        AbstractC22356AkH.A18(c56332fOA01, AbstractC18180ln.A0g(string));
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 43);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1579678761);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-346001653, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(899004984);
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(529257717, iA02);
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
        this.A01 = new C0C(contextRequireContext, c0x0A09, A01(this), fbUserSessionA0C, interfaceC875145mA00, EnumC25885CIf.A03, aiBotCreationViewModelA0Z, "UgcProfileCreationFragment.listener_key", __redex_internal_original_name);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 43);
    }
}
