package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.accessibility.settingsurface.ColorFilterSettingActivity;
import com.facebook.messaging.accessibility.settingsurface.motionreduction.MotionReductionSettingActivity;
import com.facebook.messaging.advancedcrypto.plugins.core.privacysettings.readreceiptcontrol.PrivacySettingsReadReceiptControlRow;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.avatar.avatarprofile.p024ui.ChangeProfilePictureBottomMenuFragment;
import com.facebook.messaging.avatar.socialstickers.p026ui.settings.AvatarUsabilitySettingActivity;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.CommunityIntroCardUnpinBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chathostinviteentrypoint.ChatHostInviteEntryPointImplementation;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.encryptedbackups.minos.plugins.verifykeysinchat.privacysetting.VerifyKeysInChatPrivacySettingRow;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsHsmPinDisabledFragment;
import com.facebook.messaging.friending.bottomsheet.SuggestedConnectionsExplainerBottomSheetFragment;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.messaging.friending.seemore.bottomsheet.FriendRequestOptionsBottomSheetFragment;
import com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment;
import com.facebook.messaging.friending.story.MontagePYMKContextMenuFragment;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.invites.plugins.mesettings.InviteFriendSetting;
import com.facebook.messaging.invites.settingsurface.InviteFriendSettingActivity;
import com.facebook.messaging.magicwords.creation.longclick.MagicWordsLongClickBottomSheet;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.messengerprefs.advancedcrypto.securityalerts.SecurityAlertsActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.msys.thread.pins.bottomsheet.PinnedMessagesLongClickBottomSheet;
import com.facebook.messaging.presence.settings.activestatus.pausedialog.ActiveStatusPauseBottomSheetDialog;
import com.facebook.messaging.privacy.plugins.core.mesetting.PrivacyShortcutsSetting;
import com.facebook.messaging.professionalmode.businesstools.upsell.ProModeBusinessToolsUpsellBottomSheet;
import com.facebook.messaging.protectipaddress.plugins.core.privacysettings.PrivacySettingsIpAddressProtectionRow;
import com.facebook.messaging.publicchats.prompts.PromptResponsesThreeDotMenusBottomSheetFragment;
import com.facebook.messaging.publicchats.prompts.PromptUnsendResponseBottomSheetFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveCardOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveGridOverflowMenuFragment;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapAudienceListOverflowMenuFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DRS implements UBW {

    /* renamed from: $t */
    public final int f1292$t;
    public final Object A00;

    public DRS(Object obj, int i) {
        this.f1292$t = i;
        this.A00 = obj;
    }

    public static DRS A00(Object obj, int i) {
        return new DRS(obj, i);
    }

    public static Object A01(DRS drs, Object obj) {
        C24750yX.A0G(obj, 0);
        return drs.A00;
    }

    public static void A02(C1083656w c1083656w, Object obj, int i) {
        c1083656w.A04 = new DRS(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:1485:0x10c5  */
    /* JADX WARN: Removed duplicated region for block: B:1488:0x10dc  */
    /* JADX WARN: Removed duplicated region for block: B:1761:0x19be A[PHI: r0 r1
      0x19be: PHI (r0v95 ??) = (r0v94 ??), (r0v96 ??) binds: [B:1758:0x19a9, B:1760:0x19bc] A[DONT_GENERATE, DONT_INLINE]
      0x19be: PHI (r1v40 X.UBW) = (r1v39 X.UBW), (r1v41 X.UBW) binds: [B:1758:0x19a9, B:1760:0x19bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1774:0x1a3b  */
    /* JADX WARN: Removed duplicated region for block: B:1778:0x1a44  */
    /* JADX WARN: Removed duplicated region for block: B:1868:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:972:0x00c3  */
    /* JADX WARN: Type inference failed for: r0v104, types: [com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.CommunityIntroCardUnpinBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r0v106, types: [com.facebook.messaging.communitymessaging.plugins.adminonboarding.adminsuggestedactions.CommunityIntroCardUnpinBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r0v239, types: [androidx.fragment.app.Fragment, com.facebook.messaging.friending.seemore.bottomsheet.FriendRequestOptionsBottomSheetFragment] */
    /* JADX WARN: Type inference failed for: r0v241, types: [androidx.fragment.app.Fragment, com.facebook.messaging.friending.seemore.bottomsheet.FriendRequestOptionsBottomSheetFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v243, types: [androidx.fragment.app.Fragment, com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v245, types: [androidx.fragment.app.Fragment, com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r0v336, types: [X.09Z, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v348, types: [com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveCardOverflowMenuFragment] */
    /* JADX WARN: Type inference failed for: r0v350, types: [com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveCardOverflowMenuFragment] */
    /* JADX WARN: Type inference failed for: r0v352, types: [com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveGridOverflowMenuFragment] */
    /* JADX WARN: Type inference failed for: r0v354, types: [com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveGridOverflowMenuFragment] */
    /* JADX WARN: Type inference failed for: r0v695, types: [androidx.fragment.app.Fragment, com.facebook.messaging.magicwords.creation.longclick.MagicWordsLongClickBottomSheet] */
    /* JADX WARN: Type inference failed for: r0v791, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v799, types: [androidx.fragment.app.Fragment, com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v800, types: [X.09Z] */
    /* JADX WARN: Type inference failed for: r0v804, types: [androidx.fragment.app.Fragment, com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment] */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v920 */
    /* JADX WARN: Type inference failed for: r0v921 */
    /* JADX WARN: Type inference failed for: r0v922 */
    /* JADX WARN: Type inference failed for: r0v923 */
    /* JADX WARN: Type inference failed for: r0v924 */
    /* JADX WARN: Type inference failed for: r0v925 */
    /* JADX WARN: Type inference failed for: r0v94, types: [com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment] */
    /* JADX WARN: Type inference failed for: r0v95 */
    /* JADX WARN: Type inference failed for: r0v96 */
    /* JADX WARN: Type inference failed for: r4v72, types: [X.C6Y] */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        C27742D2d c27742D2d;
        Integer num;
        ?? r0;
        UBW ubw;
        String str;
        View view2;
        String str2;
        C56332fO c56332fOA08;
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        String strA05;
        Object value;
        C22456Alw c22456Alw;
        String str3;
        String str4;
        C26939Cm2 c26939Cm2;
        Object value2;
        String str5;
        B10 b10;
        Map map;
        C67 c67;
        PointEditor pointEditorAddPointData;
        UserFlowLogger userFlowLoggerA0O;
        long j;
        String str6;
        C35143GlI c35143GlI;
        String str7;
        ThreadKey threadKey;
        Context contextRequireContext;
        C34678GdW c34678GdW;
        int i;
        String str8;
        CYZ cyz;
        Function1 function1;
        switch (this.f1292$t) {
            case 0:
                Context context = ((C41681s6) this.A00).A0C;
                AbstractC10200Or.A09(context, C18N.A0E(context, ColorFilterSettingActivity.class));
                return;
            case 1:
                Context context2 = ((C41681s6) this.A00).A0C;
                AbstractC10200Or.A09(context2, C18N.A0E(context2, MotionReductionSettingActivity.class));
                return;
            case 2:
                C24750yX.A0G(view, 0);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    String str9 = ((PrivacySettingsReadReceiptControlRow) this.A00).A02;
                    C24750yX.A0G(str9, 0);
                    C6Y c6y = new C6Y();
                    AbstractC22361AkM.A13(c6y, str9);
                    AbstractC22352AkD.A17(c6y, interfaceC875145mA00, "read_receipt_control_fragment");
                    return;
                }
                return;
            case 3:
                C6E c6e = (C6E) this.A00;
                C139796gU c139796gU = (C139796gU) c6e.A01.A00.get();
                AbstractC22360AkL.A1K(C273418w.A0A(c139796gU.A00), (C29071Hm) AbstractC29061Hl.A06(C273418w.A05(c139796gU.A01), 131496), "xma_hummingbird", !((C139796gU) r0.get()).A00());
                c6e.A1d();
                return;
            case 4:
                ((C24457Bg6) this.A00).A02.invoke();
                return;
            case 5:
                C0C c0c = (C0C) ((C24319Bds) this.A00).A01;
                AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                String str10 = null;
                if (aiBotCreationViewModel == null || (c0wc = aiBotCreationViewModel.A0G) == null || (c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc)) == null) {
                    str2 = null;
                    if (aiBotCreationViewModel != null) {
                    }
                    c56332fOA08 = AbstractC27651CzM.A08(c0c);
                    if (C0JZ.A00(c56332fOA08)) {
                        c56332fOA08.A0B("persona_id", AbstractC22361AkM.A0k(c56332fOA08, "setting_main_screen_ai_comments_clicked", str2));
                        c56332fOA08.A0C("session_id", str10);
                        c56332fOA08.Beo();
                    }
                    if (c0c.A0B == null) {
                        InterfaceC875145m interfaceC875145m = c0c.A04;
                        C24750yX.A0G(interfaceC875145m, 0);
                        AbstractC22352AkD.A18(new B3n(), interfaceC875145m, B3n.__redex_internal_original_name);
                        return;
                    }
                    return;
                }
                str2 = c22456AlwA0Y.A0G;
                str10 = aiBotCreationViewModel.A0B;
                c56332fOA08 = AbstractC27651CzM.A08(c0c);
                if (C0JZ.A00(c56332fOA08)) {
                }
                if (c0c.A0B == null) {
                }
                break;
            case 6:
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                AbstractC27651CzM abstractC27651CzM = c25239Bsr.A0A;
                C22456Alw c22456Alw2 = c25239Bsr.A06;
                String str11 = c22456Alw2 != null ? c22456Alw2.A0G : null;
                if (str11 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str12 = c22456Alw2.A0I;
                if (str12 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C0C c0c2 = (C0C) abstractC27651CzM;
                C56332fO c56332fOA082 = AbstractC27651CzM.A08(c0c2);
                if (C0JZ.A00(c56332fOA082)) {
                    AbstractC22352AkD.A1B(c56332fOA082, "settings_main_screen_content_clicked");
                    AbstractC22356AkH.A18(c56332fOA082, AbstractC18180ln.A0g(str11));
                }
                if (c0c2.A0B != null) {
                    InterfaceC875145m interfaceC875145m2 = c0c2.A04;
                    C24750yX.A0G(interfaceC875145m2, 0);
                    C23354B5a c23354B5a = new C23354B5a();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("persona_id", str11);
                    bundleA0G.putString("profile_fbid", str12);
                    c23354B5a.setArguments(bundleA0G);
                    AbstractC22352AkD.A18(c23354B5a, interfaceC875145m2, "UgcContentManagementFragment");
                    return;
                }
                return;
            case 7:
                C25239Bsr c25239Bsr2 = (C25239Bsr) this.A00;
                int[] iArr2 = C25239Bsr.A0O;
                C0C c0c3 = (C0C) c25239Bsr2.A0A;
                if (c0c3.A0B != null) {
                    InterfaceC875145m interfaceC875145m3 = c0c3.A04;
                    C2ON c2on = c0c3.A02;
                    C24750yX.A0G(interfaceC875145m3, 1);
                    B5D b5d = new B5D();
                    Bundle bundleA0G2 = C18N.A0G();
                    if (c2on != null) {
                        bundleA0G2.putSerializable("UgcKnowledgeSelectionFragment.entry_point", c2on);
                    }
                    b5d.setArguments(bundleA0G2);
                    AbstractC22352AkD.A18(b5d, interfaceC875145m3, B5D.__redex_internal_original_name);
                    return;
                }
                return;
            case 8:
                C25239Bsr c25239Bsr3 = (C25239Bsr) this.A00;
                int[] iArr3 = C25239Bsr.A0O;
                C0C c0c4 = (C0C) c25239Bsr3.A0A;
                if (c0c4.A0B != null) {
                    InterfaceC875145m interfaceC875145m4 = c0c4.A04;
                    C2ON c2on2 = c0c4.A02;
                    C24750yX.A0G(interfaceC875145m4, 1);
                    B5T b5t = new B5T();
                    Bundle bundleA0G3 = C18N.A0G();
                    if (c2on2 != null) {
                        bundleA0G3.putSerializable("UgcConversationSelectionFragment.entry_point", c2on2);
                    }
                    bundleA0G3.putBoolean("UgcConversationSelectionFragment.should_focus_cursor", false);
                    b5t.setArguments(bundleA0G3);
                    AbstractC22352AkD.A18(b5t, interfaceC875145m4, B5T.__redex_internal_original_name);
                    return;
                }
                return;
            case 9:
                C25239Bsr c25239Bsr4 = (C25239Bsr) this.A00;
                int[] iArr4 = C25239Bsr.A0O;
                C0C c0c5 = (C0C) c25239Bsr4.A0A;
                if (c0c5.A0B != null) {
                    InterfaceC875145m interfaceC875145m5 = c0c5.A04;
                    C2ON c2on3 = c0c5.A02;
                    C24750yX.A0G(interfaceC875145m5, 1);
                    B5C b5c = new B5C();
                    Bundle bundleA0G4 = C18N.A0G();
                    if (c2on3 != null) {
                        bundleA0G4.putSerializable("UgcCapabilitiesSelectionFragment.entry_point", c2on3);
                    }
                    b5c.setArguments(bundleA0G4);
                    AbstractC22352AkD.A18(b5c, interfaceC875145m5, B5C.__redex_internal_original_name);
                    return;
                }
                return;
            case 10:
                C0C c0c6 = (C0C) ((AbstractC27651CzM) this.A00);
                EnumC25885CIf enumC25885CIf = c0c6.A09;
                EnumC25885CIf enumC25885CIf2 = EnumC25885CIf.A02;
                DA3 da3A0X = AbstractC22358AkJ.A0X(c0c6.A06);
                AiBotCreationViewModel aiBotCreationViewModel2 = c0c6.A0A;
                if (enumC25885CIf == enumC25885CIf2) {
                    String str13 = aiBotCreationViewModel2 != null ? aiBotCreationViewModel2.A0B : null;
                    C2ON c2on4 = c0c6.A02;
                    String strA01 = C0C.A01(c0c6);
                    strA05 = aiBotCreationViewModel2 != null ? AiBotCreationViewModel.A05(aiBotCreationViewModel2) : null;
                    C62112rg c62112rgA02 = DA3.A02(da3A0X);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22361AkM.A16(c2on4, c62112rgA02, "edit_ai_details_advanced_settings_clicked", str13);
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(strA05));
                        AbstractC22363AkO.A1G(c62112rgA02, "flow_type", strA01);
                    }
                } else {
                    strA05 = aiBotCreationViewModel2 != null ? AiBotCreationViewModel.A05(aiBotCreationViewModel2) : null;
                    C56332fO c56332fOA01 = DA3.A01(da3A0X);
                    if (C0JZ.A00(c56332fOA01)) {
                        AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_advanced_settings_clicked", strA05));
                    }
                }
                if (c0c6.A0B != null) {
                    InterfaceC875145m interfaceC875145m6 = c0c6.A04;
                    EnumC25885CIf enumC25885CIf3 = EnumC25885CIf.A03;
                    boolean zA1W = C18O.A1W(enumC25885CIf, enumC25885CIf3);
                    C24750yX.A0G(interfaceC875145m6, 0);
                    if (zA1W) {
                        enumC25885CIf2 = enumC25885CIf3;
                    }
                    B5L b5l = new B5L();
                    Bundle bundleA0G5 = C18N.A0G();
                    bundleA0G5.putSerializable("UgcEnhancedCreationAdvancedSettingsFragment.creation_mode", enumC25885CIf2);
                    b5l.setArguments(bundleA0G5);
                    AbstractC22352AkD.A18(b5l, interfaceC875145m6, B5L.__redex_internal_original_name);
                    return;
                }
                return;
            case 11:
                ((AbstractC27651CzM) this.A00).A09();
                return;
            case 12:
                C25239Bsr c25239Bsr5 = (C25239Bsr) this.A00;
                int[] iArr5 = C25239Bsr.A0O;
                AiBotCreationViewModel aiBotCreationViewModel3 = ((C0C) c25239Bsr5.A0A).A0A;
                if (aiBotCreationViewModel3 != null) {
                    C0WC c0wc2 = aiBotCreationViewModel3.A0G;
                    do {
                        value = c0wc2.getValue();
                        c22456Alw = (C22456Alw) value;
                    } while (!c0wc2.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -1073741825, 1, false, false, false, false, false, false, !c22456Alw.A0R) : null));
                    return;
                }
                return;
            case 13:
            case 54:
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 59:
            case 62:
            case 92:
            case 93:
            case 94:
            case 95:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 14:
                ((C24101BaM) this.A00).A01.invoke();
                return;
            case 15:
                ((C24579Bi4) this.A00).A03.invoke();
                return;
            case 16:
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                boolean z = memuSettingFragment.A03;
                C0K4 c0k4 = memuSettingFragment.A08;
                C27799D4w c27799D4w = (C27799D4w) c0k4.getValue();
                C0K4 c0k42 = memuSettingFragment.A09;
                String str14 = ((C23098Ax4) c0k42.getValue()).A03;
                String str15 = memuSettingFragment.A02;
                if (!z) {
                    C24750yX.A0G(str14, 0);
                    C27799D4w.A00(EnumC40075Izp.A09, c27799D4w, str14, str15);
                    MemuSettingFragment.A01(memuSettingFragment, false);
                    return;
                }
                C24750yX.A0G(str14, 0);
                C27799D4w.A00(EnumC40075Izp.A08, c27799D4w, str14, str15);
                C27799D4w c27799D4w2 = (C27799D4w) c0k4.getValue();
                memuSettingFragment.A07.getValue();
                String str16 = ((C23098Ax4) c0k42.getValue()).A03;
                C24750yX.A0G(str16, 1);
                C27799D4w.A00(EnumC40075Izp.A06, c27799D4w2, str16, null);
                C23098Ax4 c23098Ax4 = (C23098Ax4) c0k42.getValue();
                C23098Ax4.A00(c23098Ax4, null, U5H.A01, true, false);
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22436Ala(c23098Ax4, null, 31), ViewModelKt.getViewModelScope(c23098Ax4), 2);
                return;
            case 17:
                MemuSettingFragment memuSettingFragment2 = (MemuSettingFragment) this.A00;
                if (memuSettingFragment2.A04) {
                    AbstractC272018e.A05(68401);
                    C23061AwO c23061AwOA01 = C23061AwO.A01(memuSettingFragment2);
                    c23061AwOA01.A0B(DC4.A00, 2132018342);
                    DDF.A04(c23061AwOA01, memuSettingFragment2, 18, 2132025619);
                    c23061AwOA01.A0M(2132025621);
                    c23061AwOA01.A05(2132025620);
                    AbstractC22355AkG.A17(c23061AwOA01);
                    return;
                }
                C27799D4w c27799D4w3 = (C27799D4w) memuSettingFragment2.A08.getValue();
                memuSettingFragment2.A07.getValue();
                String str17 = memuSettingFragment2.A01;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27799D4w3.A01), "gen_ai_ify_fb_events");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A5q(CNI.A02, "event");
                    AbstractC22352AkD.A1E(c62112rgA0A, C18O.A0x("ify_media_id", str17));
                    c62112rgA0A.Beo();
                }
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(memuSettingFragment2.A09);
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22438Alc(viewModelA0J, null, 5, true), ViewModelKt.getViewModelScope(viewModelA0J), 2);
                return;
            case 18:
                MemuSettingFragment memuSettingFragment3 = (MemuSettingFragment) this.A00;
                C27799D4w c27799D4w4 = (C27799D4w) memuSettingFragment3.A08.getValue();
                memuSettingFragment3.A07.getValue();
                String str18 = ((C23098Ax4) memuSettingFragment3.A09.getValue()).A03;
                C24750yX.A0G(str18, 1);
                C27799D4w.A00(EnumC40075Izp.A0e, c27799D4w4, str18, null);
                MemuSettingFragment.A01(memuSettingFragment3, true);
                return;
            case 19:
                InterfaceC875145m interfaceC875145m7 = ((MemuSettingFragment) this.A00).A00;
                if (interfaceC875145m7 != null) {
                    C29785DyS c29785DyS = C29785DyS.A00;
                    if (interfaceC875145m7.Baj()) {
                        c29785DyS.invoke(interfaceC875145m7);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                C25720C6r c25720C6r = (C25720C6r) this.A00;
                AbstractC22357AkI.A0Q(c25720C6r.A04).A0G(String.valueOf(c25720C6r.A00), !c25720C6r.A03);
                c25720C6r.A03 = !c25720C6r.A03;
                c25720C6r.A1d();
                C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c25720C6r.A05);
                if (c25720C6r.A01 != null) {
                    c27574Cxs.A01(c25720C6r.A03, String.valueOf(c25720C6r.A00));
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 21:
                AbstractC165617oR.A1Z(((C24468BgH) this.A00).A03, !r0.A04);
                return;
            case 22:
                ((C24804Blh) this.A00).A06.invoke();
                return;
            case 23:
                ((C24804Blh) this.A00).A03.invoke();
                return;
            case 24:
                ((C24804Blh) this.A00).A04.invoke();
                return;
            case 25:
                AbstractC165617oR.A1Z(((C24754Bkt) this.A00).A07, !r0.A08);
                return;
            case 26:
                ChangeProfilePictureBottomMenuFragment changeProfilePictureBottomMenuFragment = (ChangeProfilePictureBottomMenuFragment) A01(this, view);
                CHG chg = MigBottomSheetDialogFragment.A00;
                UBW ubw2 = changeProfilePictureBottomMenuFragment.A01;
                if (ubw2 != null) {
                    ubw2.onClick(view);
                }
                c27742D2d = (C27742D2d) changeProfilePictureBottomMenuFragment.A03.getValue();
                num = C0RG.A00;
                r0 = changeProfilePictureBottomMenuFragment;
                C273418w.A0C(c27742D2d.A00).endAllInstancesOfMarker(744822533, (short) 105);
                C273418w.A0C(c27742D2d.A00).markerStart(744822533);
                C273418w.A0C(c27742D2d.A00).markerAnnotate(744822533, Property.SYMBOL_Z_ORDER_SOURCE, num.intValue() == 0 ? "gallery" : "camera");
                r0.A0z();
                return;
            case 27:
                ChangeProfilePictureBottomMenuFragment changeProfilePictureBottomMenuFragment2 = (ChangeProfilePictureBottomMenuFragment) A01(this, view);
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                UBW ubw3 = changeProfilePictureBottomMenuFragment2.A00;
                if (ubw3 != null) {
                    ubw3.onClick(view);
                }
                c27742D2d = (C27742D2d) changeProfilePictureBottomMenuFragment2.A03.getValue();
                num = C0RG.A01;
                r0 = changeProfilePictureBottomMenuFragment2;
                C273418w.A0C(c27742D2d.A00).endAllInstancesOfMarker(744822533, (short) 105);
                C273418w.A0C(c27742D2d.A00).markerStart(744822533);
                C273418w.A0C(c27742D2d.A00).markerAnnotate(744822533, Property.SYMBOL_Z_ORDER_SOURCE, num.intValue() == 0 ? "gallery" : "camera");
                r0.A0z();
                return;
            case 28:
                C27102Cot c27102Cot = ((C24755Bku) this.A00).A04;
                C6T c6t = c27102Cot.A01;
                C41961JsW c41961JsW = (C41961JsW) c6t.A06.getValue();
                Context contextA00 = C41681s6.A00(c27102Cot.A00);
                JU8 ju8 = new JU8();
                ju8.A04 = "edit_button";
                ju8.A07 = ECE.A00(599);
                ju8.A03 = "editor";
                c41961JsW.A03(contextA00, new JYF(ju8));
                CVE cve = c6t.A03;
                if (cve != null) {
                    cve.A05 = true;
                    return;
                }
                return;
            case 29:
                C6T c6t2 = ((C24755Bku) this.A00).A04.A01;
                Context contextRequireContext2 = c6t2.requireContext();
                EnumC25912CJk enumC25912CJk = EnumC25912CJk.A05;
                Intent intentA0E = C18N.A0E(contextRequireContext2, AvatarUsabilitySettingActivity.class);
                intentA0E.putExtra("extra_entry_point", enumC25912CJk);
                AbstractC10200Or.A09(c6t2.requireContext(), intentA0E);
                return;
            case 30:
                C6T c6t3 = ((C24755Bku) this.A00).A04.A01;
                C6XW c6xw = (C6XW) c6t3.A09.getValue();
                FbUserSession fbUserSession = c6t3.A00;
                str3 = "fbUserSession";
                if (fbUserSession != null) {
                    C6XW c6xw2 = (C6XW) c6t3.A09.getValue();
                    if (c6t3.A00 != null) {
                        C64B c64bA00 = C6XW.A00(c6xw2);
                        C6XW.A00(c6xw).A03(fbUserSession, C5U1.A0N, !c64bA00.A05(r1, r2));
                        c6t3.A1d();
                        return;
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 31:
                C6T c6t4 = ((C24755Bku) this.A00).A04.A01;
                C6XW c6xw3 = (C6XW) c6t4.A09.getValue();
                FbUserSession fbUserSession2 = c6t4.A00;
                if (fbUserSession2 != null) {
                    C6XW.A00(c6xw3).A03(fbUserSession2, C5U1.A0M, !((C6XW) c6t4.A09.getValue()).A03());
                    c6t4.A1d();
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 32:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22359AkK.A0M(), "updateState:BlockMemberOptionsLayout.handleDeleteRecentMessagesOptionToggle");
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C41681s6 c41681s62 = (C41681s6) this.A00;
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22359AkK.A0N(), "updateState:BlockMemberOptionsLayout.handleRemoveActivityOptionToggle");
                    return;
                }
                return;
            case 34:
                C41681s6 c41681s63 = (C41681s6) this.A00;
                if (c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22352AkD.A0U(C18N.A1Z(), 2), "updateState:RemoveMemberOptionsLayout.handleDeleteRecentMessagesOptionToggle");
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C41681s6 c41681s64 = (C41681s6) this.A00;
                if (c41681s64.A02 != null) {
                    c41681s64.A0S(AbstractC22359AkK.A0M(), "updateState:RemoveMemberOptionsLayout.handleRemoveActivityOptionToggle");
                    return;
                }
                return;
            case 36:
                C41681s6 c41681s65 = (C41681s6) this.A00;
                if (c41681s65.A02 != null) {
                    c41681s65.A0S(AbstractC22359AkK.A0N(), "updateState:RemoveMemberOptionsLayout.handleBlockOptionToggle");
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C25144BrB c25144BrB = (C25144BrB) this.A00;
                C26784CjV c26784CjV = c25144BrB.A02;
                boolean z2 = !c25144BrB.A0K;
                DAX dax = (DAX) C272118f.A01(83060);
                C23336B4g c23336B4g = c26784CjV.A00;
                str4 = "fbUserSession";
                if (C23336B4g.A08(c23336B4g)) {
                    ChannelCreationViewState channelCreationViewStateA00 = C27807D5h.A00(c23336B4g);
                    if (c23336B4g.A00 != null) {
                        Long l = channelCreationViewStateA00.A04;
                        dax.A0B(l != null ? l.toString() : null, channelCreationViewStateA00.A09, channelCreationViewStateA00.A0C, "chat_creation_sheet", z2);
                        C23336B4g.A01(c23336B4g).A06(z2);
                        return;
                    }
                } else if (c23336B4g.A00 != null) {
                    C23128Axf c23128Axf = c23336B4g.A03;
                    str4 = "channelCreationViewModel";
                    if (c23128Axf != null) {
                        dax.A0B(AbstractC22358AkJ.A0z(c23128Axf.A08), c23128Axf.A0A, c23128Axf.A0C, "chat_creation_sheet", z2);
                        C23128Axf c23128Axf2 = c23336B4g.A03;
                        if (c23128Axf2 != null) {
                            AbstractC22357AkI.A0G(c23128Axf2.A06).A00(c23128Axf2.A04, z2 ? MessengerApprovalMode.A03 : MessengerApprovalMode.A04);
                            return;
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C23337B4h c23337B4h = ((C27437Cv5) this.A00).A00;
                int i2 = C23337B4h.A0i;
                ThreadSummary threadSummary = c23337B4h.A06;
                if (threadSummary == null) {
                    threadSummary = null;
                }
                Context contextRequireContext3 = c23337B4h.requireContext();
                if (threadSummary != null) {
                    AbstractC272018e.A05(148030);
                    CallerContext callerContextA0B = CallerContext.A0B(C23337B4h.__redex_internal_original_name);
                    C0X0 childFragmentManager = c23337B4h.getChildFragmentManager();
                    FbUserSession fbUserSession3 = c23337B4h.A00;
                    if (fbUserSession3 != null) {
                        new GBT(contextRequireContext3, childFragmentManager, fbUserSession3, callerContextA0B).A00(threadSummary, new GnV(c23337B4h, 0), null);
                        return;
                    }
                    str4 = "fbUserSession";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                CommunityEditingProfileFragment communityEditingProfileFragment = (CommunityEditingProfileFragment) this.A00;
                D4P d4p = communityEditingProfileFragment.A02;
                if (d4p != null) {
                    Community community = communityEditingProfileFragment.A03;
                    str5 = "community";
                    if (community != null) {
                        long jA0B = AbstractC22357AkI.A0B(community);
                        Community community2 = communityEditingProfileFragment.A03;
                        if (community2 != null) {
                            d4p.A02("reset_picture", jA0B, AbstractC22358AkJ.A09(community2), AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A)), false);
                            if (communityEditingProfileFragment.A06 == null) {
                                str3 = "alertDialogBuilderFactory";
                            } else {
                                Context contextRequireContext4 = communityEditingProfileFragment.requireContext();
                                MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
                                if (migColorScheme != null) {
                                    C23061AwO c23061AwO = new C23061AwO(contextRequireContext4, migColorScheme);
                                    c23061AwO.A0M(2132020514);
                                    c23061AwO.A05(2132020513);
                                    c23061AwO.A09(new DDF(communityEditingProfileFragment, 35));
                                    c23061AwO.A08(new DDF(communityEditingProfileFragment, 36));
                                    c23061AwO.A03();
                                    return;
                                }
                                str5 = "colorScheme";
                            }
                        }
                    }
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                str3 = "communityProfileLogger";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = (ChangeCommunityProfilePictureBottomMenuFragment) A01(this, view);
                ubw = changeCommunityProfilePictureBottomMenuFragment.A01;
                r0 = changeCommunityProfilePictureBottomMenuFragment;
                if (ubw != null) {
                    ubw.onClick(view);
                }
                r0.A0z();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                r0 = (ChangeCommunityProfilePictureBottomMenuFragment) A01(this, view);
                String[] strArr = ChangeCommunityProfilePictureBottomMenuFragment.A09;
                ubw = r0.A08;
                ubw.onClick(view);
                r0.A0z();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment2 = (ChangeCommunityProfilePictureBottomMenuFragment) A01(this, view);
                ubw = changeCommunityProfilePictureBottomMenuFragment2.A00;
                r0 = changeCommunityProfilePictureBottomMenuFragment2;
                if (ubw != null) {
                }
                r0.A0z();
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C6F3 c6f3 = new C6F3();
                ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment3 = (ChangeCommunityProfilePictureBottomMenuFragment) this.A00;
                c6f3.A03 = changeCommunityProfilePictureBottomMenuFragment3.getString(2132026124);
                c6f3.A00(changeCommunityProfilePictureBottomMenuFragment3.getString(2132026123));
                c6f3.A00 = AbstractC22354AkF.A0s();
                c6f3.A05 = false;
                RequestPermissionsConfig requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
                C51p c51pA0p = AbstractC22359AkK.A0p();
                String[] strArr2 = ChangeCommunityProfilePictureBottomMenuFragment.A09;
                changeCommunityProfilePictureBottomMenuFragment3.A03 = c51pA0p;
                if (c51pA0p == null) {
                    str4 = "permissionsManagerProvider";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                C51q c51qA00 = c51pA0p.A00(changeCommunityProfilePictureBottomMenuFragment3.requireContext());
                changeCommunityProfilePictureBottomMenuFragment3.A02 = c51qA00;
                c51qA00.AHe(requestPermissionsConfig, new M0l(changeCommunityProfilePictureBottomMenuFragment3, 1), ChangeCommunityProfilePictureBottomMenuFragment.A09);
                return;
            case 44:
                AbstractC165617oR.A1Z(((C24590BiF) this.A00).A03, !r0.A05);
                return;
            case 45:
                r0 = (CommunityIntroCardUnpinBottomSheetDialogFragment) this.A00;
                C27275Crn c27275Crn = r0.A00;
                if (c27275Crn != null) {
                    c27275Crn.A02.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_unpin_for_you_tap", null, null, null));
                    c27275Crn.A01.A01();
                    C24669BjW c24669BjW = c27275Crn.A03;
                    c24669BjW.A05.invoke(c24669BjW.A02.A02, C18N.A0g());
                }
                r0.A0z();
                return;
            case 46:
                r0 = (CommunityIntroCardUnpinBottomSheetDialogFragment) this.A00;
                C27275Crn c27275Crn2 = r0.A00;
                if (c27275Crn2 != null) {
                    C22724AqU c22724AqU = c27275Crn2.A02;
                    c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "channel_list", "community_intro_card_unpin_for_everyone_tap", null, null, null));
                    C24669BjW c24669BjW2 = c27275Crn2.A03;
                    C2JG c2jg = c27275Crn2.A01;
                    C2H4 c2h4 = c27275Crn2.A00;
                    Context contextA09 = AbstractC22353AkE.A09(c2h4);
                    String strA08 = AbstractC480029j.A08(c2h4, 2132020402);
                    String strA082 = AbstractC480029j.A08(c2h4, 2132020401);
                    String strA083 = AbstractC480029j.A08(c2h4, 2132020398);
                    String strA084 = AbstractC480029j.A08(c2h4, 2132020399);
                    C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(contextA09);
                    c23061AwOA0b.A0P(strA08);
                    c23061AwOA0b.A0J(strA082);
                    c23061AwOA0b.A04();
                    c23061AwOA0b.A0G(new DBX(0, c22724AqU, c2jg, c24669BjW2), strA083);
                    DDF.A00(c23061AwOA0b, strA084, c22724AqU, 42);
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0b.A0L();
                    dialogInterfaceC37358HogA0L.setOnShowListener(new DDM(2, c22724AqU, dialogInterfaceC37358HogA0L, c24669BjW2));
                    dialogInterfaceC37358HogA0L.show();
                }
                r0.A0z();
                return;
            case 47:
                ChatHostInviteEntryPointImplementation chatHostInviteEntryPointImplementation = (ChatHostInviteEntryPointImplementation) A01(this, view);
                ParcelableSecondaryData parcelableSecondaryData = chatHostInviteEntryPointImplementation.A06;
                Long l2 = null;
                CommunityExtraData communityExtraDataA0a = parcelableSecondaryData != null ? AbstractC22358AkJ.A0a(parcelableSecondaryData) : null;
                C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                Context context3 = chatHostInviteEntryPointImplementation.A00;
                C0X0 c0x0 = chatHostInviteEntryPointImplementation.A01;
                if (c0x0 == null) {
                    throw AnonymousClass001.A0O();
                }
                N3I n3i = new N3I("com.bloks.www.messenger.cm.chat_hosts.invitation.host_picker");
                n3i.A02("group_id", communityExtraDataA0a != null ? communityExtraDataA0a.A07 : null);
                n3i.A02("community_id", String.valueOf(communityExtraDataA0a != null ? Long.valueOf(communityExtraDataA0a.A00) : null));
                n3i.A02("thread_id", String.valueOf(communityExtraDataA0a != null ? communityExtraDataA0a.A05 : null));
                n3i.A02("entrypoint", "messenger_community_messaging:chat_host_list");
                n3i.A02(AbstractC165597oP.A00(77), "chat_host_member_list_entry_point");
                c44827L7jA06.A0A(context3, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3i.A00(), 85, 85);
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(chatHostInviteEntryPointImplementation.A03);
                String strValueOf = String.valueOf(communityExtraDataA0a != null ? Long.valueOf(communityExtraDataA0a.A00) : null);
                if (communityExtraDataA0a != null) {
                    str = communityExtraDataA0a.A07;
                    l2 = communityExtraDataA0a.A05;
                } else {
                    str = null;
                }
                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, Pj8.A0S, strValueOf, str, String.valueOf(l2), null, "invite_host_button", "chat_host_list", "render_chat_members_to_be_invited_as_host", null, null, null));
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C67 c672 = (C67) this.A00;
                C0M4 c0m4 = c672.A01.A00;
                C26814Cjz c26814Cjz = (C26814Cjz) c0m4.get();
                FbUserSession fbUserSession4 = c672.A00;
                str5 = "fbUserSession";
                if (fbUserSession4 != null) {
                    C273418w.A0G(c26814Cjz.A00);
                    boolean z3 = !C181618gk.A00(fbUserSession4);
                    C26814Cjz c26814Cjz2 = (C26814Cjz) c0m4.get();
                    FbUserSession fbUserSession5 = c672.A00;
                    if (fbUserSession5 != null) {
                        C273418w.A0G(c26814Cjz2.A00);
                        ((C2Vc) C1C7.A05(fbUserSession5, 65616)).A04(AbstractC165597oP.A00(584), z3);
                        c67 = c672;
                        if (!z3) {
                            c67 = c672;
                            if (C18N.A1X(C1CO.A08(), 36320386644525363L)) {
                                AbstractC22359AkK.A0l(fbUserSession5).A09(C28283DTd.A00);
                                c67 = c672;
                            }
                        }
                        c67.A1d();
                        return;
                    }
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 49:
                AbstractC165617oR.A1Z(((C24833BmA) this.A00).A08, false);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                AbstractC165617oR.A1Z(((C24833BmA) this.A00).A09, false);
                return;
            case 51:
                ((C24833BmA) this.A00).A05.invoke();
                return;
            case 52:
                C24833BmA c24833BmA = (C24833BmA) this.A00;
                (c24833BmA.A0C ? c24833BmA.A06 : c24833BmA.A07).invoke();
                return;
            case 53:
                ((C24493Bgg) this.A00).A03.invoke();
                return;
            case 57:
                C24750yX.A0G(view, 0);
                InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA002.Baj()) {
                    String str19 = ((VerifyKeysInChatPrivacySettingRow) this.A00).A02;
                    C24750yX.A0G(str19, 0);
                    C6V c6v = new C6V();
                    AbstractC22361AkM.A13(c6v, str19);
                    AbstractC22352AkD.A17(c6v, interfaceC875145mA002, C6V.__redex_internal_original_name);
                    return;
                }
                return;
            case 58:
                C23090Aww c23090Aww = ((C6V) this.A00).A00;
                if (c23090Aww == null) {
                    str4 = "viewModel";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                C0WC c0wc3 = c23090Aww.A00;
                do {
                    value2 = c0wc3.getValue();
                } while (!c0wc3.AH4(value2, AbstractC22360AkL.A0l(value2)));
                return;
            case 60:
                C27371Cte c27371Cte = ((C24359BeW) this.A00).A02.A00;
                AbstractC22357AkI.A0G(c27371Cte.A06).A01(c27371Cte.A02, CK8.A04);
                return;
            case 61:
                C27371Cte c27371Cte2 = ((C24359BeW) this.A00).A02.A00;
                AbstractC22357AkI.A0G(c27371Cte2.A06).A01(c27371Cte2.A02, CK8.A05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                C27371Cte c27371Cte3 = ((C25217BsU) this.A00).A03.A00;
                AbstractC22357AkI.A0G(c27371Cte3.A06).A01(c27371Cte3.A02, CK8.A02);
                return;
            case 64:
                C27371Cte c27371Cte4 = ((C25217BsU) this.A00).A03.A00;
                AbstractC22357AkI.A0G(c27371Cte4.A06).A01(c27371Cte4.A02, CK8.A03);
                return;
            case 65:
                C27371Cte c27371Cte5 = ((C25217BsU) this.A00).A03.A00;
                AbstractC22357AkI.A0G(c27371Cte5.A06).A01(c27371Cte5.A02, CK8.A04);
                return;
            case 66:
                C27371Cte c27371Cte6 = ((C25217BsU) this.A00).A03.A00;
                AbstractC22357AkI.A0G(c27371Cte6.A06).A01(c27371Cte6.A02, CK8.A06);
                return;
            case 67:
                C22448Alo.A02(((C24222BcJ) this.A00).A01.A00, AbstractC93754aD.A10(), 30);
                return;
            case 68:
                C22448Alo.A02(((C24222BcJ) this.A00).A01.A00, AbstractC93754aD.A10(), 27);
                return;
            case 69:
                C22448Alo.A02(((C24222BcJ) this.A00).A01.A00, AbstractC93754aD.A10(), 25);
                return;
            case 70:
                C22448Alo.A02(((C24222BcJ) this.A00).A01.A00, AbstractC93754aD.A10(), 26);
                return;
            case 71:
                C22448Alo.A02(((C24222BcJ) this.A00).A01.A00, AbstractC93754aD.A10(), 29);
                return;
            case 72:
                C22448Alo.A02(((C24222BcJ) this.A00).A01.A00, AbstractC93754aD.A10(), 28);
                return;
            case 73:
                ((C25215BsS) this.A00).A01.A00(CKL.A09);
                return;
            case 74:
                ((C25215BsS) this.A00).A01.A00(CKL.A02);
                return;
            case 75:
                ((C25215BsS) this.A00).A01.A00(CKL.A03);
                return;
            case 76:
                ((C25215BsS) this.A00).A01.A00(CKL.A04);
                return;
            case 77:
                ((C25215BsS) this.A00).A01.A00(CKL.A05);
                return;
            case 78:
                ((C25215BsS) this.A00).A01.A00(CKL.A06);
                return;
            case 79:
                ((C25215BsS) this.A00).A01.A00(CKL.A07);
                return;
            case 80:
                EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment = ((C24909BnO) this.A00).A01.A00;
                C27279Crs c27279Crs = encryptedBackupsHsmPinDisabledFragment.A01;
                if (c27279Crs != null) {
                    AbstractC22356AkH.A0T(c27279Crs.A02).A08("RESTORE_PIN_BLOCKED_SCREEN_ACTION_RESET");
                    encryptedBackupsHsmPinDisabledFragment.A1t(encryptedBackupsHsmPinDisabledFragment.A1a(), EnumC26000CMu.A08);
                    return;
                }
                str4 = "hsmPinDisabledViewData";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 81:
                EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment2 = ((C24909BnO) this.A00).A01.A00;
                C27279Crs c27279Crs2 = encryptedBackupsHsmPinDisabledFragment2.A01;
                if (c27279Crs2 == null) {
                    str5 = "hsmPinDisabledViewData";
                } else {
                    AbstractC22356AkH.A0T(c27279Crs2.A02).A08("RESTORE_PIN_BLOCKED_SCREEN_ACTION_OTHER_WAYS");
                    GTB gtb = encryptedBackupsHsmPinDisabledFragment2.A00;
                    if (gtb != null) {
                        AbstractC22355AkG.A13(encryptedBackupsHsmPinDisabledFragment2.requireContext(), encryptedBackupsHsmPinDisabledFragment2.A1b(), gtb, "https://www.facebook.com/help/messenger-app/431055522328649?ref=learn_more");
                        return;
                    }
                    str5 = "messengerBrowserLauncher";
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 82:
                EncryptedBackupsHsmPinDisabledFragment encryptedBackupsHsmPinDisabledFragment3 = ((C24909BnO) this.A00).A01.A00;
                C27279Crs c27279Crs3 = encryptedBackupsHsmPinDisabledFragment3.A01;
                if (c27279Crs3 != null) {
                    AbstractC22356AkH.A0T(c27279Crs3.A02).A02(c27279Crs3.A00, "RESTORE_PIN_BLOCKED_SCREEN_ACTION_SKIP");
                    AbstractC22352AkD.A1M(EnumC26000CMu.A07, encryptedBackupsHsmPinDisabledFragment3);
                    return;
                }
                str4 = "hsmPinDisabledViewData";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 83:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 48);
                return;
            case 84:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 42);
                return;
            case 85:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 46);
                return;
            case 86:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 45);
                return;
            case 87:
                C22494AmY.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 0);
                return;
            case 88:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 47);
                return;
            case 89:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 44);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 49);
                return;
            case 91:
                C22448Alo.A02(((C24226BcN) this.A00).A01.A00, AbstractC93754aD.A10(), 43);
                return;
            case 96:
                r0 = (FriendRequestOptionsBottomSheetFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                Fragment fragment = r0.mParentFragment;
                AbstractC44921yC.A00(fragment != null ? fragment.mView : null).DA5(new B44(), B44.__redex_internal_original_name);
                r0.A01.A01(EnumC81693qi.A1b, null);
                r0.A0z();
                return;
            case 97:
                r0 = (FriendRequestOptionsBottomSheetFragment) this.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                C477828k c477828k = r0.A02;
                c477828k.A04 = true;
                Iterator it = c477828k.A08.iterator();
                while (it.hasNext()) {
                    ((InterfaceC30065E7c) it.next()).CAG();
                }
                C37371jP c37371jP = (C37371jP) C273418w.A0D(r0.A00);
                C18P.A13(c37371jP.A00.A00, C37371jP.A00(c37371jP).edit(), C37371jP.A02);
                C48c c48cEdit = C37371jP.A00(c37371jP).edit();
                C28061Ce c28061Ce = C37371jP.A04;
                C18O.A1H(c48cEdit, c28061Ce, C18N.A05(C37371jP.A00(c37371jP), c28061Ce));
                Fragment fragment2 = r0.mParentFragment;
                View view3 = fragment2 != null ? fragment2.mView : null;
                C271918d c271918dA0J = AbstractC22352AkD.A0J(r0.requireContext(), 67082);
                if (view3 != null) {
                    ((C93834aM) c271918dA0J.get()).A01(DFH.A01(r0, 11), view3, r0.A1U(), null, C18N.A0t(r0.requireContext(), 2132030344), r0.requireContext().getString(2132030345), -1);
                }
                r0.A01.A01(EnumC81693qi.A0g, null);
                r0.A0z();
                return;
            case 98:
                r0 = (PeopleYouMayKnowOptionsBottomSheetFragment) this.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                Fragment fragment3 = r0.mParentFragment;
                InterfaceC875145m interfaceC875145mA003 = AbstractC44921yC.A00(fragment3 != null ? fragment3.mView : null);
                C46976MYv c46976MYv = (C46976MYv) C28231Dh.A01(r0.requireContext(), 132503);
                if (c46976MYv.A01()) {
                    c46976MYv.A00(EnumC131656Hr.A0a, new C29678DwX(26, r0, interfaceC875145mA003));
                } else {
                    PeopleYouMayKnowOptionsBottomSheetFragment.A06(interfaceC875145mA003, r0);
                }
                r0.A0z();
                return;
            case 99:
                r0 = (PeopleYouMayKnowOptionsBottomSheetFragment) this.A00;
                Fragment fragment4 = r0.mParentFragment;
                if (fragment4 != null && (view2 = fragment4.mView) != null) {
                    CHG chg6 = MigBottomSheetDialogFragment.A00;
                    E9T e9t = r0.A00;
                    if (e9t != null) {
                        e9t.C8R(view2, r0.A1U());
                    }
                }
                r0.A0z();
                return;
            case 100:
                MontagePYMKContextMenuFragment montagePYMKContextMenuFragment = (MontagePYMKContextMenuFragment) this.A00;
                CHG chg7 = MigBottomSheetDialogFragment.A00;
                Context context4 = montagePYMKContextMenuFragment.getContext();
                if (context4 != null) {
                    C46976MYv c46976MYv2 = (C46976MYv) C28231Dh.A01(context4, 132503);
                    if (c46976MYv2.A01()) {
                        c46976MYv2.A00(EnumC131656Hr.A0e, new C29102DnB(montagePYMKContextMenuFragment, 1));
                        return;
                    }
                }
                MontagePYMKContextMenuFragment.A06(EnumC81693qi.A1c, montagePYMKContextMenuFragment);
                MontagePYMKContextMenuFragment.A0B(montagePYMKContextMenuFragment);
                return;
            case 101:
                MontagePYMKContextMenuFragment montagePYMKContextMenuFragment2 = (MontagePYMKContextMenuFragment) this.A00;
                MontagePYMKContextMenuFragment.A06(EnumC81693qi.A15, montagePYMKContextMenuFragment2);
                SuggestedConnectionsExplainerBottomSheetFragment suggestedConnectionsExplainerBottomSheetFragment = new SuggestedConnectionsExplainerBottomSheetFragment();
                suggestedConnectionsExplainerBottomSheetFragment.A1L(new DW4(montagePYMKContextMenuFragment2));
                suggestedConnectionsExplainerBottomSheetFragment.A0x(montagePYMKContextMenuFragment2.getParentFragmentManager(), "SuggestedConnectionsExplainerBottomSheetFragment");
                return;
            case 102:
                MontagePYMKContextMenuFragment montagePYMKContextMenuFragment3 = (MontagePYMKContextMenuFragment) this.A00;
                MontagePYMKContextMenuFragment.A06(EnumC81693qi.A0g, montagePYMKContextMenuFragment3);
                C26898ClN c26898ClN = montagePYMKContextMenuFragment3.A00;
                if (c26898ClN == null || (c26939Cm2 = c26898ClN.A00.A06) == null) {
                    return;
                }
                MontageViewerFragment montageViewerFragment = c26939Cm2.A00;
                if (MontageViewerFragment.A09(montageViewerFragment) instanceof C25692C4n) {
                    MontageViewerFragment.A0V(montageViewerFragment);
                    C0M4 c0m42 = montageViewerFragment.A1G;
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m42.get();
                    C28061Ce c28061Ce2 = GI1.A0H;
                    long jA06 = C18O.A06(fbSharedPreferences, c28061Ce2);
                    C48c c48cEdit2 = ((FbSharedPreferences) c0m42.get()).edit();
                    c48cEdit2.CkB(c28061Ce2, jA06 + 1);
                    c48cEdit2.commit();
                    AbstractC93754aD.A1A((InterfaceC17960lN) montageViewerFragment.A1B.get(), ((FbSharedPreferences) c0m42.get()).edit(), GI1.A0I);
                    return;
                }
                return;
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                C25216BsT c25216BsT = (C25216BsT) this.A00;
                c25216BsT.A02.CAO(c25216BsT.A03);
                return;
            case 105:
            case 106:
                C25219BsW c25219BsW = (C25219BsW) A01(this, view);
                c25219BsW.A01.CAS(c25219BsW.A02.A06);
                return;
            case 107:
                C24750yX.A0G(view, 0);
                AbstractC22352AkD.A17(new C25719C6q(), AbstractC44921yC.A00(view), C25719C6q.__redex_internal_original_name);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                C25046Bpb c25046Bpb = (C25046Bpb) this.A00;
                C26904ClT c26904ClT = c25046Bpb.A01;
                boolean z4 = !c25046Bpb.A06;
                C25719C6q c25719C6q = c26904ClT.A00;
                if (c25719C6q.A01 != null) {
                    str3 = "fbUserSession";
                    if (c25719C6q.A00 != null) {
                        CVQ cvq = c25719C6q.A02;
                        if (cvq != null) {
                            if (!cvq.A06) {
                                AbstractC45281yp.A00(cvq.A04, AbstractC22356AkH.A0Z(cvq.A01));
                                cvq.A06 = true;
                            }
                            C2XI c2xi = (C2XI) C273418w.A0D(cvq.A02);
                            MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c2xi.A00);
                            PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(c2xi.A01).A00("461672704902838");
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            if (interfaceExecutorC879147rARm.CtE(new GxA(1, mailboxFeatureA0Z, mailboxFutureImplA04, privacyContextA00, mailboxFutureImplA042, z4))) {
                                return;
                            }
                            mailboxFutureImplA04.cancel(false);
                            mailboxFutureImplA042.cancel(false);
                            return;
                        }
                        str4 = "contactCardPreferenceManager";
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                str4 = "shareContactPrivacyControlLogger";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 109:
                C25196Bs1 c25196Bs1 = (C25196Bs1) this.A00;
                c25196Bs1.A00.CaJ(c25196Bs1.A05);
                return;
            case 110:
            case 111:
                ((E9W) this.A00).Bul(null);
                return;
            case 112:
                LTT ltt = ((C24237BcY) this.A00).A00.A00;
                boolean z5 = !ltt.A06;
                FbUserSession fbUserSession6 = ltt.A01;
                if (fbUserSession6 != null) {
                    MSP msp = (MSP) C1C7.A02(null, fbUserSession6, 131506);
                    String strValueOf2 = String.valueOf(ltt.A00);
                    C47758Mnh c47758Mnh = new C47758Mnh(ltt);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "enable_proactive_meta_ai_in_chat", z5);
                    graphQlQueryParamSetA0U.A06("thread_id", strValueOf2);
                    C1O9.A02(msp.A01).ASc(new C28014DIl(c47758Mnh, 14), new C49376Nn0(msp, c47758Mnh, 3), C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BFQ.class, "ProactiveMetaAiThreadMutation", null, null, "fbandroid", -884437770, 0, 446239983L, 446239983L, false, true)), C273418w.A0E(msp.A02));
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 113:
                InviteFriendSetting inviteFriendSetting = (InviteFriendSetting) this.A00;
                ((GC1) C273418w.A0D(inviteFriendSetting.A02)).A00(inviteFriendSetting.A01, ECE.A00(320));
                if (C18N.A1X(C1CO.A03(), 72342470628811569L)) {
                    Context context5 = inviteFriendSetting.A00;
                    CJZ cjz = CJZ.A04;
                    C24750yX.A0G(context5, 0);
                    Intent intentA0E2 = C18N.A0E(context5, InviteFriendSettingActivity.class);
                    intentA0E2.putExtra("invite_link_entry_point", cjz);
                    AbstractC22359AkK.A16(context5, intentA0E2);
                    return;
                }
                AbstractC272018e.A05(163910);
                String strA012 = C27825D8f.A01(inviteFriendSetting.A01, "https://play.google.com/store/apps/details?id=com.facebook.orca&listing=msgr_contact_share_invite");
                Intent intentA06 = AbstractC22362AkN.A06();
                Context context6 = inviteFriendSetting.A00;
                intentA06.putExtra("android.intent.extra.TEXT", AbstractC10760Rg.A0b(context6.getResources().getString(2132024474), strA012, ' '));
                C09a.A00().A09().A0B(context6, Intent.createChooser(intentA06, context6.getResources().getString(2132033027)));
                return;
            case 114:
                r0 = (MagicWordsLongClickBottomSheet) this.A00;
                Bundle bundle = r0.mArguments;
                MagicWord magicWord = bundle != null ? (MagicWord) bundle.getParcelable("selected_magic_word") : null;
                C26915Cle c26915Cle = r0.A00;
                if (c26915Cle == null) {
                    str4 = "listener";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                if (magicWord != null) {
                    B53 b53 = c26915Cle.A00;
                    MagicWordsViewData magicWordsViewData = b53.A04;
                    if (magicWordsViewData == null) {
                        str5 = "magicWordsViewData";
                        C24750yX.A0O(str5);
                        throw C0RU.createAndThrow();
                    }
                    String str20 = magicWord.A03;
                    C24750yX.A0C(str20);
                    String strA04 = C24750yX.A04(str20);
                    CSS css = (CSS) magicWordsViewData.A05.getValue();
                    Object obj = (css == null || (map = css.A01) == null) ? null : map.get(strA04);
                    LinkedHashMap linkedHashMap = magicWordsViewData.A0M;
                    if (linkedHashMap.get(strA04) != null) {
                        linkedHashMap.remove(strA04);
                    } else if (obj != null) {
                        magicWordsViewData.A0L.add(obj);
                    }
                    B53.A03(b53);
                    C190488y4 c190488y4 = (C190488y4) C273418w.A0D(b53.A0B);
                    FbUserSession fbUserSession7 = b53.A02;
                    if (fbUserSession7 != null) {
                        Bundle bundle2 = b53.mArguments;
                        if (bundle2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle2);
                        Bundle bundle3 = b53.mArguments;
                        if (bundle3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String string = bundle3.getString("entry_point_key");
                        C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c190488y4.A00), C18M.A00(1721));
                        if (c62112rgA0A2.isSampled()) {
                            if (threadKeyA0T != null) {
                                b10 = new B10();
                                b10.A07("id", C190488y4.A00(fbUserSession7, threadKeyA0T));
                                AbstractC22362AkN.A1G(b10, threadKeyA0T);
                            } else {
                                b10 = null;
                            }
                            c62112rgA0A2.A7f("magic_word", str20);
                            c62112rgA0A2.A7f("emoji", magicWord.A02);
                            c62112rgA0A2.A7h(b10, "thread");
                            AbstractC93734aB.A1M(c62112rgA0A2, string);
                            c62112rgA0A2.A7f("magic_word_type", C190488y4.A01(Integer.valueOf(magicWord.A00)));
                            c62112rgA0A2.Beo();
                        }
                    }
                    str5 = "fbUserSession";
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                r0.A0z();
                return;
            case 115:
                C25713C6k c25713C6k = (C25713C6k) this.A00;
                C27141CpX c27141CpX = (C27141CpX) C273418w.A0D(c25713C6k.A06);
                if (c25713C6k.A01 != null) {
                    C25713C6k.A01(c25713C6k, !C273418w.A0B(c27141CpX.A01).Ac7(C1DM.A3G, true));
                    c25713C6k.A1d();
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 116:
                C25713C6k c25713C6k2 = (C25713C6k) this.A00;
                C0M4 c0m43 = c25713C6k2.A06.A00;
                boolean z6 = !((C27141CpX) c0m43.get()).A00;
                FbUserSession fbUserSession8 = c25713C6k2.A01;
                if (fbUserSession8 != null) {
                    ((C119675ka) C1C7.A05(fbUserSession8, 82000)).A01("global_settings", z6);
                    ((C27141CpX) c0m43.get()).A00 = z6;
                    C25713C6k.A01(c25713C6k2, z6);
                    c25713C6k2.A1d();
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 117:
                C25710C6h c25710C6h = new C25710C6h();
                C0A7 c0a7A0H = AbstractC22353AkE.A0H((Fragment) this.A00);
                c0a7A0H.A0P(c25710C6h, R.id._name_removed__res_0x7f0b08f6);
                c0a7A0H.A0X(null);
                c0a7A0H.A06();
                return;
            case 118:
                C24381Bes c24381Bes = (C24381Bes) this.A00;
                C27337Csw c27337Csw = c24381Bes.A01;
                Context context7 = c27337Csw.A01;
                Object objA05 = C273318u.A05(context7, 67082);
                D9D d9d = c27337Csw.A04;
                Executor executor = (Executor) d9d.A0A.getValue();
                C24750yX.A0G(executor, 1);
                C26174CWa c26174CWa = new C26174CWa();
                c26174CWa.A01 = executor;
                c26174CWa.A00 = context7;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c26174CWa.A00(c27337Csw.A02, c27337Csw.A06, new C22552AnX(4, c27337Csw.A03, objA05, d9d, c27337Csw, c27337Csw.A05, context7));
                c24381Bes.A03.invoke();
                return;
            case 119:
                C24381Bes c24381Bes2 = (C24381Bes) this.A00;
                C27337Csw c27337Csw2 = c24381Bes2.A01;
                Context context8 = c27337Csw2.A01;
                C93834aM c93834aM = (C93834aM) C273318u.A05(context8, 67082);
                D9D d9d2 = c27337Csw2.A04;
                Executor executor2 = (Executor) d9d2.A0A.getValue();
                MemoryViewModel memoryViewModel = c27337Csw2.A03;
                executor2.execute(new RunnableC28811DhA(memoryViewModel, c27337Csw2, d9d2));
                d9d2.A02();
                View view4 = d9d2.A01;
                if (view4 == null) {
                    str4 = "view";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                c93834aM.A04(view4, c27337Csw2.A05, AbstractC165627oS.A14(context8, memoryViewModel.A0G, 2132023527));
                c24381Bes2.A03.invoke();
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                C77 c77 = (C77) this.A00;
                c77.A08 = !c77.A08;
                AnonymousClass001.A09().post(new RunnableC28614Ddp(c77));
                DAO dao = (DAO) C273418w.A0D(c77.A0B);
                str3 = "fbUserSession";
                if (c77.A01 != null) {
                    String str21 = c77.A05;
                    ThreadKey threadKey2 = c77.A02;
                    boolean z7 = c77.A08;
                    C62112rg c62112rgA01 = DAO.A01(dao);
                    if (c62112rgA01.isSampled()) {
                        C62112rg.A07(c62112rgA01, "view_name", 80);
                        c62112rgA01.A0F("action_type");
                        DAO.A03(AbstractC22361AkM.A0A(c62112rgA01, threadKey2, z7 ? "MESSAGE_PERMISSIONS_ON" : "MESSAGE_PERMISSIONS_OFF"), c62112rgA01, threadKey2, str21);
                        AbstractC22360AkL.A16(c62112rgA01, threadKey2 != null ? AbstractC165627oS.A1V(threadKey2.A15() ? 1 : 0) : false);
                    }
                    FbUserSession fbUserSession9 = c77.A01;
                    if (fbUserSession9 != null) {
                        C112715Pz c112715Pz = (C112715Pz) C1C7.A02(null, fbUserSession9, 66406);
                        boolean z8 = c77.A07;
                        Long lValueOf = Long.valueOf(c77.A00);
                        boolean z9 = !c77.A08;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c112715Pz.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                        if (interfaceExecutorC879147rARm2.CtE(z8 ? new C5Q1(mailboxFutureImplA043, c112715Pz, lValueOf, null, z9) : new C5Q1(mailboxFutureImplA043, c112715Pz, null, lValueOf, z9))) {
                            return;
                        }
                        mailboxFutureImplA043.cancel(false);
                        return;
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 121:
                C40311pR c40311pR = ((F4M) this.A00).A01;
                C24750yX.A0F(c40311pR);
                FbUserSession fbUserSession10 = c40311pR.A09;
                boolean zA1X = C18N.A1X(C1CO.A08(), 36326464022404210L);
                C27642CzD c27642CzDA01 = C40311pR.A01(c40311pR);
                if (zA1X) {
                    c27642CzDA01.A01(fbUserSession10, C29965E3g.A00(c40311pR, 18));
                    return;
                }
                boolean z10 = !c27642CzDA01.A03(fbUserSession10);
                C40311pR.A01(c40311pR).A02(fbUserSession10, z10);
                c40311pR.A0x(z10);
                return;
            case 122:
                ?? r4 = (C6Y) this.A00;
                FbUserSession fbUserSession11 = r4.A00;
                if (fbUserSession11 != null) {
                    C113215Ss c113215Ss = new C113215Ss((C4GJ) C1C7.A05(fbUserSession11, 16585));
                    int i3 = r4.A03 ? 2 : 1;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = c113215Ss.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA044 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                    C18P.A1A(mailboxFutureImplA044, interfaceExecutorC879147rARm3, new C28285DTf(i3, 5, c113215Ss, mailboxFutureImplA044), false);
                    c67 = r4;
                    c67.A1d();
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 123:
                CRK crk = ((C25066Bpv) this.A00).A02.A00.A03;
                if (crk != null) {
                    C25707C6e c25707C6e = crk.A00;
                    E9Z e9z = c25707C6e.A02;
                    if (e9z != null) {
                        C66D.A00(SecurityAlertsActivity.A02, null, c25707C6e.A06, 2L);
                        e9z.BQc();
                        return;
                    }
                    return;
                }
                str4 = "presenter";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 124:
                CRK crk2 = ((C25066Bpv) this.A00).A02.A00.A03;
                if (crk2 != null) {
                    C25707C6e c25707C6e2 = crk2.A00;
                    E9Z e9z2 = c25707C6e2.A02;
                    if (e9z2 != null) {
                        e9z2.BQd();
                        C66D.A00(SecurityAlertsActivity.A02, null, c25707C6e2.A06, 3L);
                        return;
                    }
                    return;
                }
                str4 = "presenter";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                C23150Ay2 c23150Ay2 = ((C25066Bpv) this.A00).A02.A00.A04;
                str5 = "viewModel";
                if (c23150Ay2 != null) {
                    c23150Ay2.A0A = true;
                    c23150Ay2.A02();
                    return;
                }
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 126:
                C6Q c6q = (C6Q) this.A00;
                if (c6q.A02 != null) {
                    FbUserSession fbUserSession12 = c6q.A00;
                    if (fbUserSession12 != null) {
                        boolean z11 = !c6q.A03;
                        C27453CvM c27453CvM = c6q.A04;
                        C24750yX.A0G(c27453CvM, 2);
                        ((C2S9) C1C7.A05(fbUserSession12, 65705)).A07(new C49635Nrv(1, c27453CvM, z11), "should_present_security_alert", z11);
                        return;
                    }
                    str5 = "fbUserSession";
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                str5 = "controller";
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                C25704C6b c25704C6b = (C25704C6b) this.A00;
                C124325tI c124325tI = c25704C6b.A02;
                if (c124325tI != null) {
                    FbUserSession fbUserSession13 = c25704C6b.A00;
                    if (fbUserSession13 != null) {
                        boolean z12 = !c25704C6b.A05;
                        DON don = c25704C6b.A08;
                        C24750yX.A0G(don, 2);
                        ((C2S9) C1C7.A05(fbUserSession13, 65705)).A07(new C22493AmX(4, don, c124325tI, fbUserSession13, z12), "should_present_peer_device_change_security_alert", z12);
                        return;
                    }
                    str5 = "fbUserSession";
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                str5 = "controller";
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 128:
                C25704C6b c25704C6b2 = (C25704C6b) this.A00;
                C124325tI c124325tI2 = c25704C6b2.A02;
                if (c124325tI2 != null) {
                    FbUserSession fbUserSession14 = c25704C6b2.A00;
                    if (fbUserSession14 != null) {
                        boolean z13 = !c25704C6b2.A04;
                        DON don2 = c25704C6b2.A08;
                        C24750yX.A0G(don2, 2);
                        ((C2S9) C1C7.A05(fbUserSession14, 65705)).A07(new C22493AmX(3, don2, c124325tI2, fbUserSession14, z13), "should_present_security_alert", z13);
                        return;
                    }
                    str5 = "fbUserSession";
                    C24750yX.A0O(str5);
                    throw C0RU.createAndThrow();
                }
                str5 = "controller";
                C24750yX.A0O(str5);
                throw C0RU.createAndThrow();
            case 129:
                B67 b67 = ((C24767Bl6) this.A00).A01.A00;
                C27591CyC c27591CyC = b67.A03;
                if (c27591CyC == null) {
                    str4 = "keyVerificationLogger";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                AbstractC93744aC.A0O(c27591CyC.A02).flowMarkPoint(c27591CyC.A00, "verify_e2ee_compare_keys_click");
                InterfaceC30127E9n interfaceC30127E9n = b67.A05;
                if (interfaceC30127E9n != null) {
                    interfaceC30127E9n.Cfy(16);
                    return;
                }
                return;
            case 130:
                PinnedMessagesLongClickBottomSheet.A06((PinnedMessagesLongClickBottomSheet) this.A00);
                return;
            case 131:
                EOC eoc = ((C26956CmK) this.A00).A00;
                if (eoc != null) {
                    eoc.onClick();
                    return;
                } else {
                    str4 = "ringtonePreference";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
            case 132:
                ((UBW) A01(this, view)).onClick(view);
                return;
            case 133:
                C22994Av5 c22994Av5 = (C22994Av5) A01(this, view);
                InterfaceC30085E7w interfaceC30085E7w = c22994Av5.A07;
                C22994Av5.A07(c22994Av5, interfaceC30085E7w);
                ((C22995Av6) interfaceC30085E7w).A0A.invoke(view);
                return;
            case 134:
                C22994Av5 c22994Av52 = (C22994Av5) A01(this, view);
                InterfaceC30085E7w interfaceC30085E7w2 = c22994Av52.A07;
                C22994Av5.A07(c22994Av52, interfaceC30085E7w2);
                ((C152617Bx) interfaceC30085E7w2).A02.A0A.invoke(view);
                return;
            case 135:
                ((EOC) this.A00).onClick();
                return;
            case 136:
                C27549CxH c27549CxH = (C27549CxH) A01(this, view);
                EAX eax = c27549CxH.A02;
                if (eax == null) {
                    throw AnonymousClass001.A0O();
                }
                eax.Bxu(c27549CxH.A06);
                return;
            case 137:
                C25708C6f c25708C6f = (C25708C6f) this.A00;
                C0M4 c0m44 = c25708C6f.A06.A00;
                boolean zA07 = ((C31951Xi) c0m44.get()).A07();
                D3F d3f = (D3F) C273418w.A0D(c25708C6f.A04);
                FbUserSession fbUserSession15 = c25708C6f.A00;
                str4 = "fbUserSession";
                if (fbUserSession15 != null) {
                    boolean z14 = !zA07;
                    C26112CSg c26112CSg = (C26112CSg) C1C7.A02(null, fbUserSession15, 82414);
                    C34307GHl c34307GHl = (C34307GHl) C273418w.A0D(d3f.A00);
                    if (z14) {
                        C34307GHl.A00(c34307GHl, "android_availability_preference_switch_on");
                        C0M4 c0m45 = d3f.A03.A00;
                        C58162j1 c58162j1 = (C58162j1) c0m45.get();
                        Long lA02 = C08310Eq.A00().A02(true);
                        C24750yX.A0C(lA02);
                        long jLongValue = lA02.longValue();
                        Integer num2 = C0RG.A0Y;
                        C58162j1.A00(c58162j1, null, true, null, num2, null, null, null, String.valueOf(jLongValue), false);
                        C273418w.A0G(d3f.A02);
                        AbstractC93744aC.A0O(c26112CSg.A01).markPointWithEditor(c26112CSg.A00, ECE.A00(91)).addPointData("shown_active_entity_count", 0).markerEditingCompleted();
                        boolean zA01 = ((C182958jG) C273418w.A0D(d3f.A01)).A01(fbUserSession15);
                        C26112CSg c26112CSg2 = (C26112CSg) C1C7.A02(null, fbUserSession15, 82414);
                        C58162j1 c58162j12 = (C58162j1) c0m45.get();
                        synchronized (C08310Eq.A00()) {
                            if (zA01) {
                                long jA00 = AbstractC09130Jc.A00();
                                C24750yX.A0C(Long.valueOf(jA00));
                                C58162j1.A00(c58162j12, null, true, true, num2, null, null, null, String.valueOf(jA00), false);
                                userFlowLoggerA0O = AbstractC93744aC.A0O(c26112CSg2.A01);
                                j = c26112CSg2.A00;
                                str6 = "copresence_toggle_on";
                            } else {
                                long jA002 = AbstractC09130Jc.A00();
                                C24750yX.A0C(Long.valueOf(jA002));
                                C58162j1.A00(c58162j12, null, true, false, num2, null, null, null, String.valueOf(jA002), false);
                                userFlowLoggerA0O = AbstractC93744aC.A0O(c26112CSg2.A01);
                                j = c26112CSg2.A00;
                                str6 = "copresence_toggle_off";
                            }
                        }
                        pointEditorAddPointData = userFlowLoggerA0O.markPointWithEditor(j, str6);
                    } else {
                        C34307GHl.A00(c34307GHl, "android_availability_preference_switch_off");
                        pointEditorAddPointData = AbstractC93744aC.A0O(c26112CSg.A01).markPointWithEditor(c26112CSg.A00, "toggle_off_attempt").addPointData("shown_active_entity_count", 0);
                    }
                    pointEditorAddPointData.markerEditingCompleted();
                    if (zA07) {
                        new ActiveStatusPauseBottomSheetDialog().A0x(c25708C6f.getParentFragmentManager(), "PauseActiveStatus");
                        return;
                    }
                    ((C31951Xi) c0m44.get()).A06(true);
                    C31951Xi c31951Xi = (C31951Xi) c0m44.get();
                    FbUserSession fbUserSession16 = c25708C6f.A00;
                    if (fbUserSession16 != null) {
                        c31951Xi.A03(fbUserSession16, 0L);
                        ((C27594CyF) C273418w.A0D(c25708C6f.A08)).A00();
                        c25708C6f.A1d();
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 138:
                PrivacyShortcutsSetting privacyShortcutsSetting = (PrivacyShortcutsSetting) this.A00;
                InterfaceC875145m interfaceC875145m8 = privacyShortcutsSetting.A03;
                if (interfaceC875145m8 != null && interfaceC875145m8.Baj()) {
                    AbstractC22352AkD.A17(new C25715C6m(), interfaceC875145m8, C25715C6m.__redex_internal_original_name);
                }
                if (C18N.A1X(C1CO.A08(), 36324428208821816L)) {
                    C27637Cz4 c27637Cz4 = privacyShortcutsSetting.A05;
                    C27798D4t c27798D4t = (C27798D4t) C273418w.A0D(c27637Cz4.A02);
                    String str22 = ((FbUserSessionImpl) c27637Cz4.A00).A00;
                    long jA003 = C273418w.A00(((C27524Cwg) C273418w.A0D(c27637Cz4.A06)).A00);
                    C28061Ce c28061CeA03 = C28061Ce.A01.A03(C27798D4t.A03, str22);
                    C48c c48cA0A = C273418w.A0A(c27798D4t.A00);
                    c48cA0A.CkB(c28061CeA03, jA003);
                    c48cA0A.commit();
                    return;
                }
                return;
            case 139:
                C24399BfA c24399BfA = (C24399BfA) this.A00;
                C27158Cpp c27158Cpp = c24399BfA.A01;
                boolean z15 = !c24399BfA.A03;
                C27750D2l c27750D2l = (C27750D2l) AbstractC272018e.A05(82281);
                str4 = "fbUserSession";
                C6W c6w = c27158Cpp.A00;
                FbUserSession fbUserSession17 = c6w.A00;
                if (z15) {
                    if (fbUserSession17 != null) {
                        C62112rg c62112rgA0A3 = C18O.A0A(C273418w.A03(c27750D2l.A00), C18M.A00(1676));
                        if (c62112rgA0A3.isSampled()) {
                            C62112rg.A06(c62112rgA0A3, "promode_enablement_flow");
                            AbstractC22363AkO.A1B(new C23273B0f(), c62112rgA0A3, "settings");
                        }
                        ProModeBusinessToolsUpsellBottomSheet proModeBusinessToolsUpsellBottomSheet = new ProModeBusinessToolsUpsellBottomSheet();
                        C0X0 c0x02 = c6w.mFragmentManager;
                        Map map2 = C08O.A03;
                        proModeBusinessToolsUpsellBottomSheet.A0x(c0x02, AbstractC069208n.A01(ProModeBusinessToolsUpsellBottomSheet.class));
                        return;
                    }
                } else if (fbUserSession17 != null) {
                    InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c27750D2l.A00);
                    String strA00 = C18M.A00(1675);
                    C1OD c1od = C1OD.A02;
                    C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aGA03, c1od, strA00);
                    if (c62112rgA00.isSampled()) {
                        C62112rg.A06(c62112rgA00, "promode_enablement_flow");
                        AbstractC22363AkO.A1B(new C23272B0e(), c62112rgA00, "settings");
                    }
                    MigColorScheme migColorScheme2 = c27158Cpp.A01;
                    Context context9 = c6w.getContext();
                    if (context9 == null) {
                        return;
                    }
                    C27750D2l c27750D2l2 = (C27750D2l) AbstractC272018e.A05(82281);
                    if (c6w.A00 != null) {
                        C62112rg c62112rgA002 = C1NF.A00((C1NF) C273418w.A03(c27750D2l2.A00), c1od, "messenger_business_promode_enablement_flow_turn_off_dialog_impression");
                        if (c62112rgA002.isSampled()) {
                            C62112rg.A06(c62112rgA002, "promode_enablement_flow");
                            AbstractC22363AkO.A1B(new C23275B0h(), c62112rgA002, "settings");
                        }
                        AbstractC272018e.A05(68401);
                        C24750yX.A0I(context9, migColorScheme2);
                        C23061AwO c23061AwO2 = new C23061AwO(context9, migColorScheme2);
                        c23061AwO2.A0M(2132026088);
                        c23061AwO2.A05(2132026085);
                        c23061AwO2.A0C(new DDF(c27750D2l2, 109), 2132026087);
                        c23061AwO2.A0B(new DBX(7, context9, c27750D2l2, c6w), 2132026086);
                        AbstractC22355AkG.A17(c23061AwO2);
                        return;
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 140:
                ((C25085BqE) this.A00).A03.A00();
                return;
            case 141:
                C27648CzJ c27648CzJ = ((C25085BqE) this.A00).A03;
                c35143GlI = new C35143GlI(0);
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = c27648CzJ.A00;
                CHG chg8 = MigBottomSheetDialogFragment.A00;
                C22583Ao2 c22583Ao2 = (C22583Ao2) C273418w.A0D(immersiveProfileBottomSheetFragment.A05);
                EnumC131656Hr enumC131656Hr = immersiveProfileBottomSheetFragment.A00;
                if (enumC131656Hr != null) {
                    C2KO c2ko = C2KO.A0I;
                    EnumC81693qi enumC81693qi = EnumC81693qi.A19;
                    User user = immersiveProfileBottomSheetFragment.A03;
                    if (user != null) {
                        long jA0B2 = AbstractC22358AkJ.A0B(user);
                        ThreadKey threadKey3 = immersiveProfileBottomSheetFragment.A01;
                        str7 = "threadKey";
                        if (threadKey3 != null) {
                            c22583Ao2.A02(enumC81693qi, enumC131656Hr, c2ko, threadKey3.A0z(), jA0B2);
                            threadKey = immersiveProfileBottomSheetFragment.A01;
                            if (threadKey != null) {
                                contextRequireContext = immersiveProfileBottomSheetFragment.requireContext();
                                c34678GdW = c27648CzJ.A01;
                                i = 2;
                                r0 = immersiveProfileBottomSheetFragment;
                                AbstractC165637oT.A0Z(threadKey, AbstractC272018e.A07(contextRequireContext, 99300)).A03(new DLx(i, c35143GlI, r0, c34678GdW));
                                r0.A0z();
                                return;
                            }
                        }
                    } else {
                        str7 = "user";
                    }
                } else {
                    str7 = "entryPoint";
                }
                C24750yX.A0O(str7);
                throw C0RU.createAndThrow();
            case 142:
                C27648CzJ c27648CzJ2 = ((C25085BqE) this.A00).A03;
                c35143GlI = new C35143GlI(1);
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment2 = c27648CzJ2.A00;
                CHG chg9 = MigBottomSheetDialogFragment.A00;
                threadKey = immersiveProfileBottomSheetFragment2.A01;
                if (threadKey == null) {
                    str4 = "threadKey";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                contextRequireContext = immersiveProfileBottomSheetFragment2.requireContext();
                c34678GdW = c27648CzJ2.A01;
                i = 3;
                r0 = immersiveProfileBottomSheetFragment2;
                AbstractC165637oT.A0Z(threadKey, AbstractC272018e.A07(contextRequireContext, 99300)).A03(new DLx(i, c35143GlI, r0, c34678GdW));
                r0.A0z();
                return;
            case 143:
                r0 = ((C25085BqE) this.A00).A03.A00;
                CHG chg10 = MigBottomSheetDialogFragment.A00;
                C22583Ao2 c22583Ao22 = (C22583Ao2) C273418w.A0D(r0.A05);
                EnumC131656Hr enumC131656Hr2 = r0.A00;
                if (enumC131656Hr2 != null) {
                    C2KO c2ko2 = C2KO.A0I;
                    EnumC81693qi enumC81693qi2 = EnumC81693qi.A1S;
                    User user2 = r0.A03;
                    if (user2 != null) {
                        long jA0B3 = AbstractC22358AkJ.A0B(user2);
                        ThreadKey threadKey4 = r0.A01;
                        str7 = "threadKey";
                        if (threadKey4 != null) {
                            c22583Ao22.A02(enumC81693qi2, enumC131656Hr2, c2ko2, threadKey4.A0z(), jA0B3);
                            ThreadKey threadKey5 = r0.A01;
                            if (threadKey5 != null) {
                                AbstractC165637oT.A0Z(threadKey5, AbstractC272018e.A07(r0.requireContext(), 99300)).A03(new C28101DLv(r0, 3));
                                r0.A0z();
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str7);
                throw C0RU.createAndThrow();
            case 144:
                ((C25085BqE) this.A00).A03.A03();
                return;
            case 145:
                ((C25048Bpd) this.A00).A03.A05("SEE_MORE_MUTUAL_GROUP_CHATS_PAGE");
                return;
            case 146:
                ((C25048Bpd) this.A00).A03.A05("SEE_MORE_MUTUAL_COMMUNITIES_PAGE");
                return;
            case 147:
                ((C24738Bkd) this.A00).A04.A01();
                return;
            case 148:
                ((C24687Bjo) this.A00).A03.A05("SEE_MORE_MUTUAL_FRIENDS_PAGE");
                return;
            case 149:
                r0 = ((C25086BqF) this.A00).A03.A00;
                CHG chg11 = MigBottomSheetDialogFragment.A00;
                C22583Ao2 c22583Ao23 = (C22583Ao2) C273418w.A0D(r0.A05);
                EnumC131656Hr enumC131656Hr3 = r0.A00;
                if (enumC131656Hr3 == null) {
                    str8 = "entryPoint";
                } else {
                    C2KO c2ko3 = C2KO.A0M;
                    EnumC81693qi enumC81693qi3 = EnumC81693qi.A0g;
                    User user3 = r0.A03;
                    str8 = "user";
                    if (user3 != null) {
                        long jA0B4 = AbstractC22358AkJ.A0B(user3);
                        ThreadKey threadKey6 = r0.A01;
                        if (threadKey6 == null) {
                            str8 = "threadKey";
                        } else {
                            c22583Ao23.A02(enumC81693qi3, enumC131656Hr3, c2ko3, threadKey6.A0z(), jA0B4);
                            C21D c21d = (C21D) AbstractC22353AkE.A0r(r0, 82500);
                            C27809D5j c27809D5jA00 = D0X.A00(AbstractC22354AkF.A02(r0, 82508), r0.getParentFragmentManager(), c21d);
                            User user4 = r0.A03;
                            if (user4 != null) {
                                String str23 = user4.A17;
                                C24750yX.A0C(str23);
                                C22614AoY c22614AoYA00 = c21d.A00(str23);
                                if (c22614AoYA00 != null) {
                                    c21d.A07(c22614AoYA00, true);
                                }
                                FbUserSession fbUserSession18 = r0.fbUserSession;
                                User user5 = r0.A03;
                                if (user5 != null) {
                                    String str24 = user5.A17;
                                    C24750yX.A0C(str24);
                                    c27809D5jA00.A07(fbUserSession18, str24, "PYMK_MESSENGER_INBOX", null, null);
                                    r0.A0z();
                                    return;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                C6R c6r = (C6R) this.A00;
                boolean z16 = !c6r.A02;
                c6r.A02 = z16;
                GraphQlQueryParamSet graphQlQueryParamSetA0U2 = AbstractC93734aB.A0U();
                AbstractC22355AkG.A1A(graphQlQueryParamSetA0U2, "enabled", z16);
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U2, new C84803wu(BIU.class, "PrivacySettingsIPAddressProtectionMutation", null, null, "fbandroid", 279922551, 0, 2247109630L, 2247109630L, false, true));
                C0M4 c0m46 = c6r.A05.A00;
                long jGenerateNewFlowId = AbstractC22355AkG.A0b(c0m46).generateNewFlowId(586033591);
                C18O.A1I(AbstractC22355AkG.A0b(c0m46), "protect_ip_address_setting_fragment", jGenerateNewFlowId, false);
                AbstractC22355AkG.A0b(c0m46).flowAnnotate(jGenerateNewFlowId, "is_ip_address_protection_enabled", String.valueOf(z16));
                FbUserSession fbUserSession19 = c6r.A00;
                if (fbUserSession19 != null) {
                    c6r.getContext();
                    C273418w.A0J(c6r.A04, new C28518Dc8(c6r, jGenerateNewFlowId, 1), AbstractC93744aC.A0T(fbUserSession19, c99824lLA02));
                    c6r.A1d();
                    return;
                }
                str4 = "fbUserSession";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 151:
                C24750yX.A0G(view, 0);
                InterfaceC875145m interfaceC875145mA004 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA004.Baj()) {
                    String str25 = ((PrivacySettingsIpAddressProtectionRow) this.A00).A02;
                    C24750yX.A0G(str25, 0);
                    C6R c6r2 = new C6R();
                    AbstractC22361AkM.A13(c6r2, str25);
                    AbstractC22352AkD.A17(c6r2, interfaceC875145mA004, "protect_ip_address_setting_fragment");
                    return;
                }
                return;
            case 152:
                B4H b4h = ((C24770Bl9) this.A00).A01.A00;
                str3 = "fbUserSession";
                str4 = "threadSummary";
                if (b4h.A05) {
                    FbUserSession fbUserSession20 = b4h.A00;
                    if (fbUserSession20 != null) {
                        SJ0 sj0 = (SJ0) C1C7.A02(null, fbUserSession20, 68617);
                        ThreadSummary threadSummary2 = b4h.A03;
                        if (threadSummary2 != null) {
                            C24750yX.A0F(sj0.A00("BIIM_THREAD_SETTING", threadSummary2.A0i.A0x()));
                            b4h.A05 = !b4h.A05;
                            B4H.A01(b4h);
                            return;
                        }
                        C24750yX.A0O(str4);
                    }
                    C24750yX.A0O(str3);
                } else {
                    C209339xO c209339xO = (C209339xO) C273418w.A0D(b4h.A0C);
                    FbUserSession fbUserSession21 = b4h.A00;
                    if (fbUserSession21 != null) {
                        ThreadSummary threadSummary3 = b4h.A03;
                        if (threadSummary3 != null) {
                            c209339xO.A00(fbUserSession21, null, (AnonymousClass001.A1U(C273418w.A0D(b4h.A0A)) ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "THREAD_SETTING_MESSAGE_AS_PAGE_TOGGLE" : "BIIM_THREAD_SETTING", threadSummary3.A0i.A0x());
                            if (!AnonymousClass001.A1U(C273418w.A0D(b4h.A0A))) {
                                AbstractC44921yC.A00(b4h.A02).Coh(ECE.A00(212));
                            }
                            C118315hS c118315hS = (C118315hS) C273418w.A0D(b4h.A08);
                            ThreadSummary threadSummary4 = b4h.A03;
                            if (threadSummary4 != null) {
                                c118315hS.A0H(AnonymousClass001.A1U(C273418w.A0D(b4h.A0A)) ? C0RG.A00 : C0RG.A01, threadSummary4.A0i.A04, !AnonymousClass001.A1U(C273418w.A0D(b4h.A0A)));
                                b4h.A05 = !b4h.A05;
                                B4H.A01(b4h);
                                return;
                            }
                        }
                        C24750yX.A0O(str4);
                    }
                    C24750yX.A0O(str3);
                }
                throw C0RU.createAndThrow();
            case 153:
                C24525BhC c24525BhC = (C24525BhC) this.A00;
                Object obj2 = c24525BhC.A01;
                String str26 = c24525BhC.A03.A03;
                r0 = (C09Z) obj2;
                C24750yX.A0G(str26, 0);
                AbstractC18000lS.A02(r0.getContext(), str26, null);
                r0.A0z();
                return;
            case 154:
                ((C24525BhC) this.A00).A01.CcB();
                return;
            case 155:
                C24525BhC c24525BhC2 = (C24525BhC) this.A00;
                c24525BhC2.A01.CPP(c24525BhC2.A03);
                return;
            case 156:
                C24525BhC c24525BhC3 = (C24525BhC) this.A00;
                c24525BhC3.A01.CPT(c24525BhC3.A03.A04);
                return;
            case 157:
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment = ((C24526BhD) this.A00).A01;
                Context contextRequireContext5 = promptResponsesThreeDotMenusBottomSheetFragment.requireContext();
                AbstractC272018e.A05(68401);
                MigColorScheme migColorScheme3 = promptResponsesThreeDotMenusBottomSheetFragment.A01;
                if (migColorScheme3 != null) {
                    C23061AwO c23061AwO3 = new C23061AwO(contextRequireContext5, migColorScheme3);
                    c23061AwO3.A0P(promptResponsesThreeDotMenusBottomSheetFragment.getString(2132031116));
                    c23061AwO3.A0J(promptResponsesThreeDotMenusBottomSheetFragment.getString(2132031114));
                    DDF.A01(c23061AwO3, promptResponsesThreeDotMenusBottomSheetFragment.getString(2132031115), promptResponsesThreeDotMenusBottomSheetFragment, 113);
                    c23061AwO3.A0F(DD0.A00, promptResponsesThreeDotMenusBottomSheetFragment.getString(2132031110));
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L2 = c23061AwO3.A0L();
                    dialogInterfaceC37358HogA0L2.setOnShowListener(new DDK(dialogInterfaceC37358HogA0L2, promptResponsesThreeDotMenusBottomSheetFragment, 1));
                    dialogInterfaceC37358HogA0L2.show();
                    return;
                }
                str4 = "colorScheme";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 158:
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment2 = ((C24526BhD) this.A00).A01;
                Context contextRequireContext6 = promptResponsesThreeDotMenusBottomSheetFragment2.requireContext();
                AbstractC272018e.A05(68401);
                MigColorScheme migColorScheme4 = promptResponsesThreeDotMenusBottomSheetFragment2.A01;
                if (migColorScheme4 != null) {
                    C23061AwO c23061AwO4 = new C23061AwO(contextRequireContext6, migColorScheme4);
                    c23061AwO4.A0P(promptResponsesThreeDotMenusBottomSheetFragment2.getString(2132031113));
                    c23061AwO4.A0J(promptResponsesThreeDotMenusBottomSheetFragment2.getString(2132031111));
                    DDE.A00(c23061AwO4, promptResponsesThreeDotMenusBottomSheetFragment2.getString(2132031112), contextRequireContext6, promptResponsesThreeDotMenusBottomSheetFragment2, 27);
                    c23061AwO4.A0F(DD1.A00, promptResponsesThreeDotMenusBottomSheetFragment2.getString(2132031110));
                    DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L3 = c23061AwO4.A0L();
                    dialogInterfaceC37358HogA0L3.setOnShowListener(new DDK(dialogInterfaceC37358HogA0L3, promptResponsesThreeDotMenusBottomSheetFragment2, 2));
                    dialogInterfaceC37358HogA0L3.show();
                    return;
                }
                str4 = "colorScheme";
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 159:
                PromptResponsesThreeDotMenusBottomSheetFragment promptResponsesThreeDotMenusBottomSheetFragment3 = ((C24526BhD) this.A00).A01;
                CYZ cyz2 = promptResponsesThreeDotMenusBottomSheetFragment3.A03;
                if (cyz2 == null) {
                    str3 = "presenter";
                } else {
                    ThreadKey threadKeyA00 = cyz2.A00();
                    if (threadKeyA00 == null) {
                        return;
                    }
                    PromptArgs promptArgs = promptResponsesThreeDotMenusBottomSheetFragment3.A02;
                    if (promptArgs == null) {
                        str3 = "promptArgs";
                    } else {
                        String str27 = promptArgs.A04;
                        if (str27 == null) {
                            return;
                        }
                        CWI cwi = promptResponsesThreeDotMenusBottomSheetFragment3.A00;
                        if (cwi != null) {
                            C0X0 parentFragmentManager = promptResponsesThreeDotMenusBottomSheetFragment3.getParentFragmentManager();
                            FbUserSession fbUserSession22 = promptResponsesThreeDotMenusBottomSheetFragment3.fbUserSession;
                            C24750yX.A0G(fbUserSession22, 3);
                            C135276Vx c135276Vx = (C135276Vx) ((HRJ) C273418w.A0D(cwi.A00));
                            String strA0T = ThreadKey.A0T(threadKeyA00);
                            C24750yX.A0C(strA0T);
                            C6W0 c6w0 = c135276Vx.A06;
                            GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                            gd9A0b.A08 = EnumC113315Th.A0M;
                            gd9A0b.A00 = EnumC113335Tj.A0F;
                            gd9A0b.A0B = strA0T;
                            gd9A0b.A04 = threadKeyA00;
                            C5QF c5qf = new C5QF();
                            c5qf.A0D(str27);
                            gd9A0b.A03 = AbstractC93734aB.A0g(c5qf);
                            c6w0.A03(parentFragmentManager, fbUserSession22, new FRXParams(gd9A0b));
                            promptResponsesThreeDotMenusBottomSheetFragment3.A10();
                            return;
                        }
                        str3 = "navigator";
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 160:
                PromptUnsendResponseBottomSheetFragment promptUnsendResponseBottomSheetFragment = ((C24264Bcz) this.A00).A01;
                CYZ cyz3 = promptUnsendResponseBottomSheetFragment.A00;
                if (cyz3 != null) {
                    ThreadKey threadKeyA002 = cyz3.A00();
                    if (threadKeyA002 != null) {
                        long jA0w = threadKeyA002.A0w();
                        C273418w.A0G(promptUnsendResponseBottomSheetFragment.A02);
                        FbUserSession fbUserSession23 = promptUnsendResponseBottomSheetFragment.fbUserSession;
                        String str28 = promptUnsendResponseBottomSheetFragment.A01;
                        if (str28 == null) {
                            str8 = "promptResponseId";
                        } else {
                            C24750yX.A0G(fbUserSession23, 0);
                            AbstractC22354AkF.A18(CO7.A0B, Long.valueOf(jA0w), C18O.A0x("prompt_submission_id", str28), 311, 77);
                        }
                    }
                    promptUnsendResponseBottomSheetFragment.A10();
                    return;
                }
                str8 = "presenter";
                C24750yX.A0O(str8);
                throw C0RU.createAndThrow();
            case 161:
                PromptUnsendResponseBottomSheetFragment promptUnsendResponseBottomSheetFragment2 = ((C24264Bcz) this.A00).A01;
                CYZ cyz4 = promptUnsendResponseBottomSheetFragment2.A00;
                str4 = "presenter";
                if (cyz4 != null) {
                    PromptArgs promptArgs2 = cyz4.A06;
                    if (promptArgs2 != null) {
                        ThreadKey threadKey7 = promptArgs2.A01;
                        str3 = "promptResponseId";
                        if (threadKey7 != null) {
                            long jA0w2 = threadKey7.A0w();
                            C273418w.A0G(promptUnsendResponseBottomSheetFragment2.A02);
                            String str29 = promptArgs2.A03;
                            String str30 = promptUnsendResponseBottomSheetFragment2.A01;
                            if (str30 != null) {
                                C24750yX.A0G(str29, 1);
                                AbstractC22354AkF.A18(CO7.A0E, Long.valueOf(jA0w2), AbstractC93754aD.A0y("prompt_id", str29, C18N.A17("prompt_submission_id", str30)), 310, 160);
                                cyz = promptUnsendResponseBottomSheetFragment2.A00;
                                if (cyz != null) {
                                    String str31 = promptUnsendResponseBottomSheetFragment2.A01;
                                    if (str31 != null) {
                                        FbUserSession fbUserSession24 = promptUnsendResponseBottomSheetFragment2.fbUserSession;
                                        C24750yX.A0G(fbUserSession24, 1);
                                        PromptArgs promptArgs3 = cyz.A06;
                                        str4 = "promptArgs";
                                        if (promptArgs3 != null) {
                                            String str32 = promptArgs3.A03;
                                            CTg cTg = (CTg) C273418w.A0D(cyz.A04);
                                            PromptArgs promptArgs4 = cyz.A06;
                                            if (promptArgs4 != null) {
                                                boolean z17 = promptArgs4.A06;
                                                C24750yX.A0G(str32, 0);
                                                GraphQlQueryParamSet graphQlQueryParamSetA0U3 = AbstractC93734aB.A0U();
                                                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str31, "submission_id");
                                                C06T.A00(c06tA0Q, Boolean.valueOf(z17), "perform_action_as_page");
                                                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U3, "input");
                                                C273418w.A0J(cTg.A01, new C28532DcM(fbUserSession24, cTg, str32, 6), AbstractC22359AkK.A0t(fbUserSession24, C99824lL.A02(graphQlQueryParamSetA0U3, new C84803wu(BNC.class, "DeleteResponseMutation", null, null, "fbandroid", 1573239929, 0, 2461061009L, 2461061009L, false, true))));
                                                promptUnsendResponseBottomSheetFragment2.A10();
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str3);
                        } else {
                            cyz = promptUnsendResponseBottomSheetFragment2.A00;
                            if (cyz != null) {
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                    str4 = "promptArgs";
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 162:
                r0 = (MsgrQuicksnapArchiveCardOverflowMenuFragment) this.A00;
                CHG chg12 = MigBottomSheetDialogFragment.A00;
                C26980Cmi c26980Cmi = r0.A00;
                if (c26980Cmi != null) {
                    C25059Bpo c25059Bpo = c26980Cmi.A00;
                    long j2 = C25059Bpo.A07;
                    c25059Bpo.A05.invoke(c25059Bpo.A02.A05);
                    c25059Bpo.A04.invoke();
                }
                r0.A0z();
                return;
            case 163:
                r0 = (MsgrQuicksnapArchiveCardOverflowMenuFragment) this.A00;
                CHG chg13 = MigBottomSheetDialogFragment.A00;
                C26980Cmi c26980Cmi2 = r0.A00;
                if (c26980Cmi2 != null) {
                    C25059Bpo c25059Bpo2 = c26980Cmi2.A00;
                    long j3 = C25059Bpo.A07;
                    c25059Bpo2.A06.invoke(Uri.parse(c25059Bpo2.A02.A02.A03));
                }
                r0.A0z();
                return;
            case 164:
                r0 = (MsgrQuicksnapArchiveGridOverflowMenuFragment) this.A00;
                CHG chg14 = MigBottomSheetDialogFragment.A00;
                C27160Cpr c27160Cpr = r0.A01;
                if (c27160Cpr != null) {
                    C25133Br0 c25133Br0 = c27160Cpr.A01;
                    long j4 = C25133Br0.A0D;
                    Function1 function12 = c25133Br0.A0B;
                    C2JG c2jg2 = c27160Cpr.A00;
                    Iterable iterable = (Iterable) c2jg2.A00();
                    ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(((MsgrQuicksnapArchive) it2.next()).A05);
                    }
                    function12.invoke(arrayListA1R);
                    c25133Br0.A05.A08.D60(C18170lm.A00);
                    c2jg2.A05(C22690Apq.A01(c25133Br0, 14));
                }
                r0.A0z();
                return;
            case 165:
                r0 = (MsgrQuicksnapArchiveGridOverflowMenuFragment) this.A00;
                CHG chg15 = MigBottomSheetDialogFragment.A00;
                C27160Cpr c27160Cpr2 = r0.A01;
                if (c27160Cpr2 != null) {
                    C25133Br0 c25133Br02 = c27160Cpr2.A01;
                    long j5 = C25133Br0.A0D;
                    Function1 function13 = c25133Br02.A0C;
                    C2JG c2jg3 = c27160Cpr2.A00;
                    Iterable iterable2 = (Iterable) c2jg3.A00();
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(iterable2);
                    Iterator it3 = iterable2.iterator();
                    while (it3.hasNext()) {
                        arrayListA1R2.add(Uri.parse(((MsgrQuicksnapArchive) it3.next()).A02.A03));
                    }
                    function13.invoke(arrayListA1R2);
                    c25133Br02.A05.A08.D60(C18170lm.A00);
                    c2jg3.A05(C22690Apq.A01(c25133Br02, 15));
                }
                r0.A0z();
                return;
            case 166:
                MsgrQuicksnapAudienceListOverflowMenuFragment msgrQuicksnapAudienceListOverflowMenuFragment = (MsgrQuicksnapAudienceListOverflowMenuFragment) A01(this, view);
                msgrQuicksnapAudienceListOverflowMenuFragment.A0z();
                String str33 = MsgrQuicksnapAudienceListOverflowMenuFragment.A02;
                function1 = msgrQuicksnapAudienceListOverflowMenuFragment.A01;
                if (function1 == null) {
                    str4 = "onEditClick";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                function1.invoke(view);
                return;
            case 167:
                MsgrQuicksnapAudienceListOverflowMenuFragment msgrQuicksnapAudienceListOverflowMenuFragment2 = (MsgrQuicksnapAudienceListOverflowMenuFragment) A01(this, view);
                msgrQuicksnapAudienceListOverflowMenuFragment2.A0z();
                String str34 = MsgrQuicksnapAudienceListOverflowMenuFragment.A02;
                function1 = msgrQuicksnapAudienceListOverflowMenuFragment2.A00;
                if (function1 == null) {
                    str4 = "onDeleteClick";
                    C24750yX.A0O(str4);
                    throw C0RU.createAndThrow();
                }
                function1.invoke(view);
                return;
        }
    }
}
