package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B5X extends C62082rd implements C0LR {
    public static final Cu0 A0A = new Cu0();
    public static final String __redex_internal_original_name = "AiBotProfileEditableDetailsFragment";
    public C34820Gfu A00;
    public LithoView A01;
    public AbstractC27651CzM A02;
    public boolean A03;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C0K4 A08 = C29693Dwm.A01(C0RG.A0C, this, 6);
    public final C0K4 A09 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 7), C29693Dwm.A02(this, 8), new C22532AnB(41, null, this), AbstractC22355AkG.A10());
    public final C273418w A06 = AbstractC22354AkF.A0R();
    public final C45441zC A07 = new C45441zC(C18O.A0Z());
    public final C273418w A04 = AbstractC22354AkF.A0G();

    public static final EnumC25885CIf A01(B5X b5x) {
        Bundle bundle = b5x.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("AiBotProfileEditableDetailsFragment.creation_mode") : null;
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.aibot.botpicker.ugcbot.creation.uistate.AiEditorCreationMode");
        return (EnumC25885CIf) serializable;
    }

    public static final void A02(B5X b5x, String str, String str2) {
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        Context context = b5x.getContext();
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
        c23061AwOA04.A0J(str2);
        c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27871DBl.A00, AbstractC22363AkO.A0k(c23061AwOA04, b5x, str));
        AbstractC22355AkG.A17(c23061AwOA04);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Activity activity;
        Window window;
        int iA02 = C0DX.A02(1104228901);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        this.A01 = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        Context context = getContext();
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
            C271918d c271918dA00 = C271918d.A00(49152);
            C272118f.A01(68296);
            AbstractC22364AkP.A0i(context, window, c271918dA00, migColorSchemeA0Y, this.A08);
        }
        frameLayoutA08.addView(this.A01);
        C0DX.A08(1265707122, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(142010277);
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A09);
        C26186CWx c26186CWx = aiBotCreationViewModelA0Z.A08;
        C118805ie c118805ie = c26186CWx.A01.A00;
        if (c118805ie != null) {
            c118805ie.A00();
        }
        AbstractC22352AkD.A1W(c26186CWx.A03, null, new C23936BRn(null, null, null, null, null, null, C17700kr.A00, false));
        C0WC c0wc = aiBotCreationViewModelA0Z.A0G;
        C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C22454Alu c22454Alu = new C22454Alu((String) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
        C194979Hm c194979Hm = new C194979Hm(null, 3, 1, false, false);
        BSa bSa = new BSa(null, null, null, null, null, null, null, null, null, false);
        C22456Alw c22456Alw = new C22456Alw();
        c22456Alw.A0A = null;
        c22456Alw.A0G = null;
        c22456Alw.A0H = null;
        c22456Alw.A0E = null;
        c22456Alw.A0B = null;
        c22456Alw.A06 = null;
        c22456Alw.A05 = null;
        c22456Alw.A0F = null;
        c22456Alw.A0J = null;
        c22456Alw.A03 = c22381Akh;
        c22456Alw.A04 = c22454Alu;
        c22456Alw.A09 = null;
        c22456Alw.A08 = null;
        c22456Alw.A00 = c194979Hm;
        C22456Alw.A08(c22456Alw, bSa);
        c22456Alw.A02 = null;
        c22456Alw.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22352AkD.A1W(c0wc, null, c22456Alw);
        this.A01 = null;
        C34820Gfu c34820Gfu = this.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        super.onDestroyView();
        C0DX.A08(604089517, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(681077853);
        super.onStop();
        C34820Gfu c34820Gfu = this.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        C0DX.A08(1099215581, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object value;
        C22456Alw c22456Alw;
        Object value2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A11(view2);
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A08;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C0K4 c0k42 = this.A09;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        EnumC25885CIf enumC25885CIfA01 = A01(this);
        Bundle bundle2 = this.mArguments;
        this.A02 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("AiBotProfileEditableDetailsFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, enumC25885CIfA01, aiBotCreationViewModelA0Z, "AiBotProfileEditableDetailsFragment.listener_key", __redex_internal_original_name);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        AbstractC42681u7.A02(null, null, new C22390Akq(c03gA0x, this, null, 34), AbstractC22355AkG.A0E(this), 3);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 22);
        AbstractC42681u7.A02(null, null, new C22390Akq(c03gA0x, this, null, 37), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C22390Akq(c03gA0x, this, null, 39), AbstractC22355AkG.A0E(this), 3);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 24);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 25);
        Bundle bundle3 = this.mArguments;
        Serializable serializable = bundle3 != null ? bundle3.getSerializable("AiBotProfileEditableDetailsFragment.description") : null;
        C24750yX.A0K(serializable, "null cannot be cast to non-null type kotlin.String");
        String str = (String) serializable;
        Bundle bundle4 = this.mArguments;
        Serializable serializable2 = bundle4 != null ? bundle4.getSerializable("AiBotProfileEditableDetailsFragment.persona_id") : null;
        C24750yX.A0K(serializable2, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) serializable2;
        Bundle bundle5 = this.mArguments;
        this.A03 = bundle5 != null ? bundle5.getBoolean("AiBotProfileEditableDetailsFragment.open_profile_image_editor", false) : false;
        boolean zA0Q = AbstractC18130li.A0Q(str2);
        AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) c0k42.getValue();
        if (zA0Q) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            C24750yX.A0G(str, 1);
            C0WC c0wc = aiBotCreationViewModel.A0G;
            do {
                value = c0wc.getValue();
                c22456Alw = (C22456Alw) value;
            } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -32769, 1, true, false, false, false, false, false, false) : null));
            AbstractC42681u7.A02(null, null, C29053DmF.A01(aiBotCreationViewModel, viewLifecycleOwner, str, null, 6), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
            c0k4.getValue();
            C27855DAk.A00(400888008);
            AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k42);
            C0WC c0wc2 = aiBotCreationViewModelA0Z2.A0N;
            do {
                value2 = c0wc2.getValue();
            } while (!BSa.A00((BSa) value2, value2, c0wc2));
            C29037Dlz.A01(aiBotCreationViewModelA0Z2, ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z2), 11);
        } else {
            getViewLifecycleOwner();
            aiBotCreationViewModel.A0O(str2);
        }
        int iOrdinal = A01(this).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            DA3 da3A0X = AbstractC22358AkJ.A0X(this.A06);
            c0k4.getValue();
            String strA06 = AiBotCreationViewModel.A06(c0k42);
            C56332fO c56332fOA01 = DA3.A01(da3A0X);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_shown", strA06));
                return;
            }
            return;
        }
        DA3 da3A0X2 = AbstractC22358AkJ.A0X(this.A06);
        c0k4.getValue();
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        Bundle bundle6 = this.mArguments;
        C2ON c2onA0H = AbstractC22356AkH.A0H(bundle6 != null ? bundle6.getSerializable("AiBotProfileEditableDetailsFragment.entry_point") : null);
        C62112rg c62112rgA02 = DA3.A02(da3A0X2);
        if (c62112rgA02.isSampled()) {
            AbstractC22361AkM.A16(c2onA0H, c62112rgA02, "edit_ai_details_screen_shown", strA08);
            AbstractC22359AkK.A1G(c62112rgA02);
        }
    }
}
