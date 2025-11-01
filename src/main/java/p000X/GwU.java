package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.marketplace.banner.messagingcommerce.MarkAsShippedShipmentDetailsFragment;
import com.facebook.messaging.newfriendbump.bottomsheet.turnonupsell.NewFriendBumpTurnOnUpsellBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class GwU implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f1950$t;
    public final Object A00;

    public GwU(Object obj, int i) {
        this.f1950$t = i;
        this.A00 = obj;
    }

    public static GwU A00(Object obj, int i) {
        return new GwU(obj, i);
    }

    public static void A01(C41681s6 c41681s6, LithoView lithoView, C93934aX c93934aX, Object obj, int i) {
        c93934aX.A2V(new GwU(obj, i));
        c93934aX.A0l(1.0f);
        C93914aV c93914aVA2N = c93934aX.A2N();
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            lithoView.A12(new AnonymousClass209(c41681s6).A00());
        } else {
            componentTree.A0L(c93914aVA2N);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC36401HRb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CcD() {
        HO3 ho3;
        String str;
        Fragment fragment;
        MarkAsShippedShipmentDetailsFragment markAsShippedShipmentDetailsFragment;
        Function0 function0;
        Fragment fragment2;
        FragmentActivity activity;
        InterfaceC875145m interfaceC875145m;
        String str2;
        FragmentActivity fragmentActivityRequireActivity;
        Fragment fragment3;
        switch (this.f1950$t) {
            case 0:
                fragment3 = (Fragment) this.A00;
                CallerContext callerContext = F4O.A14;
                fragmentActivityRequireActivity = fragment3.getActivity();
                if (fragmentActivityRequireActivity == null) {
                    return;
                }
                fragmentActivityRequireActivity.onBackPressed();
                return;
            case 1:
            case 7:
            case 8:
            case 20:
            case 21:
            case 24:
            default:
                fragment3 = (Fragment) this.A00;
                fragmentActivityRequireActivity = fragment3.getActivity();
                if (fragmentActivityRequireActivity == null) {
                }
                fragmentActivityRequireActivity.onBackPressed();
                return;
            case 2:
                function0 = ((C31910Evc) this.A00).A04;
                function0.invoke();
                return;
            case 3:
                function0 = ((C31911Evd) this.A00).A04;
                function0.invoke();
                return;
            case 4:
                F4A f4a = (F4A) this.A00;
                InterfaceC875145m interfaceC875145m2 = f4a.A01;
                C24750yX.A0F(interfaceC875145m2);
                if (interfaceC875145m2.Baj()) {
                    interfaceC875145m = f4a.A01;
                    C24750yX.A0F(interfaceC875145m);
                    str2 = "DARK_MODE_SETTING_FRAGMENT_TAG";
                    interfaceC875145m.Coh(str2);
                    return;
                }
                return;
            case 5:
            case 27:
                activity = ((Fragment) this.A00).requireActivity();
                activity.finish();
                return;
            case 6:
                EVl eVl = (EVl) this.A00;
                InterfaceC875145m interfaceC875145m3 = eVl.A01;
                str = "contentViewManager";
                if (interfaceC875145m3 != null) {
                    if (!interfaceC875145m3.Baj()) {
                        return;
                    }
                    interfaceC875145m = eVl.A01;
                    if (interfaceC875145m != null) {
                        str2 = EVl.__redex_internal_original_name;
                        interfaceC875145m.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 9:
                return;
            case 10:
                EVc eVc = (EVc) this.A00;
                InterfaceC875145m interfaceC875145m4 = eVc.A01;
                if (interfaceC875145m4 == null || !interfaceC875145m4.Baj()) {
                    return;
                }
                interfaceC875145m = eVc.A01;
                C24750yX.A0F(interfaceC875145m);
                str2 = "nicknames_fragment_content_tag";
                interfaceC875145m.Coh(str2);
                return;
            case 11:
                F0B f0b = (F0B) this.A00;
                FbUserSession fbUserSession = f0b.A01;
                if (fbUserSession != null) {
                    ((C34221GDe) C1C7.A05(fbUserSession, 99744)).A01();
                    fragment = f0b;
                    FragmentActivity activity2 = fragment.getActivity();
                    C24750yX.A0K(activity2, AbstractC165597oP.A00(40));
                    AbstractC41925Jrq.A03(activity2);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 12:
                F4P f4p = (F4P) this.A00;
                InterfaceC875145m interfaceC875145m5 = f4p.A01;
                str = "contentViewManager";
                if (interfaceC875145m5 != null) {
                    if (!interfaceC875145m5.Baj()) {
                        return;
                    }
                    interfaceC875145m = f4p.A01;
                    if (interfaceC875145m != null) {
                        str2 = F4P.__redex_internal_original_name;
                        interfaceC875145m.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                EVh.A01((EVh) this.A00);
                return;
            case 14:
                fragment = (Fragment) this.A00;
                FragmentActivity activity22 = fragment.getActivity();
                C24750yX.A0K(activity22, AbstractC165597oP.A00(40));
                AbstractC41925Jrq.A03(activity22);
                return;
            case 15:
                ((View.OnClickListener) this.A00).onClick(null);
                return;
            case 16:
                SelectMessagesFragment selectMessagesFragment = ((C33782Fvd) this.A00).A00;
                F0h f0h = selectMessagesFragment.A03;
                if (f0h != null) {
                    FbUserSession fbUserSession2 = selectMessagesFragment.A00;
                    if (fbUserSession2 != null) {
                        f0h.A06(fbUserSession2);
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 17:
                C35165Glf c35165Glf = (C35165Glf) this.A00;
                boolean z = c35165Glf.A0A;
                C34121G7x c34121G7x = c35165Glf.A06;
                if (z) {
                    c34121G7x.A00();
                    return;
                }
                FeedbackReportFragment feedbackReportFragment = c34121G7x.A00;
                FeedbackReportFragment.A0E(feedbackReportFragment);
                markAsShippedShipmentDetailsFragment = feedbackReportFragment;
                markAsShippedShipmentDetailsFragment.A0z();
                return;
            case 18:
                markAsShippedShipmentDetailsFragment = ((C33801Fvw) this.A00).A00;
                markAsShippedShipmentDetailsFragment.A0z();
                return;
            case 19:
                ((C33802Fvx) this.A00).A00.onBackPressed();
                return;
            case 22:
                NewFriendBumpTurnOnUpsellBottomSheetFragment newFriendBumpTurnOnUpsellBottomSheetFragment = (NewFriendBumpTurnOnUpsellBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                newFriendBumpTurnOnUpsellBottomSheetFragment.A0z();
                C82653sT.A01(newFriendBumpTurnOnUpsellBottomSheetFragment.A00, newFriendBumpTurnOnUpsellBottomSheetFragment.fbUserSession, newFriendBumpTurnOnUpsellBottomSheetFragment.A01);
                return;
            case 23:
                ((C33855Fwy) this.A00).A00.A0H.A00.A1Z(false);
                return;
            case 25:
                EVm eVm = (EVm) this.A00;
                EL0 el0 = EVm.A0J;
                C3JA c3ja = eVm.A00;
                if (c3ja != null) {
                    c3ja.A00();
                }
                ImmutableList immutableList = eVm.A03;
                if (immutableList == null || immutableList.isEmpty()) {
                    AbstractC165617oR.A1T(ECH.A0e(eVm.A0C), 2132026034);
                    return;
                }
                return;
            case 26:
                ((GLF) this.A00).A03();
                return;
            case 28:
                ((EW2) this.A00).Bqr();
                return;
            case 29:
                ho3 = ((C32816Fcc) this.A00).A07;
                ho3.CcD();
                return;
            case 30:
                C56481S9t c56481S9t = (C56481S9t) this.A00;
                int i = C56481S9t.A0I;
                ho3 = c56481S9t.A03;
                if (ho3 == null) {
                    str = "onUpListener";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ho3.CcD();
                return;
            case 31:
                Fragment fragment4 = (Fragment) this.A00;
                try {
                    InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(fragment4);
                    if (interfaceC875145mA0J.Baj()) {
                        interfaceC875145mA0J.Coh("safety_detection_settings_fragment");
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    activity = fragment4.getActivity();
                    if (activity == null) {
                        return;
                    }
                }
                break;
            case 32:
                BlockMemberFragment blockMemberFragment = (BlockMemberFragment) this.A00;
                Fz0 fz0 = blockMemberFragment.A05;
                if (fz0 != null) {
                    fz0.A00.A0A.A00();
                }
                blockMemberFragment.A10();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C34664GdI c34664GdI = ((EVd) this.A00).A01;
                if (c34664GdI != null) {
                    fragment2 = c34664GdI.A0D;
                    activity = fragment2.getActivity();
                    if (activity == null) {
                        return;
                    }
                    activity.finish();
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 34:
                ((FbFragmentActivity) ((C32801FcE) this.A00).A05).finish();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C34111G5x c34111G5x = ((EVb) this.A00).A02;
                if (c34111G5x != null) {
                    fragment2 = c34111G5x.A0A;
                    activity = fragment2.getActivity();
                    if (activity == null) {
                    }
                    activity.finish();
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 36:
                EVW evw = (EVW) this.A00;
                G5s g5s = evw.A01;
                if (g5s != null) {
                    EVW evw2 = g5s.A0B;
                    if (evw2 != null && ((InterfaceC875145m) evw2.A04.getValue()).Baj()) {
                        ((InterfaceC875145m) evw2.A04.getValue()).Coh("restricted_list_fragment");
                    }
                    FragmentActivity activity3 = evw.getActivity();
                    if (activity3 != null) {
                        activity3.onNavigateUp();
                        return;
                    }
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C32947Ffn c32947Ffn = ((EVV) this.A00).A01;
                if (c32947Ffn != null) {
                    EVV evv = c32947Ffn.A07;
                    if (evv != null) {
                        evv.A1X();
                        return;
                    }
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((AbstractC25831CFz) this.A00).A1b();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                fragmentActivityRequireActivity = ((Fragment) this.A00).requireActivity();
                fragmentActivityRequireActivity.onBackPressed();
                return;
        }
    }
}
