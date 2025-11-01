package p000X;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.customization.repository.MetaAiCustomizationRepository;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwc */
/* loaded from: classes6.dex */
public final class C29683Dwc extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1513$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29683Dwc(Object obj, int i) {
        super(0);
        this.f1513$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C29683Dwc(obj, i));
    }

    public static C29683Dwc A01(Object obj, int i) {
        return new C29683Dwc(obj, i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Resources.NotFoundException {
        Application applicationA0C;
        Application applicationA0C2;
        C0K4 c0k4;
        Application applicationA0C3;
        FbUserSession fbUserSessionA2g;
        Application applicationA0C4;
        C19p c19pA0L;
        Fragment fragment;
        Function0 function0;
        String str;
        BSa bSa;
        String str2;
        switch (this.f1513$t) {
            case 1:
                AbstractC272018e.A05(82643);
                C75 c75 = (C75) this.A00;
                FragmentActivity activity = c75.getActivity();
                if (activity == null || (applicationA0C = activity.getApplication()) == null) {
                    applicationA0C = AbstractC22360AkL.A0C();
                }
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c75.A07);
                C18P.A1I(applicationA0C, fbUserSessionA0C);
                C23157Ay9 c23157Ay9 = new C23157Ay9(applicationA0C);
                c23157Ay9.A00 = applicationA0C;
                c23157Ay9.A01 = fbUserSessionA0C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23157Ay9;
            case 2:
                AbstractC272018e.A05(82469);
                C75 c752 = (C75) this.A00;
                FragmentActivity activity2 = c752.getActivity();
                if (activity2 == null || (applicationA0C2 = activity2.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = c752.A07;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case 3:
            case 5:
            case 9:
            case 17:
            case 20:
            case 24:
            case 28:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            default:
                return AbstractC22359AkK.A0G(this.A00);
            case 4:
            case 6:
            case 10:
                AbstractC272018e.A05(82643);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                FragmentActivity activity3 = baseMigBottomSheetDialogFragment.getActivity();
                if (activity3 == null || (applicationA0C3 = activity3.getApplication()) == null) {
                    applicationA0C3 = AbstractC22360AkL.A0C();
                }
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                FbUserSession fbUserSession = baseMigBottomSheetDialogFragment.fbUserSession;
                C18P.A1I(applicationA0C3, fbUserSession);
                C23157Ay9 c23157Ay92 = new C23157Ay9(applicationA0C3);
                c23157Ay92.A00 = applicationA0C3;
                c23157Ay92.A01 = fbUserSession;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23157Ay92;
            case 7:
                function0 = ((C25233Bsk) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 8:
                function0 = ((C25233Bsk) this.A00).A0B;
                function0.invoke();
                return C0Es.A00;
            case 11:
                return ((ComponentActivity) this.A00).getViewModelStore();
            case 12:
                AbstractC272018e.A05(82469);
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                applicationA0C2 = fbFragmentActivity.getApplication();
                if (applicationA0C2 == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                fbUserSessionA2g = fbFragmentActivity.A2g();
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case 13:
                return ((C24779BlI) this.A00).A06.first;
            case 14:
                return ((C24779BlI) this.A00).A06.second;
            case 15:
                return ((C24802Blf) this.A00).A06;
            case 16:
            case 19:
            case 23:
            case 27:
            case 30:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c19pA0L = AbstractC165627oS.A0L();
                fragment = (Fragment) this.A00;
                return c19pA0L.A05(fragment);
            case 18:
                AbstractC272018e.A05(82469);
                B5V b5v = (B5V) this.A00;
                FragmentActivity activity4 = b5v.getActivity();
                if (activity4 == null || (applicationA0C2 = activity4.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5v.A05;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case 21:
                AbstractC272018e.A05(82469);
                B5D b5d = (B5D) this.A00;
                FragmentActivity activity5 = b5d.getActivity();
                if (activity5 == null || (applicationA0C2 = activity5.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5d.A03;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case 22:
                return AbstractC165617oR.A0l((Fragment) this.A00, 82658);
            case 25:
                C23356B5c c23356B5c = (C23356B5c) this.A00;
                AbstractC27651CzM abstractC27651CzM = c23356B5c.A01;
                if (abstractC27651CzM == null) {
                    throw AnonymousClass001.A0O();
                }
                String string = c23356B5c.requireArguments().getString("UgcProfileCreationFragment.persona_id");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                C2ON c2onA01 = C23356B5c.A01(c23356B5c);
                C0C c0c = (C0C) abstractC27651CzM;
                String str3 = ((FbUserSessionImpl) c0c.A03).A01;
                C62112rg c62112rgA02 = DA3.A02(AbstractC22358AkJ.A0X(c0c.A06));
                if (c62112rgA02.isSampled()) {
                    Map mapA0x = C18O.A0x("acting_account_id", str3);
                    AbstractC22356AkH.A17(c2onA01, c62112rgA02, "event", "profile_upgrade_nux_create_profile_button_clicked");
                    AbstractC22352AkD.A1E(c62112rgA02, mapA0x);
                    AbstractC22352AkD.A1C(c62112rgA02, AbstractC18180ln.A0g(string));
                    AbstractC22359AkK.A1G(c62112rgA02);
                }
                if (c0c.A0B != null) {
                    InterfaceC875145m interfaceC875145m = c0c.A04;
                    C24750yX.A0G(interfaceC875145m, 0);
                    B5G b5g = new B5G();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("UgcProfileCreationLoadingFragment.persona_id", string);
                    bundleA0G.putSerializable("UgcProfileCreationLoadingFragment.entry_point", c2onA01);
                    b5g.setArguments(bundleA0G);
                    AbstractC22352AkD.A18(b5g, interfaceC875145m, B5G.__redex_internal_original_name);
                }
                AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                if (aiBotCreationViewModel != null) {
                    C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel);
                    if (c22456AlwA03 == null || (str = c22456AlwA03.A0G) == null) {
                        C0WC c0wc = aiBotCreationViewModel.A0R;
                        BUq bUq = new BUq();
                        bUq.A00 = "Missing required ID to create FB AI profile";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC22352AkD.A1W(c0wc, null, bUq);
                        AiBotCreationViewModel.A0D(aiBotCreationViewModel);
                    } else {
                        if (AiBotCreationViewModel.A03(aiBotCreationViewModel) == null || !(!C24750yX.areEqual(r0.A0B, r0.A0E))) {
                            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29026Dlo(c2onA01, aiBotCreationViewModel, str, null, 2), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 2);
                        }
                    }
                }
                return C0Es.A00;
            case 26:
                AbstractC272018e.A05(82469);
                C23356B5c c23356B5c2 = (C23356B5c) this.A00;
                FragmentActivity activity6 = c23356B5c2.getActivity();
                if (activity6 == null || (applicationA0C2 = activity6.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = c23356B5c2.A05;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case 29:
                AbstractC272018e.A05(82469);
                B5G b5g2 = (B5G) this.A00;
                FragmentActivity activity7 = b5g2.getActivity();
                if (activity7 == null || (applicationA0C2 = activity7.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5g2.A05;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case 32:
                B5U b5u = (B5U) this.A00;
                AbstractC27651CzM abstractC27651CzM2 = b5u.A02;
                if (abstractC27651CzM2 == null) {
                    throw AnonymousClass001.A0O();
                }
                String string2 = b5u.requireArguments().getString("UgcVisualStyleSelectionFragment.persona_id");
                if (string2 == null) {
                    throw AnonymousClass001.A0O();
                }
                Bundle bundle = b5u.mArguments;
                if (bundle != null) {
                    bundle.getSerializable("UgcVisualStyleSelectionFragment.entry_point");
                }
                C0C c0c2 = (C0C) abstractC27651CzM2;
                String strA0i = C18P.A0i();
                C62112rg c62112rgA022 = DA3.A02(AbstractC22358AkJ.A0X(c0c2.A06));
                if (c62112rgA022.isSampled()) {
                    AbstractC22352AkD.A1D(c62112rgA022, "profile_art_style_choose_style_button_clicked");
                    AbstractC22352AkD.A1C(c62112rgA022, AbstractC18180ln.A0g(string2));
                    AbstractC22363AkO.A1G(c62112rgA022, AbstractC36434HSp.A00(19), strA0i);
                }
                AiBotCreationViewModel aiBotCreationViewModel2 = c0c2.A0A;
                if (aiBotCreationViewModel2 != null) {
                    C0WC c0wc2 = aiBotCreationViewModel2.A0N;
                    if (c0wc2 == null || (bSa = (BSa) c0wc2.getValue()) == null || (str2 = bSa.A04) == null) {
                        aiBotCreationViewModel2.A0S(true, strA0i);
                    } else {
                        String str4 = ((BSa) c0wc2.getValue()).A00;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = ((BSa) c0wc2.getValue()).A03;
                        if (str5 == null) {
                            str5 = "";
                        }
                        C0C.A06(c0c2, str2, str4, str5, strA0i, C22602AoL.A01(c0c2, 12), false);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                B5U b5u2 = (B5U) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(b5u2.A04);
                String string3 = b5u2.requireArguments().getString("UgcVisualStyleSelectionFragment.persona_id");
                if (string3 == null) {
                    throw AnonymousClass001.A0O();
                }
                C56332fO c56332fOA01 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22352AkD.A1B(c56332fOA01, "profile_art_style_skip_button_clicked");
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC18180ln.A0g(string3));
                }
                B5U.A01(b5u2);
                return C0Es.A00;
            case 34:
                AbstractC272018e.A05(82469);
                B5U b5u3 = (B5U) this.A00;
                FragmentActivity activity8 = b5u3.getActivity();
                if (activity8 == null || (applicationA0C2 = activity8.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = b5u3.A05;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC272018e.A05(82469);
                C23357B5d c23357B5d = (C23357B5d) this.A00;
                FragmentActivity activity9 = c23357B5d.getActivity();
                if (activity9 == null || (applicationA0C2 = activity9.getApplication()) == null) {
                    applicationA0C2 = AbstractC22360AkL.A0C();
                }
                c0k4 = c23357B5d.A0B;
                fbUserSessionA2g = AbstractC165607oQ.A0C(c0k4);
                return C27676Czl.A00(applicationA0C2, fbUserSessionA2g, EnumC25885CIf.A03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                AbstractC272018e.A05(147661);
                C23357B5d c23357B5d2 = (C23357B5d) this.A00;
                FragmentActivity activity10 = c23357B5d2.getActivity();
                if (activity10 == null || (applicationA0C4 = activity10.getApplication()) == null) {
                    applicationA0C4 = AbstractC22360AkL.A0C();
                }
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c23357B5d2.A0B);
                C18P.A1I(applicationA0C4, fbUserSessionA0C2);
                C23158AyA c23158AyA = new C23158AyA(applicationA0C4);
                c23158AyA.A00 = applicationA0C4;
                c23158AyA.A01 = fbUserSessionA0C2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23158AyA;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25206BsI c25206BsI = (C25206BsI) this.A00;
                BQL bql = c25206BsI.A02;
                if (bql != null && !bql.A07) {
                    c25206BsI.A05.invoke();
                }
                return AbstractC165627oS.A0S(9);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                AbstractC26261CaW.A00(num, 400896933);
                ((InterfaceC09350Kg) this.A00).resumeWith(C0Es.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((C84F) this.A00).A01;
            case 44:
                long j = C23138Axp.A07;
                C71 c71 = (C71) this.A00;
                Context contextA08 = AbstractC22353AkE.A08(c71.requireContext());
                FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(c71.A01);
                C24750yX.A0G(fbUserSessionA0C3, 0);
                Object objA00 = ((G90) AbstractC29061Hl.A06(fbUserSessionA0C3, 101226)).A00(MetaAiCustomizationRepository.class, new C43751KkZ(29, contextA08, fbUserSessionA0C3));
                C24750yX.A0C(objA00);
                MetaAiCustomizationRepository metaAiCustomizationRepository = (MetaAiCustomizationRepository) objA00;
                C24750yX.A0G(metaAiCustomizationRepository, 4);
                C23138Axp c23138Axp = new C23138Axp();
                c23138Axp.A00 = contextA08;
                c23138Axp.A01 = fbUserSessionA0C3;
                c23138Axp.A02 = fbUserSessionA0C3;
                c23138Axp.A04 = metaAiCustomizationRepository;
                C0VW c0vwA10 = AbstractC22352AkD.A10(new C46119Lqo());
                c23138Axp.A05 = c0vwA10;
                c23138Axp.A06 = c0vwA10;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23138Axp;
            case 45:
                c19pA0L = AbstractC165627oS.A0L();
                fragment = ((C27633Cz0) this.A00).A00;
                return c19pA0L.A05(fragment);
            case 46:
                return this.A00;
            case 47:
                return AbstractC22353AkE.A0t(this.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return AbstractC22360AkL.A0I(this.A00);
            case 49:
                return ((Fragment) this.A00).requireParentFragment();
        }
    }
}
