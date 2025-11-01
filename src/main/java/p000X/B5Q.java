package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5Q extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcEnhancedCreationReviewSettingsFragment";
    public C34820Gfu A00;
    public LithoView A01;
    public AbstractC27651CzM A02;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C0K4 A07 = C29682Dwb.A00(C0RG.A0C, this, 13);
    public final C0K4 A08 = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 14), C29682Dwb.A01(this, 15), C29692Dwl.A00(this, null, 10), AbstractC22355AkG.A10());
    public final C273418w A05 = AbstractC22354AkF.A0R();
    public final C45441zC A06 = new C45441zC(C18O.A0Z());
    public final C273418w A03 = AbstractC22354AkF.A0G();

    public static final void A01(B5Q b5q, String str, String str2) {
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        Context context = b5q.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
        c23061AwOA04.A0J(str2);
        c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27876DBq.A00, AbstractC22363AkO.A0k(c23061AwOA04, b5q, str));
        AbstractC22355AkG.A17(c23061AwOA04);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1864826065);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-759400523, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1366233665);
        this.A01 = null;
        AbstractC22356AkH.A1H(this);
        C27855DAk c27855DAk = C27855DAk.A01;
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        AbstractC26261CaW.A00(num, 400898017);
        c27855DAk.A04(num);
        super.onDestroyView();
        C0DX.A08(-2012058030, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(904068974);
        super.onStop();
        AbstractC22356AkH.A1H(this);
        C0DX.A08(1469083582, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A11(view2);
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A07;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C0K4 c0k42 = this.A08;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        this.A02 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145mA00, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "UgcEnhancedCreationReviewSettingsFragment.listener_key", __redex_internal_original_name);
        C23896BPy c23896BPy = AbstractC22353AkE.A0Z(c0k42).A07;
        if (c23896BPy != null) {
            C27855DAk c27855DAk = C27855DAk.A01;
            c0k4.getValue();
            c27855DAk.A05("Review", String.valueOf(AbstractC12100Xa.A0X(c23896BPy.A02)));
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        AbstractC42681u7.A02(null, null, new C29038Dm0(c03gA0x, this, null, 3), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C22672ApY(this, null, 47), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C29038Dm0(c03gA0x, this, null, 6), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C29038Dm0(c03gA0x, this, null, 8), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C22672ApY(this, null, 48), AbstractC22355AkG.A0E(this), 3);
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k42);
        C29037Dlz.A01(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 12);
        C0M4 c0m4 = this.A05.A00;
        DA3 da3 = (DA3) c0m4.get();
        c0k4.getValue();
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C62112rg c62112rgA02 = DA3.A02(da3);
        if (c62112rgA02.isSampled()) {
            AbstractC22361AkM.A16(c2onA01, c62112rgA02, "edit_ai_details_screen_shown", strA08);
            if (strA07 != null) {
                AbstractC22362AkN.A1I(c62112rgA02, strA07);
            }
            AbstractC22359AkK.A1G(c62112rgA02);
        }
        if (AbstractC22357AkI.A0P(this.A03).A1E(AbstractC165607oQ.A0C(c0k4))) {
            DA3 da32 = (DA3) c0m4.get();
            C2ON c2onA012 = AiBotCreationViewModel.A01(c0k42);
            String strA082 = AiBotCreationViewModel.A08(c0k42);
            String strA072 = AiBotCreationViewModel.A07(c0k42);
            C24750yX.A0G(strA072, 2);
            C62112rg c62112rgA022 = DA3.A02(da32);
            if (c62112rgA022.isSampled()) {
                AbstractC22363AkO.A17(c2onA012, c62112rgA022, strA072, "edit_ai_details_replace_image_shown", strA082);
            }
        }
    }
}
