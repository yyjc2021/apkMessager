package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity.Web2MobileOnboardingActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.activity.Web2MobileResetActivity;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileResetFragment;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.headerviewbinder.FriendRequestHeaderViewBinderImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.hscrollitemviewbinder.FriendRequestHScrollItemViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.headerviewbinder.PeopleYouMayKnowHeaderViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation;
import com.facebook.messaging.friending.seemore.bottomsheet.FriendRequestOptionsBottomSheetFragment;
import com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AsQ */
/* loaded from: classes6.dex */
public final class C22832AsQ extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1019$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22832AsQ(Object obj, int i) {
        super(0);
        this.f1019$t = i;
        this.A00 = obj;
    }

    public static C0K4 A00(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22832AsQ(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0071  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        C273418w c273418w;
        Web2MobileOnboardingActivity web2MobileOnboardingActivity;
        Web2MobileResetFragment web2MobileResetFragment;
        C27582Cy0 c27582Cy0;
        String str2;
        C0X0 c0x0BH4;
        InterfaceC875145m interfaceC875145m;
        Fragment b3b;
        String str3;
        C22833AsR c22833AsRA0R;
        C2KN c2kn;
        EnumC131656Hr enumC131656Hr;
        C2KO c2ko;
        C08B c08bB3B;
        C08B c08bB3B2;
        C0X0 c0x0;
        String str4;
        Fragment c23377B5y;
        InterfaceC875145m interfaceC875145m2;
        String str5;
        C4C1 c4c1;
        PeopleYouMayKnowHscrollViewBinderImplementation peopleYouMayKnowHscrollViewBinderImplementation;
        switch (this.f1019$t) {
            case 0:
                Web2MobileOnboardingActivity web2MobileOnboardingActivity2 = (Web2MobileOnboardingActivity) this.A00;
                c273418w = web2MobileOnboardingActivity2.A02;
                web2MobileOnboardingActivity = web2MobileOnboardingActivity2;
                return AbstractC29061Hl.A06(AbstractC22360AkL.A0J(web2MobileOnboardingActivity, c273418w), 115244);
            case 1:
                Web2MobileResetActivity web2MobileResetActivity = (Web2MobileResetActivity) this.A00;
                c273418w = web2MobileResetActivity.A00;
                web2MobileOnboardingActivity = web2MobileResetActivity;
                return AbstractC29061Hl.A06(AbstractC22360AkL.A0J(web2MobileOnboardingActivity, c273418w), 115244);
            case 2:
            case 19:
            case 24:
            case 29:
                return this.A00;
            case 3:
            case 20:
            case 25:
            case 30:
                return AbstractC22353AkE.A0t(this.A00);
            case 4:
            case 21:
            case 26:
            case 31:
                return AbstractC22360AkL.A0I(this.A00);
            case 5:
                AbstractC272018e.A05(147784);
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                return new C23171AyN(AbstractC22355AkG.A07(baseMigBottomSheetDialogFragment), baseMigBottomSheetDialogFragment.fbUserSession);
            case 6:
                return new C26887ClB((Web2MobileOnboardingFragment) this.A00);
            case 7:
                web2MobileResetFragment = (Web2MobileResetFragment) this.A00;
                Web2MobileResetFragment.A07(web2MobileResetFragment);
                return C0Es.A00;
            case 8:
                C26167CVp c26167CVp = ((Web2MobileResetFragment) this.A00).A00;
                if (c26167CVp != null) {
                    c27582Cy0 = (C27582Cy0) C273418w.A0D(c26167CVp.A06);
                    str2 = "WEB_EOTR_RESET_CH_MOBILE_CONFIRMATION_DIALOG_CANCEL";
                    c27582Cy0.A01(str2);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 9:
                return new C26888ClC((Web2MobileResetFragment) this.A00);
            case 10:
                web2MobileResetFragment = (Web2MobileResetFragment) this.A00;
                C26167CVp c26167CVp2 = web2MobileResetFragment.A00;
                if (c26167CVp2 != null) {
                    ((C27582Cy0) C273418w.A0D(c26167CVp2.A06)).A01("WEB_EOTR_RESET_CH_MOBILE_DELETE_ERROR_DIALOG_RETRY");
                    Web2MobileResetFragment.A07(web2MobileResetFragment);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 11:
                C26167CVp c26167CVp3 = ((Web2MobileResetFragment) this.A00).A00;
                if (c26167CVp3 != null) {
                    c27582Cy0 = (C27582Cy0) C273418w.A0D(c26167CVp3.A06);
                    str2 = "WEB_EOTR_RESET_CH_MOBILE_DELETE_ERROR_DIALOG_CANCEL";
                    c27582Cy0.A01(str2);
                    return C0Es.A00;
                }
                str = "viewData";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 12:
                return C18P.A0b(C1CO.A08(), 36325690928290532L);
            case 13:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 14:
                C23377B5y c23377B5y2 = (C23377B5y) this.A00;
                FbUserSession fbUserSession = c23377B5y2.A00;
                str = "fbUserSession";
                if (fbUserSession != null) {
                    C273418w.A0G(c23377B5y2.A08);
                    if (c23377B5y2.A00 != null) {
                        return new C27974DGw(fbUserSession, C34831en.A00() ? null : (C42261tN) c23377B5y2.A0D.getValue(), AbstractC22359AkK.A0v(C1CO.A03(), 72622618460685416L));
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
                C23377B5y c23377B5y3 = (C23377B5y) this.A00;
                Context contextRequireContext = c23377B5y3.requireContext();
                if (c23377B5y3.A00 != null) {
                    return c45421zA.A00(contextRequireContext);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 16:
                C23377B5y c23377B5y4 = (C23377B5y) this.A00;
                CKX ckx = c23377B5y4.A03;
                if (ckx == CKX.A0F || ckx == CKX.A0E) {
                    FragmentActivity activity = c23377B5y4.getActivity();
                    if (activity != null && (c0x0BH4 = activity.BH4()) != null) {
                        c0x0BH4.A0v();
                    }
                } else {
                    if (C34831en.A00()) {
                        GRh gRh = (GRh) C272118f.A01(101295);
                        FbUserSession fbUserSession2 = c23377B5y4.A00;
                        if (fbUserSession2 != null) {
                            gRh.A02(fbUserSession2, new FolderNameDrawerFolderKey(EnumC28011By.A0J), false);
                            C4CP c4cp = c23377B5y4.A04;
                            if (c4cp != null) {
                                c4cp.AGS(AbstractC68893Dm.A00(c23377B5y4.A03));
                            }
                        }
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    C4CP c4cp2 = c23377B5y4.A04;
                    if (c4cp2 != null) {
                        c4cp2.CfX(C0RG.A00);
                    }
                }
                return C0Es.A00;
            case 17:
                C23377B5y c23377B5y5 = (C23377B5y) this.A00;
                Context context = c23377B5y5.getContext();
                if (context != null) {
                    FbUserSession fbUserSession3 = c23377B5y5.A00;
                    if (fbUserSession3 != null) {
                        C3E1.A00(context, AbstractC22352AkD.A09(c23377B5y5), fbUserSession3);
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 18:
                C23377B5y c23377B5y6 = (C23377B5y) this.A00;
                InterfaceC875145m interfaceC875145m3 = c23377B5y6.A01;
                str = "contentViewManager";
                if (interfaceC875145m3 != null) {
                    if (interfaceC875145m3.Baj()) {
                        interfaceC875145m = c23377B5y6.A01;
                        if (interfaceC875145m != null) {
                            b3b = new B3b();
                            str3 = B3b.__redex_internal_original_name;
                            interfaceC875145m.DA5(b3b, str3);
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 22:
                FbUserSession fbUserSession4 = ((B44) this.A00).A00;
                if (fbUserSession4 != null) {
                    return new C27974DGw(fbUserSession4, null, null);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 23:
                B44 b44 = (B44) this.A00;
                FragmentActivity activity2 = b44.getActivity();
                if (activity2 != null && (c08bB3B = activity2.B3B()) != null) {
                    c08bB3B.A03();
                }
                c22833AsRA0R = AbstractC22356AkH.A0R(b44.A05);
                c2kn = C2KN.A07;
                enumC131656Hr = EnumC131656Hr.A0F;
                c2ko = C2KO.A0C;
                c22833AsRA0R.A05(EnumC81693qi.A0K, enumC131656Hr, c2kn, c2ko);
                return C0Es.A00;
            case 27:
                FbUserSession fbUserSession5 = ((B3b) this.A00).A00;
                if (fbUserSession5 != null) {
                    return new C27974DGw(fbUserSession5, null, null);
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 28:
                B3b b3b2 = (B3b) this.A00;
                FragmentActivity activity3 = b3b2.getActivity();
                if (activity3 != null && (c08bB3B2 = activity3.B3B()) != null) {
                    c08bB3B2.A03();
                }
                c22833AsRA0R = AbstractC22356AkH.A0R(b3b2.A06);
                c2kn = C2KN.A07;
                enumC131656Hr = EnumC131656Hr.A0F;
                c2ko = C2KO.A0y;
                c22833AsRA0R.A05(EnumC81693qi.A0K, enumC131656Hr, c2kn, c2ko);
                return C0Es.A00;
            case 32:
                ((InterfaceC30164EAy) this.A00).C9B();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new DKZ(this.A00, 0);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C4C1 friendRequestOptionsBottomSheetFragment = new FriendRequestOptionsBottomSheetFragment();
                c0x0 = ((FriendRequestHeaderViewBinderImplementation) this.A00).A01;
                str4 = "FriendRequestOptionsBottomSheetFragment";
                c4c1 = friendRequestOptionsBottomSheetFragment;
                c4c1.A0x(c0x0, str4);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((FriendRequestHeaderViewBinderImplementation) this.A00).A05.A00), "messenger_friending_event");
                if (c62112rgA0A.isSampled()) {
                    C23278B0k c23278B0k = new C23278B0k();
                    c23278B0k.A01(C2KN.A0C, "major_surface");
                    c23278B0k.A01(C2KO.A0B, "minor_surface");
                    C23280B0m c23280B0m = new C23280B0m();
                    AbstractC22352AkD.A1A(C2KS.A0E, c23280B0m);
                    AbstractC22362AkN.A1F(c23278B0k, c23280B0m, c62112rgA0A);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("FriendRequestsHomeComposeFragment.friend_requests_folder_entry_point", "INBOX_SHORTCUT");
                c23377B5y = new C23377B5y();
                c23377B5y.setArguments(bundleA0G);
                interfaceC875145m2 = ((FriendRequestHScrollItemViewBinderImplementation) this.A00).A03;
                if (interfaceC875145m2.Baj()) {
                    str5 = C23377B5y.__redex_internal_original_name;
                    interfaceC875145m2.DA5(c23377B5y, str5);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C2KN c2kn2 = C2KN.A0C;
                c23377B5y = new B44();
                AbstractC22362AkN.A18(c23377B5y, c2kn2);
                interfaceC875145m2 = ((FriendRequestHScrollItemViewBinderImplementation) this.A00).A03;
                if (interfaceC875145m2.Baj()) {
                    str5 = B44.__redex_internal_original_name;
                    interfaceC875145m2.DA5(c23377B5y, str5);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation = (PeopleYouMayKnowHeaderViewBinderImplementation) this.A00;
                AbstractC22356AkH.A0R(peopleYouMayKnowHeaderViewBinderImplementation.A06).A05(EnumC81693qi.A11, null, C2KN.A0C, C2KO.A0x);
                C4C1 suggestedConnectionsExplainerBottomSheetFragment = new SuggestedConnectionsExplainerBottomSheetFragment();
                c0x0 = peopleYouMayKnowHeaderViewBinderImplementation.A01;
                str4 = "SuggestedConnectionsExplainerBottomSheetFragment";
                c4c1 = suggestedConnectionsExplainerBottomSheetFragment;
                c4c1.A0x(c0x0, str4);
                return C0Es.A00;
            case 44:
                interfaceC875145m = ((PeopleYouMayKnowHeaderViewBinderImplementation) this.A00).A03;
                if (interfaceC875145m.Baj()) {
                    b3b = new C23352B4y();
                    str3 = C23352B4y.__redex_internal_original_name;
                    interfaceC875145m.DA5(b3b, str3);
                }
                return C0Es.A00;
            case 45:
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation2 = (PeopleYouMayKnowHeaderViewBinderImplementation) this.A00;
                C3RW c3rw = peopleYouMayKnowHeaderViewBinderImplementation2.A08;
                CK9 ck9 = CK9.A04;
                C24750yX.A0G(c3rw, 0);
                PeopleYouMayKnowOptionsBottomSheetFragment peopleYouMayKnowOptionsBottomSheetFragment = new PeopleYouMayKnowOptionsBottomSheetFragment();
                peopleYouMayKnowOptionsBottomSheetFragment.A00 = c3rw;
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putSerializable("surface_key", ck9);
                peopleYouMayKnowOptionsBottomSheetFragment.setArguments(bundleA0G2);
                c0x0 = peopleYouMayKnowHeaderViewBinderImplementation2.A01;
                str4 = "PeopleYouMayKnowOptionsBottomSheetFragment";
                c4c1 = peopleYouMayKnowOptionsBottomSheetFragment;
                c4c1.A0x(c0x0, str4);
                return C0Es.A00;
            case 46:
                peopleYouMayKnowHscrollViewBinderImplementation = (PeopleYouMayKnowHscrollViewBinderImplementation) this.A00;
                interfaceC875145m = peopleYouMayKnowHscrollViewBinderImplementation.A03;
                if (interfaceC875145m.Baj()) {
                    CK9 ck92 = CK9.A03;
                    b3b = new C23352B4y();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putSerializable("PeopleYouMayKnowSeeMoreFragmentSurfaceKey", ck92);
                    b3b.setArguments(bundleA0G3);
                    str3 = C23352B4y.__redex_internal_original_name;
                    interfaceC875145m.DA5(b3b, str3);
                }
                return C0Es.A00;
            case 47:
                peopleYouMayKnowHscrollViewBinderImplementation = (PeopleYouMayKnowHscrollViewBinderImplementation) this.A00;
                C46976MYv c46976MYv = (C46976MYv) AbstractC165627oS.A12(peopleYouMayKnowHscrollViewBinderImplementation.A00, 132503);
                if (c46976MYv.A01()) {
                    c46976MYv.A00(EnumC131656Hr.A0a, new C22832AsQ(peopleYouMayKnowHscrollViewBinderImplementation, 46));
                } else {
                    interfaceC875145m = peopleYouMayKnowHscrollViewBinderImplementation.A03;
                    if (interfaceC875145m.Baj()) {
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C23333B4d c23333B4d = (C23333B4d) this.A00;
                c23333B4d.A05 = false;
                C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23333B4d.A0E);
                if (c23333B4d.A00 != null) {
                    int iA08 = C18N.A08(C37601jo.A00(c37601joA0W), 36605061371272651L);
                    if (iA08 == 1 || iA08 == 2) {
                        c23333B4d.A0G.A00();
                    }
                    AbstractC22359AkK.A1C(c23333B4d);
                    return C0Es.A00;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 49:
                ((C23333B4d) this.A00).A05 = false;
                return C0Es.A00;
        }
    }
}
