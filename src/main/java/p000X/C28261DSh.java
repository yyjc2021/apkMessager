package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.aibot.voice.viewcreator.setting.voicesettingfragment.AiVoiceSettingsBottomSheet;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import com.facebook.messaging.communitymessaging.adminactions.removememberoptions.RemoveMemberOptionsBottomSheetFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.defaulteb.nux.EbDefaultUpsellFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.fragment.HsmPinCodeSetupBaseFragment;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet.VerifyKeysActionDrawerBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsSetupFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbEmployeeRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.recoverycodemigration.fragment.EbProdRecoveryCodeMigrationFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EbRestoreRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGdriveRestoreFailureFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinCodeRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinDisabledFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinResetYourPinFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinTryAgainFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtcFirstGreetingFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsOtherStepsToRestoreFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsResetYourRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EndOfTheRoadNoBackupsFragment;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.fragment.Web2MobileOnboardingFragment;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.health.lowdiskspaceblockpage.LowDiskSpaceBlockPageFragment;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.memories.nux.MemoriesNuxFragment;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DSh */
/* loaded from: classes6.dex */
public final class C28261DSh implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f1322$t;
    public final Object A00;

    public C28261DSh(Object obj, int i) {
        this.f1322$t = i;
        this.A00 = obj;
    }

    public static C28261DSh A00(Object obj, int i) {
        return new C28261DSh(obj, i);
    }

    public static void A01(C2H4 c2h4, C93934aX c93934aX, Object obj, int i) {
        c93934aX.A2V(new C28261DSh(obj, i));
        c2h4.A00(c93934aX.A2N());
    }

    public static void A02(MigColorScheme migColorScheme, C93934aX c93934aX, Object obj, int i) {
        c93934aX.A2V(new C28261DSh(obj, i));
        c93934aX.A2P();
        c93934aX.A2R(migColorScheme.B7S());
    }

    public static void A03(C93934aX c93934aX, Object obj, int i) {
        c93934aX.A2V(new C28261DSh(obj, i));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:1152:0x0b6b. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x09e2  */
    /* JADX WARN: Removed duplicated region for block: B:1219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1256:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:668:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:785:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:989:0x06f8  */
    /* JADX WARN: Type inference failed for: r1v159, types: [X.09Z] */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r4v29, types: [com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.upsell.fragment.StorageSettingsEbUpsellFragment] */
    /* JADX WARN: Type inference failed for: r4v31, types: [com.facebook.messaging.encryptedbackups.web2mobile.ui.fragment.Web2MobileResetFragment] */
    @Override // p000X.InterfaceC36401HRb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CcD() {
        DMR dmrA0a;
        String str;
        InterfaceC875145m interfaceC875145mA00;
        String str2;
        Function0 function0;
        int i;
        Function0 function0A01;
        int i2;
        Fragment fragment;
        EAB eab;
        C27444CvD c27444CvD;
        C27371Cte c27371Cte;
        InterfaceC875145m interfaceC875145mA0J;
        String str3;
        C4CP c4cp;
        ViewGroup viewGroup;
        Object value;
        BTG btg;
        AbstractC27651CzM abstractC27651CzM;
        String str4;
        EncryptedBackupsBaseFragment encryptedBackupsBaseFragment;
        C62082rd c62082rd;
        BaseFragment baseFragment;
        Context context;
        C23333B4d c23333B4d;
        FragmentActivity activity;
        C08B c08bB3B;
        Cw6 cw6;
        C4C1 c4c1;
        switch (this.f1322$t) {
            case 0:
                ((C27089Cog) this.A00).A00.onBackPressed();
                return;
            case 1:
                Fragment fragment2 = (Fragment) this.A00;
                AbstractC22359AkK.A1D(fragment2, fragment2.getParentFragmentManager());
                return;
            case 2:
                C23326B3v c23326B3v = (C23326B3v) this.A00;
                InterfaceC875145m interfaceC875145m = c23326B3v.A00;
                str4 = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.Baj()) {
                        return;
                    }
                    interfaceC875145mA0J = c23326B3v.A00;
                    if (interfaceC875145mA0J != null) {
                        str3 = C23326B3v.__redex_internal_original_name;
                        interfaceC875145mA0J.Coh(str3);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 3:
                abstractC27651CzM = ((C24318Bdr) this.A00).A01;
                abstractC27651CzM.A0A();
                return;
            case 4:
                c62082rd = (Fragment) this.A00;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 5:
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                AbstractC27651CzM abstractC27651CzM2 = c25239Bsr.A0A;
                abstractC27651CzM2.A0L(abstractC27651CzM2.A0M(), C25239Bsr.A0B(c25239Bsr));
                return;
            case 6:
                function0 = ((C25203BsF) this.A00).A05;
                function0.invoke();
                return;
            case 7:
                abstractC27651CzM = ((C24937Bnq) this.A00).A02;
                abstractC27651CzM.A0A();
                return;
            case 8:
                function0 = ((C25107Bqa) this.A00).A06;
                function0.invoke();
                return;
            case 9:
                function0 = ((C25177Bri) this.A00).A05;
                function0.invoke();
                return;
            case 10:
                abstractC27651CzM = ((B5Y) this.A00).A03;
                if (abstractC27651CzM == null) {
                    return;
                }
                abstractC27651CzM.A0A();
                return;
            case 11:
                C25199BsA c25199BsA = (C25199BsA) this.A00;
                AbstractC27651CzM abstractC27651CzM3 = c25199BsA.A03;
                C0C.A03((C0C) abstractC27651CzM3, 2132018420, 2132018419, abstractC27651CzM3.A0N(c25199BsA.A02), false);
                return;
            case 12:
                C25236Bsn c25236Bsn = (C25236Bsn) this.A00;
                int i3 = C25236Bsn.A0K;
                function0 = c25236Bsn.A0C;
                function0.invoke();
                return;
            case 13:
                function0 = ((C25238Bsp) this.A00).A0A;
                function0.invoke();
                return;
            case 14:
                function0 = ((C24461BgA) this.A00).A02;
                function0.invoke();
                return;
            case 15:
                function0 = ((C24665BjS) this.A00).A02;
                function0.invoke();
                return;
            case 16:
            case 17:
            case 19:
            case 20:
            case 27:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case 75:
            case 162:
            default:
                c4c1 = (C09Z) this.A00;
                c4c1.A0z();
                return;
            case 18:
                function0 = ((C25233Bsk) this.A00).A05;
                function0.invoke();
                return;
            case 21:
                abstractC27651CzM = ((C24984Bob) this.A00).A01;
                abstractC27651CzM.A0A();
                return;
            case 22:
                C23356B5c c23356B5c = (C23356B5c) this.A00;
                DA3 da3A0X = AbstractC22358AkJ.A0X(c23356B5c.A03);
                String string = c23356B5c.requireArguments().getString("UgcProfileCreationFragment.persona_id");
                if (string == null) {
                    throw AnonymousClass001.A0O();
                }
                C2ON c2onA01 = C23356B5c.A01(c23356B5c);
                C56332fO c56332fOA01 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22359AkK.A1E(c2onA01, c56332fOA01, "profile_upgrade_nux_cancel_button_clicked");
                    AbstractC22356AkH.A18(c56332fOA01, AbstractC18180ln.A0g(string));
                }
                abstractC27651CzM = c23356B5c.A01;
                if (abstractC27651CzM == null) {
                    throw AnonymousClass001.A0O();
                }
                abstractC27651CzM.A0A();
                return;
            case 23:
                abstractC27651CzM = ((B5G) this.A00).A01;
                if (abstractC27651CzM == null) {
                    throw AnonymousClass001.A0O();
                }
                abstractC27651CzM.A0A();
                return;
            case 24:
                B5U.A01((B5U) this.A00);
                return;
            case 25:
                C25206BsI c25206BsI = (C25206BsI) this.A00;
                BQL bql = c25206BsI.A02;
                if ((bql != null ? bql.A00 : null) == CJH.A04) {
                    function0 = c25206BsI.A06;
                    function0.invoke();
                    return;
                }
                c25206BsI.A07.invoke();
                if ((bql != null ? bql.A00 : null) == CJH.A02) {
                    D8F d8f = c25206BsI.A01;
                    long jA0A = AbstractC22360AkL.A0A(c25206BsI.A04);
                    C2ON c2on = c25206BsI.A00;
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d8f.A00), "gen_ai_studio_msgr_creation_client_event");
                    if (c62112rgA0A.isSampled()) {
                        AbstractC22356AkH.A17(c2on, c62112rgA0A, "event", "remix_review_screen_cancel_button_clicked");
                        AbstractC22363AkO.A1G(c62112rgA0A, "remixed_from_persona_id", String.valueOf(jA0A));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                C25718C6p c25718C6p = (C25718C6p) this.A00;
                InterfaceC875145m interfaceC875145m2 = c25718C6p.A00;
                if (interfaceC875145m2 == null || !interfaceC875145m2.Baj() || (interfaceC875145mA0J = c25718C6p.A00) == null) {
                    return;
                }
                str3 = C25718C6p.__redex_internal_original_name;
                interfaceC875145mA0J.Coh(str3);
                return;
            case 28:
                function0 = ((C24803Blg) this.A00).A03;
                function0.invoke();
                return;
            case 29:
                InterfaceC875145m interfaceC875145m3 = ((MemuSettingFragment) this.A00).A00;
                if (interfaceC875145m3 != null) {
                    C29787DyU c29787DyU = C29787DyU.A00;
                    if (interfaceC875145m3.Baj()) {
                        c29787DyU.invoke(interfaceC875145m3);
                        return;
                    }
                    return;
                }
                return;
            case 30:
                C25717C6o c25717C6o = (C25717C6o) this.A00;
                interfaceC875145mA0J = c25717C6o.A00;
                if (interfaceC875145mA0J == null || !interfaceC875145mA0J.Baj()) {
                    return;
                }
                C23098Ax4 c23098Ax4 = (C23098Ax4) c25717C6o.A04.getValue();
                C0WC c0wc = c23098Ax4.A06;
                do {
                    value = c0wc.getValue();
                    btg = (BTG) value;
                } while (!c0wc.AH4(value, BTG.A00((InterfaceC60216UDy) btg.A00, btg.A02, btg.A03, false, btg.A01)));
                c23098Ax4.A01();
                str3 = "memu_settings_uploaded_photos_content_tag";
                interfaceC875145mA0J.Coh(str3);
                return;
            case 31:
                ((AbstractC48312Ay) this.A00).Bqr();
                return;
            case 32:
                ((C23355B5b) this.A00).Bqr();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C25720C6r c25720C6r = (C25720C6r) this.A00;
                InterfaceC875145m interfaceC875145m4 = c25720C6r.A02;
                str4 = "contentViewManager";
                if (interfaceC875145m4 != null) {
                    if (!interfaceC875145m4.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = c25720C6r.A02;
                    if (interfaceC875145mA00 != null) {
                        str2 = "AiBotEmbodimentPipSettingFragmentContentTag";
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 34:
                function0 = ((C24468BgH) this.A00).A02;
                function0.invoke();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C24179Bbc) this.A00).A02;
                function0.invoke();
                return;
            case 36:
                AiVoiceSettingsBottomSheet aiVoiceSettingsBottomSheet = (AiVoiceSettingsBottomSheet) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                aiVoiceSettingsBottomSheet.A02 = false;
                aiVoiceSettingsBottomSheet.getChildFragmentManager().A0v();
                LithoView lithoView = aiVoiceSettingsBottomSheet.A00;
                if (lithoView != null) {
                    lithoView.A11(aiVoiceSettingsBottomSheet.A1T(AbstractC22352AkD.A0O(lithoView)).AJi(AbstractC22352AkD.A0O(lithoView), aiVoiceSettingsBottomSheet.A1U()));
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((B50) this.A00).Bqr();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                viewGroup = ((B4F) this.A00).A00;
                if (viewGroup == null) {
                    interfaceC875145mA0J = AbstractC44921yC.A00(viewGroup);
                    str3 = B4F.__redex_internal_original_name;
                    interfaceC875145mA0J.Coh(str3);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C6T c6t = (C6T) this.A00;
                View view = c6t.mView;
                if (view != null) {
                    if (c6t.A00 != null) {
                        interfaceC875145mA00 = AbstractC44921yC.A00(view);
                        str2 = C6T.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                    str4 = "fbUserSession";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25722C6t c25722C6t = (C25722C6t) this.A00;
                InterfaceC875145m interfaceC875145m5 = c25722C6t.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m5 != null) {
                    if (!interfaceC875145m5.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = c25722C6t.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = "b2p_call_consent_content_tag";
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C25723C6u c25723C6u = (C25723C6u) this.A00;
                InterfaceC875145m interfaceC875145m6 = c25723C6u.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m6 != null) {
                    if (!interfaceC875145m6.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = c25723C6u.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = "marketing_messaging_opt_in_status_hub_fragment_content_tag";
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                MuteMemberOptionsFragment muteMemberOptionsFragment = (MuteMemberOptionsFragment) this.A00;
                if (muteMemberOptionsFragment.A04 == null) {
                    str4 = "adminActionsUiHelper";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                interfaceC875145mA0J = muteMemberOptionsFragment.A03;
                C0X0 parentFragmentManager = muteMemberOptionsFragment.getParentFragmentManager();
                str3 = "MuteMemberOptionsFragment";
                if (interfaceC875145mA0J == null || !interfaceC875145mA0J.Baj()) {
                    AbstractC22359AkK.A1D(muteMemberOptionsFragment, parentFragmentManager);
                    return;
                }
                interfaceC875145mA0J.Coh(str3);
                return;
            case 44:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S("primary_bottom_sheet"), "updateState:MuteMemberOptionsLayout.handleSuspendMemberScreenChange");
                    return;
                }
                return;
            case 45:
                Fragment fragment3 = (Fragment) this.A00;
                C26303CbC c26303CbC = RemoveMemberOptionsBottomSheetFragment.A07;
                AbstractC22359AkK.A1D(fragment3, fragment3.getParentFragmentManager());
                return;
            case 46:
                B3e b3e = (B3e) this.A00;
                InterfaceC875145m interfaceC875145m7 = b3e.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m7 != null) {
                    if (!interfaceC875145m7.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b3e.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = B3e.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 47:
                B3i b3i = (B3i) this.A00;
                InterfaceC875145m interfaceC875145m8 = b3i.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m8 != null) {
                    if (!interfaceC875145m8.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b3i.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = B3i.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                B3f b3f = (B3f) this.A00;
                InterfaceC875145m interfaceC875145m9 = b3f.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m9 != null) {
                    if (!interfaceC875145m9.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b3f.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = B3f.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 49:
                B3g b3g = (B3g) this.A00;
                InterfaceC875145m interfaceC875145m10 = b3g.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m10 != null) {
                    if (!interfaceC875145m10.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b3g.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = B3g.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C23336B4g c23336B4g = (C23336B4g) this.A00;
                C23336B4g.A04(c23336B4g);
                if (C23336B4g.A09(c23336B4g)) {
                    C23336B4g.A05(c23336B4g);
                    return;
                }
                return;
            case 51:
                C23336B4g c23336B4g2 = (C23336B4g) this.A00;
                C23336B4g.A04(c23336B4g2);
                if (C23336B4g.A09(c23336B4g2)) {
                    C23336B4g.A07(c23336B4g2, null, "dismiss", null);
                    C23336B4g.A05(c23336B4g2);
                    return;
                }
                return;
            case 52:
                C23337B4h.A04((C23337B4h) this.A00);
                return;
            case 53:
                C23335B4f.A02((C23335B4f) this.A00);
                return;
            case 54:
                C23350B4w c23350B4w = (C23350B4w) this.A00;
                if (c23350B4w.A07) {
                    LithoView lithoView2 = c23350B4w.A02;
                    if (lithoView2 != null) {
                        AbstractC1072652a.A01(lithoView2);
                        c23350B4w.A07 = false;
                        C23350B4w.A01(c23350B4w);
                        return;
                    }
                    str4 = "lithoView";
                } else {
                    InterfaceC875145m interfaceC875145m11 = c23350B4w.A01;
                    str4 = "contentViewManager";
                    if (interfaceC875145m11 != null) {
                        if (!interfaceC875145m11.Baj()) {
                            return;
                        }
                        interfaceC875145mA00 = c23350B4w.A01;
                        if (interfaceC875145mA00 != null) {
                            str2 = C23350B4w.__redex_internal_original_name;
                            interfaceC875145mA00.Coh(str2);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 55:
                B4M b4m = (B4M) this.A00;
                InterfaceC875145m interfaceC875145m12 = b4m.A00;
                str4 = "contentViewManager";
                if (interfaceC875145m12 != null) {
                    if (!interfaceC875145m12.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b4m.A00;
                    if (interfaceC875145mA00 != null) {
                        str2 = B4M.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C23371B5r c23371B5r = (C23371B5r) this.A00;
                if (C24750yX.areEqual(c23371B5r.requireArguments().getString("community_creation_nux_entry_point"), "menu_tab")) {
                    GRh gRh = (GRh) C273418w.A0D(c23371B5r.A09);
                    FbUserSession fbUserSession = c23371B5r.A00;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    gRh.A05(fbUserSession, C0RG.A0Y, true);
                }
                C23371B5r.A01(c23371B5r);
                return;
            case 57:
                C23369B5p c23369B5p = (C23369B5p) this.A00;
                InterfaceC875145m interfaceC875145m13 = c23369B5p.A02;
                str4 = "contentViewManager";
                if (interfaceC875145m13 != null) {
                    if (!interfaceC875145m13.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = c23369B5p.A02;
                    if (interfaceC875145mA00 != null) {
                        str2 = C23369B5p.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 58:
                C23334B4e.A02((C23334B4e) this.A00);
                return;
            case 59:
                C23372B5s.A02((C23372B5s) this.A00);
                return;
            case 60:
                C23351B4x c23351B4x = (C23351B4x) this.A00;
                AbstractC22357AkI.A0S(c23351B4x.A0D).A03(new CommunityMessagingLoggerModel(CO8.A0C, D0D.A01(c23351B4x.A06), null, null, null, null, AbstractC44809L6o.A00(156), "community_creation_message_group_chat", AbstractC93724aA.A00(95), null, null, null));
                C23351B4x.A01(c23351B4x);
                return;
            case 61:
                C23373B5u.A03((C23373B5u) this.A00, false);
                return;
            case 62:
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A00;
                D4P d4p = communityEditingProfileFragment.A02;
                if (d4p == null) {
                    str4 = "communityProfileLogger";
                } else {
                    Community community = communityEditingProfileFragment.A03;
                    str4 = "community";
                    if (community != null) {
                        long jA0B = AbstractC22357AkI.A0B(community);
                        Community community2 = communityEditingProfileFragment.A03;
                        if (community2 != null) {
                            D4P.A00(d4p, null, null, 6, 0, jA0B, AbstractC22358AkJ.A09(community2), AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A)));
                            if (communityEditingProfileFragment.A06 == null) {
                                str4 = "alertDialogBuilderFactory";
                            } else {
                                Context contextRequireContext = communityEditingProfileFragment.requireContext();
                                MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
                                if (migColorScheme != null) {
                                    C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                                    c23061AwO.A0M(2132020503);
                                    c23061AwO.A05(2132020502);
                                    c23061AwO.A09(new DDF(communityEditingProfileFragment, 33));
                                    c23061AwO.A08(new DDF(communityEditingProfileFragment, 34));
                                    c23061AwO.A03();
                                    return;
                                }
                                str4 = "colorScheme";
                            }
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                B3Y b3y = (B3Y) this.A00;
                InterfaceC875145m interfaceC875145m14 = b3y.A00;
                str4 = "contentViewManager";
                if (interfaceC875145m14 != null) {
                    if (!interfaceC875145m14.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b3y.A00;
                    if (interfaceC875145mA00 != null) {
                        str2 = B3Y.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 64:
                viewGroup = ((B4I) this.A00).A00;
                if (viewGroup == null) {
                }
                break;
            case 65:
                ((C23347B4s) this.A00).Bqr();
                return;
            case 66:
                ((C25663C0v) this.A00).Bqr();
                return;
            case 67:
            case 152:
                FragmentActivity activity2 = ((Fragment) this.A00).getActivity();
                if (activity2 != null) {
                    activity2.onBackPressed();
                    return;
                }
                return;
            case 68:
                B4O b4o = (B4O) this.A00;
                InterfaceC875145m interfaceC875145m15 = b4o.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m15 != null) {
                    if (!interfaceC875145m15.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b4o.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = B4O.__redex_internal_original_name;
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 69:
                interfaceC875145mA00 = ((C24722BkN) this.A00).A02;
                str2 = C23339B4j.__redex_internal_original_name;
                interfaceC875145mA00.Coh(str2);
                return;
            case 70:
            case 71:
                B4G b4g = (B4G) this.A00;
                InterfaceC875145m interfaceC875145m16 = b4g.A01;
                str4 = "contentViewManager";
                if (interfaceC875145m16 != null) {
                    if (!interfaceC875145m16.Baj()) {
                        return;
                    }
                    interfaceC875145mA00 = b4g.A01;
                    if (interfaceC875145mA00 != null) {
                        str2 = "SuggestedChatsRequestFragment";
                        interfaceC875145mA00.Coh(str2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 72:
                B3o b3o = (B3o) this.A00;
                InterfaceC875145m interfaceC875145m17 = b3o.A00;
                if (interfaceC875145m17 == null || !interfaceC875145m17.Baj() || (interfaceC875145mA0J = b3o.A00) == null) {
                    return;
                }
                str3 = "suggested_community_chat_fragment_tag";
                interfaceC875145mA0J.Coh(str3);
                return;
            case 73:
                ((C23370B5q) this.A00).Bqr();
                return;
            case 74:
                function0 = ((C24858BmZ) this.A00).A0B;
                function0.invoke();
                return;
            case 76:
                AbstractC22352AkD.A1S(this.A00);
                return;
            case 77:
                C27596CyH c27596CyH = ((C27533Cwp) this.A00).A00.A09;
                if (c27596CyH != null) {
                    c27596CyH.A02.A10();
                    return;
                }
                return;
            case 78:
                AbstractC22360AkL.A11(((C27120CpC) this.A00).A01);
                return;
            case 79:
                AbstractC22360AkL.A11(((C27121CpD) this.A00).A01);
                return;
            case 80:
                AbstractC22360AkL.A11(((C27122CpE) this.A00).A01);
                return;
            case 81:
                ((C24353BeQ) this.A00).A02.A00.mFragmentManager.A1P("EbUpsellBsIntroFragment", AbstractC071909t.A00(AbstractC93754aD.A1b("fragmentResult", true)));
                return;
            case 82:
                EbDefaultUpsellFragment ebDefaultUpsellFragment = ((C24199Bbw) this.A00).A01.A00;
                Aws aws = ebDefaultUpsellFragment.A01;
                if (aws == null) {
                    str4 = "viewModel";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                Bundle bundleA1a = ebDefaultUpsellFragment.A1a();
                AbstractC22357AkI.A0T(aws.A06).A07("DEFAULT_EB_UPSELL_CLOSE_CLICK");
                AbstractC22356AkH.A0U(aws.A05).A0K(false);
                C273418w.A0G(aws.A04);
                AbstractC22358AkJ.A13(bundleA1a, aws.A02, ebDefaultUpsellFragment, EnumC26000CMu.A0X.key);
                FragmentActivity activity3 = ebDefaultUpsellFragment.getActivity();
                if (activity3 == null || (c08bB3B = activity3.B3B()) == null) {
                    return;
                }
                c08bB3B.A03();
                return;
            case 83:
                ((C24354BeR) this.A00).A01.A00.A1d();
                return;
            case 84:
                ((C24355BeS) this.A00).A01.A00.A1d();
                return;
            case 85:
                eab = ((C24597BiM) this.A00).A01;
                eab.CcD();
                return;
            case 86:
                ((C25045Bpa) this.A00).A01.A00.A1d();
                return;
            case 87:
                function0 = ((C24809Blm) this.A00).A07;
                function0.invoke();
                return;
            case 88:
                function0 = ((C24495Bgi) this.A00).A02;
                function0.invoke();
                return;
            case 89:
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment = ((C24728BkT) this.A00).A03.A00;
                if (hsmPinCodeRestoreFragment instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
                    AbstractC22353AkE.A1A(hsmPinCodeRestoreFragment);
                    return;
                }
                hsmPinCodeRestoreFragment.A0A = true;
                AbstractC22353AkE.A1A(hsmPinCodeRestoreFragment);
                cw6 = hsmPinCodeRestoreFragment.A05;
                if (cw6 != null) {
                    str4 = "secureAuthListener";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                HsmPinCodeRestoreFragment hsmPinCodeRestoreFragment2 = ((C24810Bln) this.A00).A04.A00;
                if (hsmPinCodeRestoreFragment2 instanceof EncryptedBackupsHsmPinCodeRestoreFragment) {
                    AbstractC22353AkE.A1A(hsmPinCodeRestoreFragment2);
                    return;
                }
                hsmPinCodeRestoreFragment2.A0A = true;
                AbstractC22353AkE.A1A(hsmPinCodeRestoreFragment2);
                cw6 = hsmPinCodeRestoreFragment2.A05;
                if (cw6 != null) {
                }
                break;
            case 91:
                DMO dmo = (DMO) ((C25204BsG) this.A00).A04;
                int i4 = dmo.f1250$t;
                HsmPinCodeSetupBaseFragment hsmPinCodeSetupBaseFragment = (HsmPinCodeSetupBaseFragment) dmo.A00;
                C27856DAm c27856DAmA1p = hsmPinCodeSetupBaseFragment.A1p();
                switch (i4) {
                    case 0:
                        i = 11;
                        function0A01 = C29688Dwh.A01(hsmPinCodeSetupBaseFragment, i);
                        break;
                    case 1:
                        i = 16;
                        function0A01 = C29688Dwh.A01(hsmPinCodeSetupBaseFragment, i);
                        break;
                    case 2:
                        i2 = 24;
                        function0A01 = C29671DwQ.A00(hsmPinCodeSetupBaseFragment, i2);
                        break;
                    default:
                        i2 = 27;
                        function0A01 = C29671DwQ.A00(hsmPinCodeSetupBaseFragment, i2);
                        break;
                }
                boolean zA1U = AbstractC22359AkK.A1U(c27856DAmA1p.A05);
                C27535Cwr c27535Cwr = c27856DAmA1p.A0C;
                if (zA1U) {
                    c27535Cwr.A00("SETUP_PIN_CODE_SETUP_CONFIRM_CANCEL_CLICK");
                    C27856DAm.A01(c27856DAmA1p);
                    return;
                } else {
                    c27535Cwr.A00("SETUP_PIN_CODE_SETUP_CANCEL_CLICK");
                    function0A01.invoke();
                    return;
                }
            case 92:
                ?? r4 = ((C24202Bbz) this.A00).A01.A00;
                C27627Cyt c27627Cyt = r4.A01;
                if (c27627Cyt == null) {
                    str4 = "storageManagementSettingsLogger";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                c27627Cyt.A00("STORAGE_SETTINGS_EB_SETUP_NUX_DISMISSED");
                c23333B4d = r4;
                activity = c23333B4d.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case 93:
                interfaceC875145mA0J = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA0J.Baj()) {
                    str3 = C6V.__redex_internal_original_name;
                    interfaceC875145mA0J.Coh(str3);
                    return;
                }
                return;
            case 94:
                VerifyKeysActionDrawerBottomSheetFragment verifyKeysActionDrawerBottomSheetFragment = ((C24496Bgj) this.A00).A02.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                C23107AxE c23107AxE = (C23107AxE) verifyKeysActionDrawerBottomSheetFragment.A03.getValue();
                D4Q.A00((D4Q) C273418w.A0D(c23107AxE.A03), "BACK_PRESSED");
                c23107AxE.A07.D60(null);
                return;
            case 95:
                fragment = ((C24203Bc0) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 96:
                fragment = ((C24204Bc1) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 97:
                c62082rd = ((C24205Bc2) this.A00).A01.A00;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 98:
                c62082rd = ((C24206Bc3) this.A00).A01.A00;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 99:
                baseFragment = ((C24358BeV) this.A00).A01.A00;
                baseFragment.A1j();
                return;
            case 100:
                c27444CvD = ((C24209Bc6) this.A00).A01;
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment = c27444CvD.A00;
                encryptedBackupsSetupFragment.A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22353AkE.A1A(encryptedBackupsSetupFragment);
                return;
            case 101:
                c27444CvD = ((C24210Bc7) this.A00).A01;
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment2 = c27444CvD.A00;
                encryptedBackupsSetupFragment2.A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22353AkE.A1A(encryptedBackupsSetupFragment2);
                return;
            case 102:
                ((C24211Bc8) this.A00).A01.A00();
                return;
            case 103:
                c27371Cte = ((C24359BeW) this.A00).A02.A00;
                AbstractC22357AkI.A0T(c27371Cte.A08).A09("SETUP_ADVANCED_SETUP_CANCEL_CLICK");
                if (!c27371Cte.A0A) {
                    AbstractC22357AkI.A0T(c27371Cte.A08).A07("back btn pressed");
                }
                AbstractC22357AkI.A0G(c27371Cte.A06).A00(c27371Cte.A00, CKG.A02);
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                c27444CvD = ((C24212Bc9) this.A00).A01;
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment22 = c27444CvD.A00;
                encryptedBackupsSetupFragment22.A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22353AkE.A1A(encryptedBackupsSetupFragment22);
                return;
            case 105:
                ((C24213BcA) this.A00).A01.CUl();
                return;
            case 106:
                c27444CvD = ((C24214BcB) this.A00).A01;
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment222 = c27444CvD.A00;
                encryptedBackupsSetupFragment222.A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22353AkE.A1A(encryptedBackupsSetupFragment222);
                return;
            case 107:
                c27444CvD = ((C24215BcC) this.A00).A01;
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment2222 = c27444CvD.A00;
                encryptedBackupsSetupFragment2222.A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22353AkE.A1A(encryptedBackupsSetupFragment2222);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                fragment = ((C24216BcD) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 109:
                BaseFragment baseFragment2 = ((C24497Bgk) this.A00).A01.A00;
                baseFragment2.A1d().A09("SETUP_ADVANCED_SETUP_LOCAL_STORAGE_SETUP_CANCEL_CLICK");
                baseFragment = baseFragment2;
                baseFragment.A1j();
                return;
            case 110:
                EbSetupRecoveryCodeFragment ebSetupRecoveryCodeFragment = ((C24674Bjb) this.A00).A02.A00;
                EbSetupRecoveryCodeFragment.A08(ebSetupRecoveryCodeFragment);
                baseFragment = ebSetupRecoveryCodeFragment;
                baseFragment.A1j();
                return;
            case 111:
                ((C24217BcE) this.A00).A01.A00();
                return;
            case 112:
                c27371Cte = ((C25217BsU) this.A00).A03.A00;
                AbstractC22357AkI.A0T(c27371Cte.A08).A09("SETUP_ADVANCED_SETUP_CANCEL_CLICK");
                if (!c27371Cte.A0A) {
                }
                AbstractC22357AkI.A0G(c27371Cte.A06).A00(c27371Cte.A00, CKG.A02);
                return;
            case 113:
                ((C24218BcF) this.A00).A01.CcD();
                return;
            case 114:
                ((C24599BiO) this.A00).A01.CcD();
                return;
            case 115:
                c27444CvD = ((C24219BcG) this.A00).A01;
                EncryptedBackupsSetupFragment encryptedBackupsSetupFragment22222 = c27444CvD.A00;
                encryptedBackupsSetupFragment22222.A1d().A09("SETUP_INTRO_SCREEN_BACK_BUTTON_CLICK");
                AbstractC22353AkE.A1A(encryptedBackupsSetupFragment22222);
                return;
            case 116:
                eab = ((C24360BeX) this.A00).A01;
                eab.CcD();
                return;
            case 117:
                eab = ((C24220BcH) this.A00).A01;
                eab.CcD();
                return;
            case 118:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment2 = ((C24221BcI) this.A00).A01.A00;
                dmrA0a = AbstractC22353AkE.A0a(encryptedBackupsBaseFragment2);
                str = "RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_BACK_CLICKED";
                encryptedBackupsBaseFragment = encryptedBackupsBaseFragment2;
                dmrA0a.A08(str);
                AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                return;
            case 119:
                eab = ((C25166BrX) this.A00).A01;
                eab.CcD();
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                C27134CpQ c27134CpQ = ((C24811Blo) this.A00).A03;
                EbOneTimeCodeRestoreFragment ebOneTimeCodeRestoreFragment = c27134CpQ.A00;
                DMR dmr = ebOneTimeCodeRestoreFragment.A00;
                if (dmr != null) {
                    ebOneTimeCodeRestoreFragment.A1b();
                    dmr.A08("OTC_RESTORE_BACK_BUTTON_CLICK");
                    EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = c27134CpQ.A01;
                    C0VW.A00(null, "", (C0VW) ebOneTimeCodeRestoreViewModel.A0N);
                    ebOneTimeCodeRestoreViewModel.A0L.D60(ViewState.Init.A00);
                    AbstractC22352AkD.A1W(ebOneTimeCodeRestoreViewModel.A0I, null, false);
                    AbstractC22352AkD.A1W(ebOneTimeCodeRestoreViewModel.A0H, null, 0);
                    baseFragment = ebOneTimeCodeRestoreFragment;
                    baseFragment.A1j();
                    return;
                }
                str4 = "restoreFlowLogger";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 121:
                EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment = ((C24785BlO) this.A00).A01.A00;
                DMR dmr2 = ebOneTimeCodeWaitFragment.A00;
                if (dmr2 != null) {
                    ebOneTimeCodeWaitFragment.A1b();
                    dmr2.A08("OTC_DEVICE_LIST_BACK_BUTTON_CLICK");
                    c62082rd = ebOneTimeCodeWaitFragment;
                    AbstractC22353AkE.A1A(c62082rd);
                    return;
                }
                str4 = "restoreFlowLogger";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 122:
                c4c1 = ((C25158BrP) this.A00).A01.A00;
                c4c1.A0z();
                return;
            case 123:
                fragment = ((C24729BkU) this.A00).A03.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 124:
                EbEmployeeRecoveryCodeMigrationFragment ebEmployeeRecoveryCodeMigrationFragment = ((C24601BiQ) this.A00).A01.A00;
                AbstractC22357AkI.A0T(ebEmployeeRecoveryCodeMigrationFragment.A04).A07("DISMISS_BUTTON_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0X, ebEmployeeRecoveryCodeMigrationFragment);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                EbProdRecoveryCodeMigrationFragment ebProdRecoveryCodeMigrationFragment = ((C24361BeY) this.A00).A01.A00;
                AbstractC22357AkI.A0T(ebProdRecoveryCodeMigrationFragment.A04).A07("NUX_DISMISS_BUTTON_TAP");
                AbstractC22354AkF.A1S(EnumC26000CMu.A0X, ebProdRecoveryCodeMigrationFragment);
                return;
            case 126:
                c4c1 = ((C24362BeZ) this.A00).A01.A00;
                c4c1.A0z();
                return;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                fragment = ((C24223BcK) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 128:
                c62082rd = ((C25215BsS) this.A00).A01.A00;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 129:
                EbRestoreRecoveryCodeFragment ebRestoreRecoveryCodeFragment = ((C24812Blp) this.A00).A03.A01;
                FbUserSession fbUserSessionA0L = C18P.A0L(ebRestoreRecoveryCodeFragment);
                C26142CTt c26142CTt = ebRestoreRecoveryCodeFragment.A04;
                if (c26142CTt != null) {
                    C24750yX.A0G(fbUserSessionA0L, 0);
                    dmrA0a = AbstractC22356AkH.A0T(c26142CTt.A02);
                    str = "RESTORE_ENTER_RECOVERY_CODE_SCREEN_IMPRESSION";
                    encryptedBackupsBaseFragment = ebRestoreRecoveryCodeFragment;
                    dmrA0a.A08(str);
                    AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                    return;
                }
                str4 = "viewData";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 130:
                EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment = ((C24224BcL) this.A00).A00.A00;
                C27279Crs c27279Crs = encryptedBackupsHsmPinDisabledFragment.A01;
                if (c27279Crs == null) {
                    str4 = "hsmPinDisabledViewData";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                AbstractC22356AkH.A0T(c27279Crs.A02).A08("PIN_CODE_RESTORE_BLOCKED_CLOSE_CLICK");
                encryptedBackupsHsmPinDisabledFragment.A1s();
                return;
            case 131:
                EncryptedBackupsHsmPinTryAgainFragment encryptedBackupsHsmPinTryAgainFragment = ((C24602BiR) this.A00).A03.A00;
                CTM ctm = encryptedBackupsHsmPinTryAgainFragment.A00;
                if (ctm == null) {
                    str4 = "hsmPinTryAgainViewData";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                AbstractC22356AkH.A0T(ctm.A02).A08("PIN_CODE_RESTORE_LOCKED_CLOSE_CLICK");
                encryptedBackupsHsmPinTryAgainFragment.A1s();
                return;
            case 132:
                EncryptedBackupsGdriveRestoreFailureFragment encryptedBackupsGdriveRestoreFailureFragment = ((C24498Bgl) this.A00).A00.A00;
                AbstractC22353AkE.A0a(encryptedBackupsGdriveRestoreFailureFragment).A08("RESTORE_TROUBLESHOOTING_3P_CLOSE_BUTTON_CLICK");
                encryptedBackupsGdriveRestoreFailureFragment.A1m(C29690Dwj.A01(encryptedBackupsGdriveRestoreFailureFragment, 10), C29690Dwj.A01(encryptedBackupsGdriveRestoreFailureFragment, 11), 2132023097, 2132023096, 2132022275, 2132022274);
                return;
            case 133:
                fragment = ((C24909BnO) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 134:
                EncryptedBackupsHsmPinResetYourPinFragment encryptedBackupsHsmPinResetYourPinFragment = ((C24363Bea) this.A00).A02.A00;
                CSX csx = encryptedBackupsHsmPinResetYourPinFragment.A00;
                if (csx == null) {
                    str4 = "pinResetYourPinViewData";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                dmrA0a = AbstractC22356AkH.A0T(csx.A01);
                str = "RESTORE_BACKUP_RESET_PIN_BACK_BUTTON_CLICK";
                encryptedBackupsBaseFragment = encryptedBackupsHsmPinResetYourPinFragment;
                dmrA0a.A08(str);
                AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                return;
            case 135:
                fragment = ((C24786BlP) this.A00).A05.A01;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 136:
                EncryptedBackupsOtcFirstGreetingFragment encryptedBackupsOtcFirstGreetingFragment = ((C24603BiS) this.A00).A01.A00;
                CV2 cv2 = encryptedBackupsOtcFirstGreetingFragment.A00;
                if (cv2 != null) {
                    dmrA0a = AbstractC22356AkH.A0T(cv2.A03);
                    str = "RESTORE_SCREEN_SKIP_CLICK";
                    encryptedBackupsBaseFragment = encryptedBackupsOtcFirstGreetingFragment;
                    dmrA0a.A08(str);
                    AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                    return;
                }
                str4 = "viewData";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 137:
                EncryptedBackupsOtherStepsToRestoreFragment encryptedBackupsOtherStepsToRestoreFragment = ((C24604BiT) this.A00).A02.A00;
                CSW csw = encryptedBackupsOtherStepsToRestoreFragment.A00;
                if (csw == null) {
                    str4 = "otherStepsToRestoreViewData";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                dmrA0a = AbstractC22356AkH.A0T(csw.A01);
                str = "RESTORE_BACKUP_OTHER_STEPS_TO_RESTORE_BACK_BUTTON_CLICK";
                encryptedBackupsBaseFragment = encryptedBackupsOtherStepsToRestoreFragment;
                dmrA0a.A08(str);
                AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                return;
            case 138:
                EncryptedBackupsResetYourRecoveryCodeFragment encryptedBackupsResetYourRecoveryCodeFragment = ((C24364Beb) this.A00).A02.A00;
                CSV csv = encryptedBackupsResetYourRecoveryCodeFragment.A00;
                if (csv == null) {
                    str4 = "resetYourRecoveryCodeViewData";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                dmrA0a = AbstractC22356AkH.A0T(csv.A01);
                str = "RESTORE_BACKUP_BACK_FROM_RESET_YOUR_RECOVERY_CODE_SCREEN";
                encryptedBackupsBaseFragment = encryptedBackupsResetYourRecoveryCodeFragment;
                dmrA0a.A08(str);
                AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                return;
            case 139:
                fragment = ((C24225BcM) this.A00).A01.A00;
                AbstractC22353AkE.A1A(fragment);
                return;
            case 140:
                EndOfTheRoadNoBackupsFragment endOfTheRoadNoBackupsFragment = ((C24365Bec) this.A00).A01.A00;
                C26167CVp c26167CVp = endOfTheRoadNoBackupsFragment.A00;
                str4 = "viewData";
                if (c26167CVp != null) {
                    AbstractC22356AkH.A0T(c26167CVp.A07).A08("RESTORE_END_OF_ROAD_NO_BACKUPS_SKIP_BUTTON_CLICK");
                    C26167CVp c26167CVp2 = endOfTheRoadNoBackupsFragment.A00;
                    if (c26167CVp2 != null) {
                        AbstractC22356AkH.A0T(c26167CVp2.A07).A08("RESTORE_SKIP_CONFIRMATION_ALERT_SHOW");
                        endOfTheRoadNoBackupsFragment.A1m(C29690Dwj.A01(endOfTheRoadNoBackupsFragment, 17), C29690Dwj.A01(endOfTheRoadNoBackupsFragment, 18), 2132022311, 2132022310, 2132022309, 2132022308);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 141:
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment3 = ((C24366Bed) this.A00).A01.A00;
                dmrA0a = AbstractC22353AkE.A0a(encryptedBackupsBaseFragment3);
                str = "RESTORE_AND_CREATE_BACKUP_UPSELL_NUX_BACK_CLICKED";
                encryptedBackupsBaseFragment = encryptedBackupsBaseFragment3;
                dmrA0a.A08(str);
                AbstractC22353AkE.A1A(encryptedBackupsBaseFragment);
                return;
            case 142:
                c62082rd = ((C24605BiU) this.A00).A04.A00;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 143:
                c62082rd = ((C24606BiV) this.A00).A04.A00;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 144:
                C6G c6g = ((C24607BiW) this.A00).A04.A00;
                C27129CpL c27129CpL = (C27129CpL) C273418w.A0D(c6g.A02);
                if (c6g.A00 != null) {
                    AbstractC93744aC.A0O(c27129CpL.A01).flowEndSuccess(c27129CpL.A00);
                    AbstractC22360AkL.A11(c6g);
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 145:
                Web2MobileOnboardingFragment web2MobileOnboardingFragment = ((C24227BcO) this.A00).A01.A00;
                AbstractC22359AkK.A1C(web2MobileOnboardingFragment);
                web2MobileOnboardingFragment.A1d().A07("WEB_TO_MOBILE_ONBOARDING_FLOW_INTRO_SCREEN_TAP_DISMISS_BUTTON");
                return;
            case 146:
                ?? r42 = ((C24229BcQ) this.A00).A01.A00;
                C26167CVp c26167CVp3 = r42.A00;
                if (c26167CVp3 != null) {
                    C27582Cy0 c27582Cy0 = (C27582Cy0) C273418w.A0D(c26167CVp3.A06);
                    UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c27582Cy0.A01);
                    long j = c27582Cy0.A00;
                    AbstractC22359AkK.A1R(userFlowLoggerA0O, "PUSH_NOTIFICATION", j);
                    AbstractC93744aC.A0O(c27582Cy0.A01).flowMarkPoint(j, "WEB_EOTR_RESET_CH_MOBILE_DISMISS");
                    AbstractC93744aC.A0O(c27582Cy0.A01).flowEndCancel(j, CancelReason.USER_CANCELLED);
                    c23333B4d = r42;
                    activity = c23333B4d.getActivity();
                    if (activity != null) {
                    }
                }
                str4 = "viewData";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 147:
                C23333B4d c23333B4d2 = ((C24813Blq) this.A00).A04.A00;
                C37601jo c37601joA0W = AbstractC22357AkI.A0W(c23333B4d2.A0E);
                if (c23333B4d2.A00 != null) {
                    int iA08 = C18N.A08(C37601jo.A00(c37601joA0W), 36605061371272651L);
                    if (iA08 == 1 || iA08 == 2) {
                        c23333B4d2.A0G.A00();
                    }
                    C23333B4d.A01(EnumC81693qi.A0Q, c23333B4d2);
                    c23333B4d = c23333B4d2;
                    activity = c23333B4d.getActivity();
                    if (activity != null) {
                    }
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 148:
                function0 = ((C24675Bjc) this.A00).A05;
                function0.invoke();
                return;
            case 149:
                C26892ClG c26892ClG = ((C25136Br3) this.A00).A05;
                boolean zA1Y = AbstractC22358AkJ.A1Y();
                B60 b60 = c26892ClG.A00;
                if (zA1Y) {
                    C4CP c4cp2 = b60.A07;
                    if (c4cp2 != null) {
                        c4cp2.AGS(AbstractC68893Dm.A00(b60.A06));
                        return;
                    }
                    return;
                }
                c4cp = b60.A07;
                if (c4cp == null) {
                    c4cp.CfX(C0RG.A00);
                    return;
                }
                return;
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return;
            case 151:
                function0 = ((C24730BkV) this.A00).A05;
                function0.invoke();
                return;
            case 153:
                HideContactNuxFragment hideContactNuxFragment = (HideContactNuxFragment) this.A00;
                C27486Cvv c27486Cvv = hideContactNuxFragment.A02;
                c4c1 = hideContactNuxFragment;
                if (c27486Cvv != null) {
                    if (hideContactNuxFragment.A01 != null) {
                        String str5 = ((User) hideContactNuxFragment.A09.getValue()).A17;
                        C24750yX.A0C(str5);
                        Integer num = hideContactNuxFragment.A06;
                        if (num == null) {
                            throw AnonymousClass001.A0O();
                        }
                        int iIntValue = num.intValue();
                        C2w4 c2w4 = hideContactNuxFragment.A00;
                        if (c2w4 == null) {
                            str4 = "msgrPresenceType";
                        } else {
                            String str6 = hideContactNuxFragment.A07;
                            if (str6 == null) {
                                str4 = "msgrHidingEntryPoint";
                            } else {
                                c27486Cvv.A01(c2w4, str5, str6, "cancel", iIntValue);
                                c4c1 = hideContactNuxFragment;
                            }
                        }
                    } else {
                        str4 = "fbUserSession";
                    }
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                c4c1.A0z();
                return;
            case 154:
                LowDiskSpaceBlockPageFragment lowDiskSpaceBlockPageFragment = ((C24238BcZ) this.A00).A01.A00;
                C273418w.A0H(((C26906ClV) C273418w.A0D(lowDiskSpaceBlockPageFragment.A02)).A00);
                lowDiskSpaceBlockPageFragment.A1e(null, null);
                return;
            case 155:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "thread_list_cancel_click");
                AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowEndSuccess(deletionFlowFragment.A01);
                c62082rd = deletionFlowFragment;
                AbstractC22353AkE.A1A(c62082rd);
                return;
            case 156:
                B4Q b4q = (B4Q) this.A00;
                int i5 = B4Q.A07;
                C0M4 c0m4 = b4q.A06.A00;
                AbstractC22355AkG.A0b(c0m4).flowMarkPoint(b4q.A00, "nux_cancel_click");
                AbstractC22355AkG.A0b(c0m4).flowEndSuccess(b4q.A00);
                B4Q.A01(b4q);
                return;
            case 157:
                C23378B5z c23378B5z = (C23378B5z) this.A00;
                str4 = "fbUserSession";
                if (c23378B5z.A00 != null) {
                    JewelDataProvider jewelDataProvider = c23378B5z.A01;
                    if (jewelDataProvider == null) {
                        str4 = "jewelDataProvider";
                    } else {
                        Long lValueOf = Long.valueOf(jewelDataProvider.A07());
                        C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(AbstractC122415pY.A01), "messenger_jewel_notification_event");
                        if (c62112rgA0A2.isSampled()) {
                            C122425pZ c122425pZ = new C122425pZ();
                            AbstractC22360AkL.A14(C2KN.A0F, c122425pZ);
                            C122435pa c122435paA0A = AbstractC22362AkN.A0A(c122425pZ, lValueOf);
                            C122445pb c122445pb = new C122445pb();
                            c122445pb.A01(EnumC81693qi.A0K, "type");
                            C122455pc c122455pc = new C122455pc();
                            c122455pc.A01(C2KS.A06, "type");
                            c122455pc.A02(c122435paA0A, "badging");
                            c122455pc.A02(c122445pb, "button");
                            c122455pc.A06("num_items", null);
                            c62112rgA0A2.A0C();
                            C62112rg.A01(c122425pZ, c122455pc, c62112rgA0A2);
                            c62112rgA0A2.Beo();
                        }
                        C4CP c4cp3 = c23378B5z.A02;
                        if (c4cp3 == null || (context = c23378B5z.getContext()) == null) {
                            return;
                        }
                        FbUserSession fbUserSession2 = c23378B5z.A00;
                        if (fbUserSession2 != null) {
                            c4cp3.CfZ(AbstractC26426CdH.A00(context, fbUserSession2), EnumC680738j.JEWEL);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 158:
                ((AbstractC25831CFz) this.A00).Bqr();
                return;
            case 159:
                ((FbFragmentActivity) this.A00).finish();
                return;
            case 160:
                interfaceC875145mA00 = AbstractC44921yC.A00(((C25047Bpc) this.A00).A01.A01);
                str2 = B4K.__redex_internal_original_name;
                interfaceC875145mA00.Coh(str2);
                return;
            case 161:
                B53 b53 = (B53) this.A00;
                if (B53.A04(b53)) {
                    return;
                }
                B53.A02(b53);
                return;
            case 163:
                ((Fragment) this.A00).getParentFragmentManager().A0v();
                return;
            case 164:
                B4P.A01((B4P) this.A00);
                return;
            case 165:
                C26924Cln c26924Cln = ((C24612Bib) this.A00).A02;
                boolean zA1Y2 = AbstractC22358AkJ.A1Y();
                C23376B5x c23376B5x = c26924Cln.A00;
                if (zA1Y2) {
                    C4CP c4cp4 = c23376B5x.A03;
                    if (c4cp4 != null) {
                        CKX ckx = c23376B5x.A02;
                        if (ckx != null) {
                            c4cp4.AGS(AbstractC68893Dm.A00(ckx));
                            return;
                        }
                        str4 = "folderEntryPointSource";
                        C24750yX.A0O(str4);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                c4cp = c23376B5x.A03;
                if (c4cp == null) {
                }
                break;
            case 166:
                C23376B5x c23376B5x2 = ((C24612Bib) this.A00).A02.A00;
                Context context2 = c23376B5x2.getContext();
                if (context2 != null) {
                    CKX ckx2 = c23376B5x2.A02;
                    if (ckx2 != null) {
                        if (ckx2 != CKX.A0G) {
                            FbUserSession fbUserSession3 = c23376B5x2.A00;
                            if (fbUserSession3 != null) {
                                C3E1.A00(context2, AbstractC22352AkD.A09(c23376B5x2), fbUserSession3);
                                return;
                            }
                            str4 = "fbUserSession";
                            C24750yX.A0O(str4);
                            throw C0RU.createAndThrow();
                        }
                        return;
                    }
                    str4 = "folderEntryPointSource";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                return;
            case 167:
                MemoriesNuxFragment.A06((MemoriesNuxFragment) this.A00);
                return;
            case 168:
                ((AbstractC25831CFz) this.A00).A1b();
                return;
            case 169:
                interfaceC875145mA0J = AbstractC22356AkH.A0J((Fragment) this.A00);
                if (interfaceC875145mA0J.Baj()) {
                    str3 = "end_to_end_chats_fragment";
                    interfaceC875145mA0J.Coh(str3);
                    return;
                }
                return;
        }
    }
}
