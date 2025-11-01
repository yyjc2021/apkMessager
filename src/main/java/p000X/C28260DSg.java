package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;
import com.facebook.messaging.neue.nux.NeueNuxLearnMoreFragment;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.threadview.summary.bottomsheet.MetaAiThreadSummaryBottomSheet;
import com.facebook.messaging.users.username.EditUsernameActivity;
import com.facebook.messaging.wellbeing.selfremediation.restrict.nux.RestrictNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DSg */
/* loaded from: classes6.dex */
public final class C28260DSg implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f1321$t;
    public final Object A00;

    public C28260DSg(Object obj, int i) {
        this.f1321$t = i;
        this.A00 = obj;
    }

    public static C28260DSg A00(Object obj, int i) {
        return new C28260DSg(obj, i);
    }

    public static void A01(C93934aX c93934aX, Object obj, int i) {
        c93934aX.A2V(new C28260DSg(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:664:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.CFz] */
    @Override // p000X.InterfaceC36401HRb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CcD() {
        InterfaceC875145m interfaceC875145mA0J;
        String str;
        String str2;
        Function0 function0;
        AbstractC25831CFz abstractC25831CFz;
        Fragment fragment;
        InterfaceC30140EAa interfaceC30140EAa;
        Fragment fragment2;
        C4H5 c4h5;
        ComposerEvent changeSavedRepliesModeEvent;
        FragmentActivity activity;
        C23342B4n c23342B4n;
        C09Z c09z;
        switch (this.f1321$t) {
            case 0:
                AbstractC25831CFz abstractC25831CFz2 = (AbstractC25831CFz) this.A00;
                try {
                    InterfaceC875145m interfaceC875145mA0J2 = AbstractC22356AkH.A0J(abstractC25831CFz2);
                    if (interfaceC875145mA0J2.Baj()) {
                        interfaceC875145mA0J2.Coh("read_receipt_control_fragment");
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    abstractC25831CFz2.A1b();
                    return;
                }
            case 1:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                abstractC25831CFz = (AbstractC25831CFz) this.A00;
                abstractC25831CFz.A1b();
                return;
            case 2:
                C25715C6m c25715C6m = (C25715C6m) this.A00;
                interfaceC875145mA0J = AbstractC22356AkH.A0J(c25715C6m);
                if (interfaceC875145mA0J.Baj()) {
                    ((C27486Cvv) C273418w.A0D(c25715C6m.A04)).A01 = null;
                    str = C25715C6m.__redex_internal_original_name;
                    interfaceC875145mA0J.Coh(str);
                    return;
                }
                return;
            case 3:
                ?? r5 = (AbstractC25831CFz) this.A00;
                boolean zBqr = r5.Bqr();
                c23342B4n = r5;
                if (zBqr) {
                    return;
                }
                activity = c23342B4n.getActivity();
                if (activity == null) {
                    return;
                }
                activity.finish();
                return;
            case 4:
                ((InterfaceC30105E8r) this.A00).C1D();
                return;
            case 5:
            case 6:
                ((FbFragmentActivity) this.A00).onBackPressed();
                return;
            case 7:
                c4h5 = (C4H5) this.A00;
                changeSavedRepliesModeEvent = BackPressEvent.A03;
                c4h5.ARf(changeSavedRepliesModeEvent);
                return;
            case 8:
                B3d b3d = (B3d) this.A00;
                InterfaceC875145m interfaceC875145m = b3d.A00;
                str2 = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b3d.A00;
                    if (interfaceC875145mA0J != null) {
                        str = "placed_orders_list_fragment_tag";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 9:
                C24513Bh0 c24513Bh0 = (C24513Bh0) this.A00;
                boolean z = c24513Bh0.A04;
                c4h5 = c24513Bh0.A03;
                changeSavedRepliesModeEvent = z ? BackPressEvent.A03 : new ChangeSavedRepliesModeEvent(null, C0RG.A00);
                c4h5.ARf(changeSavedRepliesModeEvent);
                return;
            case 10:
                NeueNuxLearnMoreFragment neueNuxLearnMoreFragment = (NeueNuxLearnMoreFragment) this.A00;
                N3U n3u = neueNuxLearnMoreFragment.A03;
                AnonymousClass066.A00(neueNuxLearnMoreFragment.A00);
                N3U.A00(n3u, "soft_back_press", null);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("LEARN_MORE_VIEW_MODEL_ARG", neueNuxLearnMoreFragment.A04);
                neueNuxLearnMoreFragment.A1d(bundleA0G, AbstractC44809L6o.A00(336), "nux_learn_more_back_button");
                return;
            case 11:
                B40 b40 = (B40) this.A00;
                InterfaceC875145m interfaceC875145m2 = b40.A01;
                if (interfaceC875145m2 == null || !interfaceC875145m2.Baj() || (interfaceC875145mA0J = b40.A01) == null) {
                    return;
                }
                str = "notification_sound_fragment_content_tag";
                interfaceC875145mA0J.Coh(str);
                return;
            case 12:
                InterfaceC30118E9e interfaceC30118E9e = (InterfaceC30118E9e) this.A00;
                if (interfaceC30118E9e != null) {
                    interfaceC30118E9e.CGo();
                    return;
                }
                return;
            case 13:
                interfaceC875145mA0J = ((B48) this.A00).A00;
                if (interfaceC875145mA0J == null || !interfaceC875145mA0J.Baj()) {
                    return;
                }
                str = "PinnedMessagesListViewFragment";
                interfaceC875145mA0J.Coh(str);
                return;
            case 14:
                function0 = ((C25168BrZ) this.A00).A03;
                function0.invoke();
                return;
            case 15:
                interfaceC875145mA0J = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA0J.Baj()) {
                    str = "protect_ip_address_setting_fragment";
                    interfaceC875145mA0J.Coh(str);
                    return;
                }
                return;
            case 16:
                C23374B5v c23374B5v = ((C24688Bjp) this.A00).A02.A01;
                EnumC28021Bz enumC28021Bz = c23374B5v.A04;
                if (enumC28021Bz != null) {
                    if (enumC28021Bz == EnumC28021Bz.A1G) {
                        C4CP c4cp = c23374B5v.A02;
                        if (c4cp != null) {
                            c4cp.CfX(C0RG.A00);
                            return;
                        }
                        return;
                    }
                    InterfaceC875145m interfaceC875145m3 = c23374B5v.A01;
                    if (interfaceC875145m3 == null || !interfaceC875145m3.Baj() || (interfaceC875145mA0J = c23374B5v.A01) == null) {
                        return;
                    }
                    str = C23374B5v.__redex_internal_original_name;
                    interfaceC875145mA0J.Coh(str);
                    return;
                }
                str2 = "entryPoint";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 17:
                C27159Cpq c27159Cpq = ((C24688Bjp) this.A00).A02;
                C23374B5v c23374B5v2 = c27159Cpq.A01;
                EnumC28021Bz enumC28021Bz2 = c23374B5v2.A04;
                if (enumC28021Bz2 != null) {
                    if (enumC28021Bz2 == EnumC28021Bz.A1G) {
                        FbUserSession fbUserSession = c23374B5v2.A00;
                        if (fbUserSession != null) {
                            C3E1.A00(c27159Cpq.A00, AbstractC22352AkD.A09(c23374B5v2), fbUserSession);
                            return;
                        }
                        str2 = "fbUserSession";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                str2 = "entryPoint";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 18:
                B63 b63 = (B63) this.A00;
                InterfaceC875145m interfaceC875145m4 = b63.A02;
                str2 = "contentViewManager";
                if (interfaceC875145m4 != null) {
                    if (!interfaceC875145m4.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b63.A02;
                    if (interfaceC875145mA0J != null) {
                        str = B63.__redex_internal_original_name;
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 19:
                B4H b4h = (B4H) this.A00;
                InterfaceC875145m interfaceC875145m5 = b4h.A01;
                str2 = "contentViewManager";
                if (interfaceC875145m5 != null) {
                    if (!interfaceC875145m5.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b4h.A01;
                    if (interfaceC875145mA0J != null) {
                        str = B4H.__redex_internal_original_name;
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 20:
                fragment2 = ((C24628Bir) this.A00).A01;
                fragment2.mFragmentManager.A0v();
                return;
            case 21:
                fragment2 = ((C24527BhE) this.A00).A01;
                fragment2.mFragmentManager.A0v();
                return;
            case 22:
                fragment2 = ((C24403BfE) this.A00).A01;
                fragment2.mFragmentManager.A0v();
                return;
            case 23:
                function0 = ((C24531BhI) this.A00).A02;
                function0.invoke();
                return;
            case 24:
                ((C25164BrV) this.A00).A01.Bvr();
                return;
            case 25:
                FragmentActivity activity2 = ((Fragment) this.A00).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            case 26:
                C23342B4n c23342B4n2 = (C23342B4n) this.A00;
                Fragment fragmentA0a = c23342B4n2.getParentFragmentManager().A0a("MessengerInterstitialBaseFragment");
                c23342B4n = c23342B4n2;
                if (fragmentA0a != null) {
                    AbstractC22359AkK.A1D(fragmentA0a, c23342B4n2.getParentFragmentManager());
                    C23Q c23q = c23342B4n2.A01;
                    if (c23q == null) {
                        str2 = "quickPromotionMsysManager";
                    } else {
                        Long l = c23342B4n2.A1X().A02;
                        InterstitialTrigger interstitialTrigger = c23342B4n2.A00;
                        if (interstitialTrigger != null) {
                            InterstitialTriggerContext interstitialTriggerContext = interstitialTrigger.A01;
                            String strA00 = interstitialTriggerContext != null ? interstitialTriggerContext.A00("contextual_id") : null;
                            Context context = c23342B4n2.getContext();
                            if (context == null) {
                                throw AnonymousClass001.A0O();
                            }
                            InterstitialTrigger interstitialTrigger2 = c23342B4n2.A00;
                            if (interstitialTrigger2 != null) {
                                c23q.A01(context, interstitialTrigger2.A01, l, strA00);
                                c23342B4n = c23342B4n2;
                            }
                        }
                        str2 = "trigger";
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                activity = c23342B4n.getActivity();
                if (activity == null) {
                }
                activity.finish();
                return;
            case 27:
            case 28:
            case 29:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 51:
            case 59:
            case 60:
            case 65:
            default:
                c09z = (C09Z) this.A00;
                c09z.A0z();
                return;
            case 31:
                interfaceC875145mA0J = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA0J.Baj()) {
                    str = C6D.__redex_internal_original_name;
                    interfaceC875145mA0J.Coh(str);
                    return;
                }
                return;
            case 32:
                interfaceC875145mA0J = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA0J.Baj()) {
                    str = C6M.__redex_internal_original_name;
                    interfaceC875145mA0J.Coh(str);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C25725C6x c25725C6x = (C25725C6x) this.A00;
                InterfaceC875145m interfaceC875145m6 = c25725C6x.A02;
                str2 = "contentViewManager";
                if (interfaceC875145m6 != null) {
                    if (!interfaceC875145m6.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = c25725C6x.A02;
                    if (interfaceC875145mA0J != null) {
                        str = "read_receipt_fragment_content_tag";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 34:
                C25703C6a c25703C6a = (C25703C6a) this.A00;
                InterfaceC875145m interfaceC875145m7 = c25703C6a.A01;
                str2 = "contentViewManager";
                if (interfaceC875145m7 != null) {
                    if (!interfaceC875145m7.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = c25703C6a.A01;
                    if (interfaceC875145mA0J != null) {
                        str = "marketplace_calling_fragment_content_tag";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C24546BhX) this.A00).A02;
                function0.invoke();
                return;
            case 36:
                function0 = ((C24547BhY) this.A00).A04;
                function0.invoke();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Cn9 cn9 = ((C154767Kn) this.A00).A03;
                if (cn9 == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC30140EAa = cn9.A00.A0R;
                interfaceC30140EAa.onBackPressed();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                interfaceC30140EAa = (InterfaceC30140EAa) this.A00;
                interfaceC30140EAa.onBackPressed();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((MessengerMePreferenceActivity) this.A00).onBackPressed();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                B5R b5r = ((C24423BfY) this.A00).A01.A00;
                InterfaceC875145m interfaceC875145m8 = b5r.A01;
                str2 = "contentViewManager";
                if (interfaceC875145m8 != null) {
                    if (!interfaceC875145m8.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b5r.A01;
                    if (interfaceC875145mA0J != null) {
                        str = B5R.__redex_internal_original_name;
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 44:
                ((C23343B4o) this.A00).Bqr();
                return;
            case 45:
                AbstractC22352AkD.A1S(this.A00);
                return;
            case 46:
                c09z = ((C27012CnO) this.A00).A00;
                c09z.A0z();
                return;
            case 47:
                C23324B3t c23324B3t = ((C24640Bj3) this.A00).A03.A00;
                D9E d9e = c23324B3t.A02;
                str2 = "viewData";
                if (d9e != null) {
                    CKC ckc = (CKC) d9e.A05.getValue();
                    if (ckc == null || ckc.ordinal() != 4) {
                        C27606CyT c27606CyT = c23324B3t.A01;
                        if (c27606CyT == null) {
                            str2 = "mediaManagerLogger";
                        } else {
                            if (c23324B3t.A00 != null) {
                                Long l2 = c27606CyT.A04;
                                if (l2 != null) {
                                    AbstractC22360AkL.A1A(c27606CyT.A05, l2.longValue());
                                }
                                c27606CyT.A00 = 0;
                                c27606CyT.A01 = 0;
                                c27606CyT.A02 = 0L;
                                AbstractC22360AkL.A11(c23324B3t);
                                return;
                            }
                            str2 = "fbUserSession";
                        }
                    } else {
                        D9E d9e2 = c23324B3t.A02;
                        if (d9e2 != null) {
                            D9E.A00(d9e2).A00("MEDIA_MANAGER_SELECT_CANCEL");
                            MutableLiveData mutableLiveData = d9e2.A05;
                            if (mutableLiveData.getValue() == CKC.A06) {
                                AbstractC22357AkI.A0G(d9e2.A07).A00(mutableLiveData, CKC.A04);
                                AbstractC22357AkI.A0G(d9e2.A07).A00(d9e2.A04, AnonymousClass001.A0t());
                                return;
                            }
                            return;
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                fragment = ((C24427Bfc) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 49:
                B41 b41 = ((C24429Bfe) this.A00).A01.A00;
                C26197CYd c26197CYd = b41.A01;
                if (c26197CYd == null) {
                    str2 = "viewData";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                c26197CYd.A00();
                AbstractC22353AkE.A1B(b41);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                fragment = (Fragment) this.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 52:
                C25721C6s c25721C6s = (C25721C6s) this.A00;
                InterfaceC875145m interfaceC875145m9 = c25721C6s.A01;
                str2 = "contentViewManager";
                if (interfaceC875145m9 != null) {
                    if (!interfaceC875145m9.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = c25721C6s.A01;
                    if (interfaceC875145mA0J != null) {
                        str = "thread_settings_following_fragment_content_tag";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 53:
                ((C24916BnV) this.A00).A00.CcD();
                return;
            case 54:
                C24642Bj5 c24642Bj5 = (C24642Bj5) this.A00;
                c24642Bj5.A04.invoke(1L);
                function0 = c24642Bj5.A03;
                function0.invoke();
                return;
            case 55:
                MetaAiThreadSummaryBottomSheet metaAiThreadSummaryBottomSheet = ((C24927Bng) this.A00).A01.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                metaAiThreadSummaryBottomSheet.A1d().A11(MetaAiThreadSummaryBottomSheet.A06(metaAiThreadSummaryBottomSheet));
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C25724C6v c25724C6v = (C25724C6v) this.A00;
                InterfaceC875145m interfaceC875145m10 = c25724C6v.A02;
                str2 = "contentViewManager";
                if (interfaceC875145m10 != null) {
                    if (!interfaceC875145m10.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = c25724C6v.A02;
                    if (interfaceC875145mA0J != null) {
                        str = "thread_typing_indicator_control_fragment";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 57:
                C25716C6n c25716C6n = (C25716C6n) this.A00;
                C27020CnW c27020CnW = c25716C6n.A08;
                abstractC25831CFz = c25716C6n;
                if (c27020CnW != null) {
                    EditUsernameActivity editUsernameActivity = c27020CnW.A00;
                    C48396N2n c48396N2n = editUsernameActivity.A00;
                    if (c48396N2n != null && editUsernameActivity.A01 != null) {
                        editUsernameActivity.A2g();
                        C25716C6n c25716C6n2 = editUsernameActivity.A01;
                        if (c25716C6n2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c48396N2n.A02(c25716C6n2.A00);
                    }
                    c27020CnW.A00.finish();
                    return;
                }
                abstractC25831CFz.A1b();
                return;
            case 58:
                B42 b42 = ((C27767D3c) this.A00).A08;
                if (b42 == null) {
                    return;
                }
                try {
                    InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b42.mView);
                    if (interfaceC875145mA00.Baj()) {
                        interfaceC875145mA00.Coh("safe_website_browsing_fragment");
                        return;
                    }
                    return;
                } catch (IllegalStateException unused2) {
                    activity = b42.getActivity();
                    if (activity == null) {
                        return;
                    }
                }
                break;
            case 61:
                function0 = ((C24552Bhd) this.A00).A03;
                function0.invoke();
                return;
            case 62:
                interfaceC875145mA0J = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA0J.Baj()) {
                    str = "nudity_protection_settings_fragment";
                    interfaceC875145mA0J.Coh(str);
                    return;
                }
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C4Q c4q = ((RestrictNuxFragment) this.A00).A01;
                if (c4q != null) {
                    C4Q.A01(c4q, false);
                    return;
                } else {
                    str2 = "presenter";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
            case 64:
                interfaceC875145mA0J = ((B43) this.A00).A01;
                if (interfaceC875145mA0J == null) {
                    str2 = "contentViewManager";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                str = "group_invite_fragment";
                interfaceC875145mA0J.Coh(str);
                return;
            case 66:
                function0 = ((C25224Bsb) this.A00).A0B;
                function0.invoke();
                return;
            case 67:
                ((C25121Bqo) this.A00).A09.A00.Bqr();
                return;
            case 68:
                ((C24560Bhl) this.A00).A04.C40();
                return;
            case 69:
                ((C24747Bkm) this.A00).A02.Bvr();
                return;
            case 70:
                B3W b3w = (B3W) this.A00;
                InterfaceC875145m interfaceC875145m11 = b3w.A00;
                str2 = "contentViewManager";
                if (interfaceC875145m11 != null) {
                    if (!interfaceC875145m11.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b3w.A00;
                    if (interfaceC875145mA0J != null) {
                        str = "EMPLOYEE_DISCLOSURE_NUX_FRAGMENT_TAG";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 71:
                B3X b3x = (B3X) this.A00;
                InterfaceC875145m interfaceC875145m12 = b3x.A00;
                str2 = "contentViewManager";
                if (interfaceC875145m12 != null) {
                    if (!interfaceC875145m12.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b3x.A00;
                    if (interfaceC875145mA0J != null) {
                        str = "META_AI_DISCLOSURE_NUX_FRAGMENT_TAG";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 72:
                B3h b3h = (B3h) this.A00;
                InterfaceC875145m interfaceC875145m13 = b3h.A01;
                str2 = "contentViewManager";
                if (interfaceC875145m13 != null) {
                    if (!interfaceC875145m13.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = b3h.A01;
                    if (interfaceC875145mA0J != null) {
                        str = "PUBLIC_TEST_DISCLOSURE_NUX_FRAGMENT_TAG";
                        interfaceC875145mA0J.Coh(str);
                        return;
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 73:
                c09z = ((C24657BjK) this.A00).A03.A00;
                c09z.getParentFragmentManager().A1P(AbstractC93724aA.A00(432), Bundle.EMPTY);
                c09z.A0z();
                return;
        }
    }
}
